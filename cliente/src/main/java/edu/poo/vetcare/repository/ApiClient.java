package edu.poo.vetcare.repository;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;

/**
 * Cliente HTTP encargado de hablar con la API VetCare.
 *
 * <p>Usa HTTP/1.1 de forma explícita porque Uvicorn no admite la mejora
 * a HTTP/2; sin esto los POST llegan con el cuerpo vacío y fallan con 422.</p>
 *
 * @author Alejandro Escobar Barrios (20251020094)
 */
public class ApiClient {

    private final String urlBase;
    private final HttpClient http;
    private final ObjectMapper mapper = new ObjectMapper();

    /**
     * Crea el cliente de la API.
     *
     * @param urlBase URL base de la API, p. ej. {@code http://127.0.0.1:8000}.
     */
    public ApiClient(String urlBase) {
        this.urlBase = urlBase;
        this.http = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1)
                .connectTimeout(Duration.ofSeconds(10))
                .build();
    }

    /**
     * Obtiene la lista de recursos indicados por la ruta.
     *
     * @param <T> tipo de los elementos de la lista.
     * @param ruta ruta relativa, p. ej. {@code /duenos}.
     * @param clase clase concreta de los elementos.
     * @return lista deserializada; vacía si no hay datos.
     */
    public <T> List<T> obtenerLista(String ruta, Class<T> clase) {
        var tipo = mapper.getTypeFactory().constructCollectionType(List.class, clase);
        return enviar("GET", ruta, null, cuerpo -> mapper.readValue(cuerpo, tipo));
    }

    /**
     * Obtiene un recurso individual.
     *
     * @param <T> tipo del recurso.
     * @param ruta ruta relativa, p. ej. {@code /duenos/1}.
     * @param clase clase concreta del recurso.
     * @return el recurso deserializado.
     */
    public <T> T obtener(String ruta, Class<T> clase) {
        return enviar("GET", ruta, null, cuerpo -> mapper.readValue(cuerpo, clase));
    }

    /**
     * Crea un recurso nuevo en la API.
     *
     * @param <T> tipo del recurso.
     * @param ruta ruta relativa del recurso, p. ej. {@code /duenos}.
     * @param objeto objeto a serializar como JSON.
     * @return el recurso creado, con el id asignado por la API.
     */
    public <T> T crear(String ruta, T objeto) {
        return enviar("POST", ruta, objeto, cuerpo -> leerObjeto(cuerpo, objeto));
    }

    /**
     * Reemplaza un recurso existente.
     *
     * @param <T> tipo del recurso.
     * @param ruta ruta relativa del recurso, p. ej. {@code /duenos/1}.
     * @param objeto objeto con los nuevos datos.
     * @return el recurso actualizado por la API.
     */
    public <T> T actualizar(String ruta, T objeto) {
        return enviar("PUT", ruta, objeto, cuerpo -> leerObjeto(cuerpo, objeto));
    }

    /**
     * Elimina un recurso existente.
     *
     * @param ruta ruta relativa del recurso, p. ej. {@code /duenos/1}.
     */
    public void eliminar(String ruta) {
        enviar("DELETE", ruta, null, cuerpo -> null);
    }

    private <T> T leerObjeto(String cuerpo, T objeto) throws IOException {
        @SuppressWarnings("unchecked")
        var clase = (Class<T>) objeto.getClass();
        return mapper.readValue(cuerpo, clase);
    }

    private <T> T enviar(String metodo, String ruta, T cuerpo, LectorRespuesta<T> lector) {
        var constructor = HttpRequest.newBuilder()
                .uri(URI.create(urlBase + ruta))
                .timeout(Duration.ofSeconds(10))
                .header("Accept", "application/json");
        if (cuerpo != null) {
            constructor.header("Content-Type", "application/json")
                    .method(metodo, HttpRequest.BodyPublishers.ofString(serializar(cuerpo)));
        } else {
            constructor.method(metodo, HttpRequest.BodyPublishers.noBody());
        }
        try {
            HttpResponse<String> respuesta = http.send(
                    constructor.build(), HttpResponse.BodyHandlers.ofString());
            int codigo = respuesta.statusCode();
            if (codigo < 200 || codigo >= 300) {
                throw new ApiException(codigo, extraerDetalle(respuesta.body()));
            }
            return lector.leer(respuesta.body());
        } catch (IOException e) {
            throw new ApiException(0, "No fue posible conectarse con la API en " + urlBase);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ApiException(0, "La petición a la API fue interrumpida");
        }
    }

    private String serializar(Object objeto) {
        try {
            return mapper.writeValueAsString(objeto);
        } catch (IOException e) {
            throw new ApiException(0, "No fue posible convertir el objeto a JSON");
        }
    }

    /**
     * Convierte el cuerpo de error de la API en un mensaje claro.
     *
     * @param cuerpo cuerpo JSON de la respuesta de error.
     * @return el {@code detail} si es texto; si es un arreglo (422), un
     * mensaje de la forma {@code Dato inválido en '<campo>': <msg>}.
     */
    private String extraerDetalle(String cuerpo) {
        try {
            JsonNode raiz = mapper.readTree(cuerpo);
            JsonNode detalle = raiz.get("detail");
            if (detalle != null && detalle.isTextual()) {
                return detalle.asText();
            }
            if (detalle != null && detalle.isArray()) {
                StringBuilder mensaje = new StringBuilder();
                for (JsonNode error : detalle) {
                    String campo = error.path("loc").size() > 1
                            ? error.path("loc").get(1).asText() : "?";
                    if (mensaje.length() > 0) {
                        mensaje.append("; ");
                    }
                    mensaje.append("Dato inválido en '").append(campo).append("': ")
                            .append(error.path("msg").asText());
                }
                return mensaje.toString();
            }
        } catch (IOException e) {
            return "La API respondió con un error inesperado";
        }
        return "La API respondió con un error inesperado";
    }

    @FunctionalInterface
    private interface LectorRespuesta<T> {
        T leer(String cuerpo) throws IOException;
    }
}
