package edu.poo.vetcare.repository;

/**
 * Excepción de comunicación con la API VetCare.
 *
 * @author Alejandro Escobar Barrios (20251020094)
 */
public class ApiException extends RuntimeException {

    private final int codigoEstado;

    /**
     * Crea la excepción con el código HTTP y un mensaje claro para el usuario.
     *
     * @param codigoEstado código HTTP devuelto por la API (0 si no hubo respuesta).
     * @param detalle mensaje descriptivo del error.
     */
    public ApiException(int codigoEstado, String detalle) {
        super(detalle);
        this.codigoEstado = codigoEstado;
    }

    /**
     * Obtiene el código HTTP asociado al error.
     *
     * @return código HTTP devuelto por la API o 0 si no hubo respuesta.
     */
    public int getCodigoEstado() {
        return codigoEstado;
    }
}
