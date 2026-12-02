package edu.poo.vetcare.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Cita agendada para atender a una mascota.
 *
 * @author Alejandro Escobar Barrios (20251020094)
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Cita {

    private Integer id;
    private String fecha;
    private String motivo;
    private String estado;
    private Double costo;

    @JsonProperty("mascota_id")
    private Integer mascotaId;

    /** Constructor vacío requerido por Jackson para deserializar. */
    public Cita() {
    }

    /**
     * Crea una cita para enviarse a la API (aún sin id).
     *
     * @param fecha fecha en formato AAAA-MM-DD.
     * @param motivo motivo de la consulta.
     * @param estado estado de la cita (pendiente, atendida o cancelada).
     * @param costo costo de la consulta.
     * @param mascotaId id de la mascota a atender.
     */
    public Cita(String fecha, String motivo, String estado, Double costo, Integer mascotaId) {
        this.fecha = fecha;
        this.motivo = motivo;
        this.estado = estado;
        this.costo = costo;
        this.mascotaId = mascotaId;
    }

    /**
     * Obtiene el identificador de la cita.
     *
     * @return id asignado por la API o {@code null} si aún no se ha creado.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Asigna el identificador de la cita.
     *
     * @param id identificador asignado por la API.
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * Obtiene la fecha de la cita.
     *
     * @return fecha en formato AAAA-MM-DD.
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * Asigna la fecha de la cita.
     *
     * @param fecha fecha en formato AAAA-MM-DD.
     */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    /**
     * Obtiene el motivo de la cita.
     *
     * @return motivo de la consulta.
     */
    public String getMotivo() {
        return motivo;
    }

    /**
     * Asigna el motivo de la cita.
     *
     * @param motivo motivo de la consulta.
     */
    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    /**
     * Obtiene el estado de la cita.
     *
     * @return pendiente, atendida o cancelada.
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Asigna el estado de la cita.
     *
     * @param estado pendiente, atendida o cancelada.
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * Obtiene el costo de la cita.
     *
     * @return costo de la consulta.
     */
    public Double getCosto() {
        return costo;
    }

    /**
     * Asigna el costo de la cita.
     *
     * @param costo costo de la consulta.
     */
    public void setCosto(Double costo) {
        this.costo = costo;
    }

    /**
     * Obtiene el id de la mascota de la cita.
     *
     * @return identificador de la mascota a atender.
     */
    @JsonProperty("mascota_id")
    public Integer getMascotaId() {
        return mascotaId;
    }

    /**
     * Asigna el id de la mascota de la cita.
     *
     * @param mascotaId identificador de la mascota a atender.
     */
    @JsonProperty("mascota_id")
    public void setMascotaId(Integer mascotaId) {
        this.mascotaId = mascotaId;
    }

    @Override
    public String toString() {
        return String.format("Cita[id=%s, fecha=%s, motivo=%s, estado=%s, costo=%s, mascota_id=%s]",
                id, fecha, motivo, estado, costo, mascotaId);
    }
}
