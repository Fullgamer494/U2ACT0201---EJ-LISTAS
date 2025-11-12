import model.Tarea;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<Tarea> listaTareas = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            mostrarMenu();
            opcion = leerOpcion();

            switch(opcion) {
                case 1:
                    agregarTarea();
                    break;
                case 2:
                    marcarTareaCompletada();
                    break;
                case 3:
                    mostrarTodasLasTareas();
                    break;
                case 4:
                    buscarTareaPorDescripcion();
                    break;
                case 5:
                    mostrarTareasAltaPrioridad();
                    break;
                case 6:
                    System.out.println("\nSaliendo del programa...");
                    break;
                default:
                    System.out.println("\nOpcion invalida. Intente nuevamente.");
            }

            if(opcion != 6) {
                System.out.println("\nPresione Enter para continuar...");
                scanner.nextLine();
            }

        } while(opcion != 6);

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n========================================");
        System.out.println("    GESTION DE TAREAS PENDIENTES");
        System.out.println("========================================");
        System.out.println("1. Agregar nueva tarea");
        System.out.println("2. Marcar tarea como completada");
        System.out.println("3. Mostrar todas las tareas pendientes");
        System.out.println("4. Buscar tarea por descripcion");
        System.out.println("5. Mostrar tareas de alta prioridad");
        System.out.println("6. Salir");
        System.out.println("========================================");
        System.out.print("Seleccione una opcion: ");
    }

    private static int leerOpcion() {
        try {
            int opcion = Integer.parseInt(scanner.nextLine());
            return opcion;
        } catch(NumberFormatException e) {
            return -1;
        }
    }

    private static void agregarTarea() {
        System.out.println("\n--- AGREGAR NUEVA TAREA ---");

        System.out.print("Descripcion de la tarea: ");
        String descripcion = scanner.nextLine();

        System.out.print("Prioridad (alta/media/baja): ");
        String prioridad = scanner.nextLine();

        if(!prioridad.equalsIgnoreCase("alta") &&
                !prioridad.equalsIgnoreCase("media") &&
                !prioridad.equalsIgnoreCase("baja")) {
            System.out.println("\nPrioridad invalida. La tarea no fue agregada.");
            return;
        }

        Tarea nuevaTarea = new Tarea(descripcion, prioridad);

        // Reto adicional: Insertar ordenado por prioridad
        insertarOrdenado(nuevaTarea);

        System.out.println("\nTarea agregada exitosamente!");
    }

    // Reto adicional: Metodo que ordena las tareas por prioridad automaticamente al insertar
    private static void insertarOrdenado(Tarea nuevaTarea) {
        int indice = 0;
        for(int i = 0; i < listaTareas.size(); i++) {
            if(listaTareas.get(i).getPrioridadNumerica() < nuevaTarea.getPrioridadNumerica()) {
                indice = i;
                break;
            }
            indice = i + 1;
        }
        listaTareas.add(indice, nuevaTarea);
    }

    private static void marcarTareaCompletada() {
        System.out.println("\n--- MARCAR TAREA COMO COMPLETADA ---");

        if(listaTareas.isEmpty()) {
            System.out.println("\nNo hay tareas en la lista.");
            return;
        }

        System.out.println("\nTareas pendientes:");
        List<Tarea> tareasPendientes = new ArrayList<>();
        for(int i = 0; i < listaTareas.size(); i++) {
            if(!listaTareas.get(i).isCompletada()) {
                tareasPendientes.add(listaTareas.get(i));
                System.out.println((i + 1) + ". " + listaTareas.get(i));
            }
        }

        if(tareasPendientes.isEmpty()) {
            System.out.println("\nTodas las tareas estan completadas!");
            return;
        }

        System.out.print("\nIngrese el numero de tarea a completar: ");
        try {
            int numTarea = Integer.parseInt(scanner.nextLine()) - 1;

            if(numTarea >= 0 && numTarea < listaTareas.size()) {
                if(!listaTareas.get(numTarea).isCompletada()) {
                    listaTareas.get(numTarea).setCompletada(true);
                    // Eliminar de la lista
                    listaTareas.remove(numTarea);
                    System.out.println("\nTarea marcada como completada y eliminada de la lista!");
                } else {
                    System.out.println("\nEsta tarea ya estaba completada.");
                }
            } else {
                System.out.println("\nNumero de tarea invalido.");
            }
        } catch(NumberFormatException e) {
            System.out.println("\nEntrada invalida.");
        }
    }

    private static void mostrarTodasLasTareas() {
        System.out.println("\n--- TODAS LAS TAREAS PENDIENTES ---");

        if(listaTareas.isEmpty()) {
            System.out.println("\nNo hay tareas en la lista.");
            return;
        }

        System.out.println("\nTotal de tareas: " + listaTareas.size());
        System.out.println();

        for(int i = 0; i < listaTareas.size(); i++) {
            System.out.println((i + 1) + ". " + listaTareas.get(i));
        }
    }

    private static void buscarTareaPorDescripcion() {
        System.out.println("\n--- BUSCAR TAREA ---");

        if(listaTareas.isEmpty()) {
            System.out.println("\nNo hay tareas en la lista.");
            return;
        }

        System.out.print("Ingrese la descripcion a buscar: ");
        String busqueda = scanner.nextLine().toLowerCase();

        System.out.println("\nResultados de la busqueda:");
        boolean encontrado = false;

        for(int i = 0; i < listaTareas.size(); i++) {
            if(listaTareas.get(i).getDescripcion().toLowerCase().contains(busqueda)) {
                System.out.println((i + 1) + ". " + listaTareas.get(i));
                encontrado = true;
            }
        }

        if(!encontrado) {
            System.out.println("\nNo se encontraron tareas con esa descripcion.");
        }
    }

    private static void mostrarTareasAltaPrioridad() {
        System.out.println("\n--- TAREAS DE ALTA PRIORIDAD ---");

        if(listaTareas.isEmpty()) {
            System.out.println("\nNo hay tareas en la lista.");
            return;
        }

        boolean encontrado = false;

        for(int i = 0; i < listaTareas.size(); i++) {
            if(listaTareas.get(i).getPrioridad().equals("alta")) {
                System.out.println((i + 1) + ". " + listaTareas.get(i));
                encontrado = true;
            }
        }

        if(!encontrado) {
            System.out.println("\nNo hay tareas de alta prioridad.");
        }
    }
}