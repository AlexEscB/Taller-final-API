package edu.poo.vetcare.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Mascota registrada en la clínica y asociada a un dueño.
 *
 * @author Alejandro Escobar Barrios (20251020094)
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Mascota {

    private Integer id;
    private String nombre;
    private String especie;
    private Integer edad;
    private Double peso;

    @JsonProperty("dueno_id")
    private Integer duenoId;

    /** Constructor vacío requerido por Jackson para deserializar. */
    public Mascota() {
    }

    /**
     * Crea una mascota para enviarse a la API (aún sin id).
     *
     * @param nombre nombre de la mascota.
     * @param especie especie (perro, gato, ...).
     * @param edad edad en años.
     * @param peso peso en kilogramos.
     * @param duenoId id del dueño responsable.
     */
    public Mascota(String nombre, String especie, Integer edad, Double peso, Integer duenoId) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
        this.peso = peso;
        this.duenoId = duenoId;
    }

    /**
     * Obtiene el identificador de la mascota.
     *
     * @return id asignado por la API o {@code null} si aún no se ha creado.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Asigna el identificador de la mascota.
     *
     * @param id identificador asignado por la API.
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre de la mascota.
     *
     * @return nombre registrado.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Asigna el nombre de la mascota.
     *
     * @param nombre nombre registrado.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene la especie de la mascota.
     *
     * @return especie (perro, gato, ...).
     */
    public String getEspecie() {
        return especie;
    }

    /**
     * Asigna la especie de la mascota.
     *
     * @param especie especie (perro, gato, ...).
     */
    public void setEspecie(String especie) {
        this.especie = especie;
    }

    /**
     * Obtiene la edad de la mascota.
     *
     * @return edad en años.
     */
    public Integer getEdad() {
        return edad;
    }

    /**
     * Asigna la edad de la mascota.
     *
     * @param edad edad en años.
     */
    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    /**
     * Obtiene el peso de la mascota.
     *
     * @return peso en kilogramos.
     */
    public Double getPeso() {
        return peso;
    }

    /**
     * Asigna el peso de la mascota.
     *
     * @param peso peso en kilogramos.
     */
    public void setPeso(Double peso) {
        this.peso = peso;
    }

    /**
     * Obtiene el id del dueño de la mascota.
     *
     * @return identificador del dueño responsable.
     */
    @JsonProperty("dueno_id")
    public Integer getDuenoId() {
        return duenoId;
    }

    /**
     * Asigna el id del dueño de la mascota.
     *
     * @param duenoId identificador del dueño responsable.
     */
    @JsonProperty("dueno_id")
    public void setDuenoId(Integer duenoId) {
        this.duenoId = duenoId;
    }

    @Override
    public String toString() {
        return String.format("Mascota[id=%s, nombre=%s, especie=%s, edad=%s, peso=%s, dueno_id=%s]",
                id, nombre, especie, edad, peso, duenoId);
    }
}
