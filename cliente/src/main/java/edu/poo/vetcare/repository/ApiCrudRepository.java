package edu.poo.vetcare.repository;

import java.util.List;

/**
 * Implementación abstracta del CRUD que se conecta con la API REST.
 *
 * <p>Centraliza en una sola clase las cinco operaciones comunes a todos
 * los recursos; los repositorios concretos solo indican el nombre del
 * recurso y la clase del modelo.</p>
 *
 * @param <T> tipo del modelo manejado por el repositorio.
 * @author Alejandro Escobar Barrios (20251020094)
 */
public abstract class ApiCrudRepository<T> implements CrudRepository<T> {

    private final ApiClient cliente;
    private final String recurso;
    private final Class<T> clase;

    /**
     * Crea la base del repositorio REST.
     *
     * @param cliente cliente HTTP compartido.
     * @param recurso nombre del recurso en plural, p. ej. {@code duenos}.
     * @param clase clase concreta del modelo.
     */
    protected ApiCrudRepository(ApiClient cliente, String recurso, Class<T> clase) {
        this.cliente = cliente;
        this.recurso = "/" + recurso;
        this.clase = clase;
    }

    /**
     * Obtiene el cliente HTTP compartido por los repositorios concretos.
     *
     * @return el cliente HTTP usado por este repositorio.
     */
    protected ApiClient obtenerCliente() {
        return cliente;
    }

    @Override
    public List<T> listar() {
        return cliente.obtenerLista(recurso, clase);
    }

    @Override
    public T buscarPorId(int id) {
        return cliente.obtener(recurso + "/" + id, clase);
    }

    @Override
    public T crear(T objeto) {
        return cliente.crear(recurso, objeto);
    }

    @Override
    public T actualizar(int id, T objeto) {
        return cliente.actualizar(recurso + "/" + id, objeto);
    }

    @Override
    public void eliminar(int id) {
        cliente.eliminar(recurso + "/" + id);
    }
}
