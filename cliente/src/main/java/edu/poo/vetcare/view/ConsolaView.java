package edu.poo.vetcare.view;

import edu.poo.vetcare.model.Cita;
import edu.poo.vetcare.model.Dueno;
import edu.poo.vetcare.model.Mascota;

import java.util.List;
import java.util.Scanner;

/**
 * Vista de consola de VetCare: única clase que usa {@code System.out}
 * y {@code Scanner}.
 *
 * @author Alejandro Escobar Barrios (20251020094)
 */
public class ConsolaView {

    private final Scanner teclado = new Scanner(System.in, "UTF-8");

    /**
     * Muestra el menú principal con todas las opciones.
     */
    public void mostrarMenu() {
        System.out.println();
        System.out.println("===== VETCARE - Clinica veterinaria =====");
        System.out.println("--- Duenos ---");
        System.out.println(" 1. Listar duenos");
        System.out.println(" 2. Consultar un dueno");
        System.out.println(" 3. Crear un dueno");
        System.out.println(" 4. Actualizar un dueno");
        System.out.println(" 5. Eliminar un dueno");
        System.out.println(" 6. Listar las mascotas de un dueno");
        System.out.println("--- Mascotas ---");
        System.out.println(" 7. Listar mascotas");
        System.out.println(" 8. Consultar una mascota");
        System.out.println(" 9. Crear una mascota");
        System.out.println("10. Actualizar una mascota");
        System.out.println("11. Eliminar una mascota");
        System.out.println("--- Citas ---");
        System.out.println("12. Listar citas");
        System.out.println("13. Consultar una cita");
        System.out.println("14. Crear una cita");
        System.out.println("15. Actualizar una cita");
        System.out.println("16. Eliminar una cita");
        System.out.println("17. Listar citas por estado");
        System.out.println(" 0. Salir");
    }

    /**
     * Lee la opción del menú elegida por el usuario.
     *
     * @return número de opción entre 0 y 17.
     */
    public int leerOpcion() {
        return leerEntero("Opcion: ", 0, 17);
    }

    /**
     * Lee un identificador positivo.
     *
     * @param mensaje texto con el que se pide el dato.
     * @return id ingresado por el usuario.
     */
    public int leerId(String mensaje) {
        return leerEntero(mensaje, 1, Integer.MAX_VALUE);
    }

    /**
     * Lee los datos de un dueño nuevo.
     *
     * @return dueno listo para enviarse a la API.
     */
    public Dueno leerDueno() {
        System.out.println("Datos del dueno:");
        String nombre = leerTexto("  Nombre: ");
        String telefono = leerTexto("  Telefono: ");
        String correo = leerTexto("  Correo: ");
        String direccion = leerTexto("  Direccion: ");
        return new Dueno(nombre, telefono, correo, direccion);
    }

    /**
     * Lee los datos de una mascota nueva.
     *
     * @return mascota lista para enviarse a la API.
     */
    public Mascota leerMascota() {
        System.out.println("Datos de la mascota:");
        String nombre = leerTexto("  Nombre: ");
        String especie = leerTexto("  Especie: ");
        int edad = leerEntero("  Edad (anos): ", 0, 40);
        double peso = leerDecimal("  Peso (kg): ", 0.01, 200);
        int duenoId = leerId("  Id del dueno: ");
        return new Mascota(nombre, especie, edad, peso, duenoId);
    }

    /**
     * Lee los datos de una cita nueva.
     *
     * @return cita lista para enviarse a la API.
     */
    public Cita leerCita() {
        System.out.println("Datos de la cita:");
        String fecha = leerTexto("  Fecha (AAAA-MM-DD): ");
        String motivo = leerTexto("  Motivo: ");
        String estado = leerTexto("  Estado (pendiente/atendida/cancelada): ");
        double costo = leerDecimal("  Costo: ", 0, Double.MAX_VALUE);
        int mascotaId = leerId("  Id de la mascota: ");
        return new Cita(fecha, motivo, estado, costo, mascotaId);
    }

    /**
     * Lee el estado con el que filtrar las citas.
     *
     * @return estado escrito por el usuario.
     */
    public String leerEstado() {
        return leerTexto("Estado (pendiente/atendida/cancelada): ");
    }

    /**
     * Muestra una lista de dueños.
     *
     * @param duenos lista a mostrar.
     */
    public void mostrarDuenos(List<Dueno> duenos) {
        if (duenos.isEmpty()) {
            System.out.println("No hay duenos registrados.");
            return;
        }
        duenos.forEach(System.out::println);
    }

    /**
     * Muestra un dueño individual.
     *
     * @param dueno dueño a mostrar.
     */
    public void mostrarDueno(Dueno dueno) {
        System.out.println(dueno);
    }

    /**
     * Muestra una lista de mascotas.
     *
     * @param mascotas lista a mostrar.
     */
    public void mostrarMascotas(List<Mascota> mascotas) {
        if (mascotas.isEmpty()) {
            System.out.println("No hay mascotas registradas.");
            return;
        }
        mascotas.forEach(System.out::println);
    }

    /**
     * Muestra una mascota individual.
     *
     * @param mascota mascota a mostrar.
     */
    public void mostrarMascota(Mascota mascota) {
        System.out.println(mascota);
    }

    /**
     * Muestra una lista de citas.
     *
     * @param citas lista a mostrar.
     */
    public void mostrarCitas(List<Cita> citas) {
        if (citas.isEmpty()) {
            System.out.println("No hay citas registradas.");
            return;
        }
        citas.forEach(System.out::println);
    }

    /**
     * Muestra una cita individual.
     *
     * @param cita cita a mostrar.
     */
    public void mostrarCita(Cita cita) {
        System.out.println(cita);
    }

    /**
     * Muestra un mensaje informativo.
     *
     * @param mensaje texto a mostrar.
     */
    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    /**
     * Muestra un mensaje de error sin imprimir la traza de la excepción.
     *
     * @param mensaje descripción clara del error.
     */
    public void mostrarError(String mensaje) {
        System.out.println("ERROR: " + mensaje);
    }

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        String texto = teclado.nextLine().trim();
        while (texto.isEmpty()) {
            System.out.print("El valor no puede quedar vacio. " + mensaje);
            texto = teclado.nextLine().trim();
        }
        return texto;
    }

    private int leerEntero(String mensaje, int minimo, int maximo) {
        while (true) {
            System.out.print(mensaje);
            String entrada = teclado.nextLine().trim();
            try {
                int valor = Integer.parseInt(entrada);
                if (valor < minimo || valor > maximo) {
                    System.out.printf("Debe estar entre %d y %d.%n", minimo, maximo);
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Escriba un numero entero valido.");
            }
        }
    }

    private double leerDecimal(String mensaje, double minimo, double maximo) {
        while (true) {
            System.out.print(mensaje);
            String entrada = teclado.nextLine().trim().replace(',', '.');
            try {
                double valor = Double.parseDouble(entrada);
                if (valor < minimo || valor > maximo) {
                    System.out.printf("Debe estar entre %s y %s.%n", minimo, maximo);
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Escriba un numero decimal valido.");
            }
        }
    }
}
