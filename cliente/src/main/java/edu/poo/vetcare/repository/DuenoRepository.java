package edu.poo.vetcare.repository;

import edu.poo.vetcare.model.Dueno;
import edu.poo.vetcare.model.Mascota;

import java.util.List;

/**
 * Repositorio de dueños: CRUD heredado más el endpoint de relación
 * que lista las mascotas de un dueño.
 *
 * @author Alejandro Escobar Barrios (20251020094)
 */
public class DuenoRepository extends ApiCrudRepository<Dueno> {

    /**
     * Crea el repositorio de dueños sobre el cliente HTTP dado.
     *
     * @param cliente cliente HTTP ya configurado con la URL de la API.
     */
    public DuenoRepository(ApiClient cliente) {
        super(cliente, "duenos", Dueno.class);
    }

    /**
     * Lista las mascotas registradas a nombre de un dueño.
     *
     * @param duenoId identificador del dueño.
     * @return lista de mascotas del dueño; vacía si no tiene.
     */
    public List<Mascota> listarMascotas(int duenoId) {
        return obtenerCliente().obtenerLista("/duenos/" + duenoId + "/mascotas", Mascota.class);
    }
}
