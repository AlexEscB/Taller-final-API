package edu.poo.vetcare.controller;

import edu.poo.vetcare.model.Cita;
import edu.poo.vetcare.model.Dueno;
import edu.poo.vetcare.model.Mascota;
import edu.poo.vetcare.repository.ApiException;
import edu.poo.vetcare.repository.CitaRepository;
import edu.poo.vetcare.repository.DuenoRepository;
import edu.poo.vetcare.repository.MascotaRepository;
import edu.poo.vetcare.view.ConsolaView;

/**
 * Controlador de VetCare: conecta la vista de consola con los
 * repositorios que consumen la API.
 *
 * @author Alejandro Escobar Barrios (20251020094)
 */
public class VetCareController {

    private final DuenoRepository duenos;
    private final MascotaRepository mascotas;
    private final CitaRepository citas;
    private final ConsolaView vista;

    /**
     * Crea el controlador con sus dependencias inyectadas por constructor.
     *
     * @param duenos repositorio de dueños.
     * @param mascotas repositorio de mascotas.
     * @param citas repositorio de citas.
     * @param vista vista de consola encargada de la interacción.
     */
    public VetCareController(DuenoRepository duenos, MascotaRepository mascotas,
                             CitaRepository citas, ConsolaView vista) {
        this.duenos = duenos;
        this.mascotas = mascotas;
        this.citas = citas;
        this.vista = vista;
    }

    /**
     * Inicia el bucle del menú y atiende la opción elegida hasta que
     * el usuario escriba 0.
     */
    public void iniciar() {
        int opcion;
        do {
            vista.mostrarMenu();
            opcion = vista.leerOpcion();
            try {
                ejecutar(opcion);
            } catch (ApiException e) {
                vista.mostrarError(e.getMessage());
            }
        } while (opcion != 0);
        vista.mostrarMensaje("Hasta pronto.");
    }

    private void ejecutar(int opcion) {
        switch (opcion) {
            case 1 -> listarDuenos();
            case 2 -> consultarDueno();
            case 3 -> crearDueno();
            case 4 -> actualizarDueno();
            case 5 -> eliminarDueno();
            case 6 -> listarMascotasDeDueno();
            case 7 -> listarMascotas();
            case 8 -> consultarMascota();
            case 9 -> crearMascota();
            case 10 -> actualizarMascota();
            case 11 -> eliminarMascota();
            case 12 -> listarCitas();
            case 13 -> consultarCita();
            case 14 -> crearCita();
            case 15 -> actualizarCita();
            case 16 -> eliminarCita();
            case 17 -> listarCitasPorEstado();
            case 0 -> { }
            default -> vista.mostrarError("Opcion no valida.");
        }
    }

    private void listarDuenos() {
        vista.mostrarDuenos(duenos.listar());
    }

    private void consultarDueno() {
        vista.mostrarDueno(duenos.buscarPorId(vista.leerId("Id del dueno: ")));
    }

    private void crearDueno() {
        Dueno creado = duenos.crear(vista.leerDueno());
        vista.mostrarMensaje("Dueno creado con id " + creado.getId() + ".");
    }

    private void actualizarDueno() {
        int id = vista.leerId("Id del dueno a actualizar: ");
        duenos.actualizar(id, vista.leerDueno());
        vista.mostrarMensaje("Dueno actualizado.");
    }

    private void eliminarDueno() {
        duenos.eliminar(vista.leerId("Id del dueno a eliminar: "));
        vista.mostrarMensaje("Dueno eliminado.");
    }

    private void listarMascotasDeDueno() {
        int duenoId = vista.leerId("Id del dueno: ");
        vista.mostrarMascotas(duenos.listarMascotas(duenoId));
    }

    private void listarMascotas() {
        vista.mostrarMascotas(mascotas.listar());
    }

    private void consultarMascota() {
        vista.mostrarMascota(mascotas.buscarPorId(vista.leerId("Id de la mascota: ")));
    }

    private void crearMascota() {
        Mascota creada = mascotas.crear(vista.leerMascota());
        vista.mostrarMensaje("Mascota creada con id " + creada.getId() + ".");
    }

    private void actualizarMascota() {
        int id = vista.leerId("Id de la mascota a actualizar: ");
        mascotas.actualizar(id, vista.leerMascota());
        vista.mostrarMensaje("Mascota actualizada.");
    }

    private void eliminarMascota() {
        mascotas.eliminar(vista.leerId("Id de la mascota a eliminar: "));
        vista.mostrarMensaje("Mascota eliminada.");
    }

    private void listarCitas() {
        vista.mostrarCitas(citas.listar());
    }

    private void consultarCita() {
        vista.mostrarCita(citas.buscarPorId(vista.leerId("Id de la cita: ")));
    }

    private void crearCita() {
        Cita creada = citas.crear(vista.leerCita());
        vista.mostrarMensaje("Cita creada con id " + creada.getId() + ".");
    }

    private void actualizarCita() {
        int id = vista.leerId("Id de la cita a actualizar: ");
        citas.actualizar(id, vista.leerCita());
        vista.mostrarMensaje("Cita actualizada.");
    }

    private void eliminarCita() {
        citas.eliminar(vista.leerId("Id de la cita a eliminar: "));
        vista.mostrarMensaje("Cita eliminada.");
    }

    private void listarCitasPorEstado() {
        String estado = vista.leerEstado();
        vista.mostrarCitas(citas.listarPorEstado(estado));
    }
}
