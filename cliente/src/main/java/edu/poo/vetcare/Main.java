package edu.poo.vetcare;

import edu.poo.vetcare.controller.VetCareController;
import edu.poo.vetcare.repository.ApiClient;
import edu.poo.vetcare.repository.CitaRepository;
import edu.poo.vetcare.repository.DuenoRepository;
import edu.poo.vetcare.repository.MascotaRepository;
import edu.poo.vetcare.view.ConsolaView;

/**
 * Punto de entrada del cliente de consola de VetCare.
 *
 * @author Alejandro Escobar Barrios (20251020094)
 */
public class Main {

    /**
     * Ensambla las capas MVC e inicia el menú de la aplicación.
     *
     * @param args argumentos de línea de comandos (no se usan).
     */
    public static void main(String[] args) {
        ApiClient cliente = new ApiClient("http://127.0.0.1:8000");
        DuenoRepository duenos = new DuenoRepository(cliente);
        MascotaRepository mascotas = new MascotaRepository(cliente);
        CitaRepository citas = new CitaRepository(cliente);
        ConsolaView vista = new ConsolaView();
        VetCareController controlador = new VetCareController(duenos, mascotas, citas, vista);
        controlador.iniciar();
    }
}
