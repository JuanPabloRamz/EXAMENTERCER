
package reservashotel;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Reservas {
   private static ArrayList<Reservas> estado = new ArrayList<>();
   private static Scanner scanner = new Scanner(System.in);
   
    public static void main(String[] args) {
        int opcion;
         
        do{
            mostrarMenu();
            try{
                opcion = scanner.nextInt();
                scanner.nextLine();
                
                switch (opcion){
                    case 1: 
                        agregarHabitacion();
                        break;
                        
                    case 2:
                        cancelarReserva();
                        break;
                    case 3:
                        buscarHabitacion();
                        break;
                    case 4:
                        listarHabitacionesPorNumero();
                        break;
                    case 5:
                        calcularReserva();
                        break;
                    case 6:
                        actualizarInformacion();
                        break;
                    case 7:
                        System.out.println("Saliendo del programa...");
                        break;
                    default:
                        System.out.println("Opción no válida. Inténtalo de nuevo.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, ingresa un número.");
                scanner.nextLine(); 
                opcion = 0;
            }
        } while (opcion != 7);
    }

    private static void mostrarMenu() {
        System.out.println("\n--- Sistema de Verificacion de habitaciones ---");
        System.out.println("1. Agregar habitacion");
        System.out.println("2. Eliminar habitacion");
        System.out.println("3. Buscar habitacion");
        System.out.println("4. Listar habitaciones por carrera");
        System.out.println("5. Calcular promedio de edad");
        System.out.println("6. Actualizar información de habitaciones");
        System.out.println("7. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void agregarHabitacion() {
        System.out.println("\n--- Agregar habitacion ---");
        System.out.print("Nombre del huesped: ");
        String habitacion = scanner.nextLine();
        System.out.print("Fecha de entrada: ");
        String entrada = scanner.nextLine();
        int disponibilidad = -1;
        while (disponibilidad <= 0) {
            try {
                System.out.print("Estado de habitacion: ");
                disponibilidad = scanner.nextInt();
                scanner.nextLine(); 
                if (disponibilidad <= 0) {
                    System.out.println("Ingrese el numero de habitacion");
                }
            } catch (InputMismatchException e) {
                System.out.println("Habitacion ocupada. Por favor, ingresa otro numero de habitacion");
                scanner.nextLine();
                disponibilidad = -1;
            }
        }
        System.out.print("Fecha de salida : ");
        String salida = scanner.nextLine();
        System.out.print("Numero de habitacion : ");
        String numHab = scanner.nextLine();

        if (habitacion.isEmpty() || entrada.isEmpty() || salida.isEmpty() || numHab.isEmpty()) {
            System.out.println("Error: Todos los campos son obligatorios.");
            return;
        }

        Habitacion nuevaHabitacion = new Habitacion(habitacion, entrada, , salida, numHab);
        listaHabitacion.add(nuevaHabitacion);
        System.out.println("Habitacion agregada con éxito.");
    }

    private static void cancelarReserva() {
        System.out.println("\n--- Eliminar Habitacion ---");
        System.out.print("Ingresa el número de habitacion a eliminar: ");
        String id = scanner.nextLine();

        Habitacion habitacionAEliminar = null;
        for (Habitacion est : listaHabitacion) {
            if (est.getEstado().equals(id)) {
                habitacionAEliminar = est;
                break;
            }
        }

        if (habitacionAEliminar != null) {
            listaHabitaciones.remove(habitacionAEliminar);
            System.out.println("Habitacion eliminada con éxito.");
        } else {
            System.out.println("Error: No se encontró ningúna habitacion con este numero.");
        }
    }

    private static void buscarHabitacion() {
        System.out.println("\n--- Buscar Habitacion ---");
        System.out.print("Ingresa el número de habitacion a eliminar: ");
        String busqueda = scanner.nextLine();
        boolean encontrado = false;

        for (Habitacion est : listaHabitaciones) {
            if (est.gethabitacionNueva().equalsIgnoreCase(busqueda) || est.getEstado().equals(busqueda)) {
                System.out.println(est.toString());
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron habitaciones que coincidan con la búsqueda.");
        }
    }

    private static void listarHabitacionesPorNumero() {
        System.out.println("\n--- Listar  por numero ---");
        System.out.print("Ingresa el numero de la habitacion: ");
        String estado = scanner.nextLine();
        boolean encontrado = false;

        for (Habitacion est : listaHabitaciones) {
            if (est.getEstado().equalsIgnoreCase(estado)) {
                System.out.println(est.toString());
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron habitaciones con este numero.");
        }
    }

    private static void calcularReserva() {
        System.out.println("\n--- Calcular total de la reserva hecha ---");
        if (listaHabitaciones.isEmpty()) {
            System.out.pr  intln("No hay habitaciones para calcular la reserva.");
            return;
        }

        int precioxNoche = 0;
        for (Habitacion est : listaHabitaciones) {
            precioxNoche += est.getTipoHabitacion();
        }

        double promedio = (double) precioxNoche / listaHabitacion.size();
        System.out.printf("El promedio de la reserva de todas las habitaciones es: %.2f años\n", promedio);
    }

    private static void actualizarInformacion() {
        System.out.println("\n--- Actualizar Información de Habitacion ---");
        System.out.print("Ingresa el número de la Habitacion a actualizar: ");
        String salida = scanner.nextLine();

        Habitacion habitacionAActualizar = null;
        for (Habitacion est : listaHabitaciones) {
            if (est.getTipoHabitacion().equals(salida)) {
                habitacionAActualizar = est;
                break;
            }
        }

        if (habitacionAActualizar != null) {
            System.out.println("Información actual: " + habitacionAActualizar.toString());
            System.out.println("¿Qué deseas actualizar?");
            System.out.println("1. Tipo de habitacion(numHab)");
            System.out.println("2. Disponibilidad");
            System.out.print("Elige una opción: ");
            try {
                int opcionActualizar = scanner.nextInt();
                scanner.nextLine(); 

                switch (opcionActualizar) {
                    case 1:
                        System.out.print("Nueva habitacion: ");
                        String nuevoEstado = scanner.nextLine();
                        habitacionAActualizar.setEstado(nuevoEstado);
                        System.out.println("Estado actualizado con éxito.");
                        break;
                    case 2:
                        int nuevaHabitacion = -1;
                        while (nuevaHabitacion <= 0) {
                            System.out.print("Nueva habitacion: ");
                            nuevaHabitacion = scanner.nextInt();
                            scanner.nextLine();
                            if (nuevaHabitacion <= 0) {
                                System.out.println("La habitacion debe estar desocupada.");
                            }
                        }
                        habitacionAActualizar.setTipoHabitacion(nuevaHabitacion);
                        System.out.println("Habitacion actualizada con éxito.");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, ingresa un número.");
                scanner.nextLine();    
            }
        } else {
            System.out.println("Error: No se encontró ningúna habitacion con ese numero.");
        }
    }
}    
