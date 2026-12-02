package edu.poo.vetcare.repository;

import java.util.List;

/**
 * Contrato genérica de CRUD que comparten todos los recursos de la API.
 *
 * @param <T> tipo del modelo (Dueno, Mascota o Cita).
 * @author Alejandro Escobar Barrios (20251020094)
 */
public interface CrudRepository<T> {

    /**
     * Lista todos los recursos registrados.
     *
     * @return lista de recursos; vacía si no hay datos.
     */
    List<T> listar();

    /**
     * Busca un recurso por su id.
     *
     * @param id identificador del recurso.
     * @return el recurso encontrado.
     */
    T buscarPorId(int id);

    /**
     * Crea un recurso nuevo en la API.
     *
     * @param objeto recurso con los datos a crear.
     * @return el recurso creado, con su id asignado.
     */
    T crear(T objeto);

    /**
     * Reemplaza un recurso existente.
     *
     * @param id identificador del recurso a reemplazar.
     * @param objeto recurso con los nuevos datos.
     * @return el recurso actualizado.
     */
    T actualizar(int id, T objeto);

    /**
     * Elimina un recurso existente.
     *
     * @param id identificador del recurso a eliminar.
     */
    void eliminar(int id);
}
