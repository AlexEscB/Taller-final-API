package edu.poo.vetcare.repository;

import edu.poo.vetcare.model.Cita;

import java.util.List;

/**
 * Repositorio de citas: CRUD heredado más el endpoint con filtro
 * que lista las citas por estado.
 *
 * @author Alejandro Escobar Barrios (20251020094)
 */
public class CitaRepository extends ApiCrudRepository<Cita> {

    /**
     * Crea el repositorio de citas sobre el cliente HTTP dado.
     *
     * @param cliente cliente HTTP ya configurado con la URL de la API.
     */
    public CitaRepository(ApiClient cliente) {
        super(cliente, "citas", Cita.class);
    }

    /**
     * Lista las citas filtradas por estado.
     *
     * @param estado estado de la cita (pendiente, atendida o cancelada).
     * @return lista de citas en ese estado; vacía si no hay.
     */
    public List<Cita> listarPorEstado(String estado) {
        return obtenerCliente().obtenerLista("/citas?estado=" + estado, Cita.class);
    }
}
