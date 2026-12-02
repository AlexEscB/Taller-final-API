package edu.poo.vetcare.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Dueño de una o varias mascotas registradas en la clínica.
 *
 * @author Alejandro Escobar Barrios (20251020094)
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Dueno {

    private Integer id;
    private String nombre;
    private String telefono;
    private String correo;
    private String direccion;

    /** Constructor vacío requerido por Jackson para deserializar. */
    public Dueno() {
    }

    /**
     * Crea un dueño para enviarse a la API (aún sin id).
     *
     * @param nombre nombre completo del dueño.
     * @param telefono número de contacto.
     * @param correo correo electrónico.
     * @param direccion dirección de residencia.
     */
    public Dueno(String nombre, String telefono, String correo, String direccion) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
    }

    /**
     * Obtiene el identificador del dueño.
     *
     * @return id asignado por la API o {@code null} si aún no se ha creado.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Asigna el identificador del dueño.
     *
     * @param id identificador asignado por la API.
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre del dueño.
     *
     * @return nombre completo.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Asigna el nombre del dueño.
     *
     * @param nombre nombre completo.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el teléfono del dueño.
     *
     * @return número de contacto.
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Asigna el teléfono del dueño.
     *
     * @param telefono número de contacto.
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     * Obtiene el correo del dueño.
     *
     * @return correo electrónico.
     */
    public String getCorreo() {
        return correo;
    }

    /**
     * Asigna el correo del dueño.
     *
     * @param correo correo electrónico.
     */
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     * Obtiene la dirección del dueño.
     *
     * @return dirección de residencia.
     */
    public String getDireccion() {
        return direccion;
    }

    /**
     * Asigna la dirección del dueño.
     *
     * @param direccion dirección de residencia.
     */
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return String.format("Dueno[id=%s, nombre=%s, telefono=%s, correo=%s, direccion=%s]",
                id, nombre, telefono, correo, direccion);
    }
}
