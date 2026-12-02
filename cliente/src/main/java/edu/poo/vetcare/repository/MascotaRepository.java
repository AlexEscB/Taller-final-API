package edu.poo.vetcare.repository;

import edu.poo.vetcare.model.Mascota;

/**
 * Repositorio de mascotas: CRUD heredado de la clase abstracta.
 *
 * @author Alejandro Escobar Barrios (20251020094)
 */
public class MascotaRepository extends ApiCrudRepository<Mascota> {

    /**
     * Crea el repositorio de mascotas sobre el cliente HTTP dado.
     *
     * @param cliente cliente HTTP ya configurado con la URL de la API.
     */
    public MascotaRepository(ApiClient cliente) {
        super(cliente, "mascotas", Mascota.class);
    }
}
