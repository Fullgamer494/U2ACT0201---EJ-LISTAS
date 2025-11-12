import manager.HistorialNavegacion;

import java.util.Scanner;

public class Main {
    private static HistorialNavegacion historial = new HistorialNavegacion();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        System.out.println("============================================");
        System.out.println("          HISTORIAL DE NAVEGACION WEB       ");
        System.out.println("============================================");
        System.out.println("Limite maximo: 10 paginas");
        System.out.println("============================================");

        do {
            mostrarMenu();
            opcion = leerOpcion();

            switch(opcion) {
                case 1:
                    agregarPagina();
                    break;
                case 2:
                    historial.navegarAtras();
                    break;
                case 3:
                    historial.navegarAdelante();
                    break;
                case 4:
                    historial.mostrarHistorialCompleto();
                    break;
                case 5:
                    buscarPagina();
                    break;
                case 6:
                    limpiarHistorial();
                    break;
                case 7:
                    historial.mostrarPaginaActual();
                    break;
                case 8:
                    System.out.println("\nGracias por usar el Simulador de Historial!");
                    System.out.println("Cerrando navegador...");
                    break;
                default:
                    System.out.println("\nOpcion invalida. Intente nuevamente.");
            }

            if(opcion != 8) {
                System.out.println("\nPresione Enter para continuar...");
                scanner.nextLine();
            }

        } while(opcion != 8);

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n============================================");
        System.out.println("              MENU PRINCIPAL");
        System.out.println("============================================");
        System.out.println("1. Visitar nueva pagina (agregar al historial)");
        System.out.println("2. Navegar hacia atras");
        System.out.println("3. Navegar hacia adelante");
        System.out.println("4. Mostrar historial completo");
        System.out.println("5. Buscar pagina en el historial");
        System.out.println("6. Limpiar historial");
        System.out.println("7. Mostrar pagina actual");
        System.out.println("8. Salir");
        System.out.println("============================================");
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

    private static void agregarPagina() {
        System.out.println("\n--- VISITAR NUEVA PAGINA ---");

        System.out.print("URL de la pagina: ");
        String url = scanner.nextLine().trim();

        if(url.isEmpty()) {
            System.out.println("La URL no puede estar vacia.");
            return;
        }

        System.out.print("Titulo de la pagina: ");
        String titulo = scanner.nextLine().trim();

        if(titulo.isEmpty()) {
            System.out.println("El titulo no puede estar vacio.");
            return;
        }

        historial.agregarPagina(url, titulo);
    }

    private static void buscarPagina() {
        System.out.println("\n--- BUSCAR EN HISTORIAL ---");

        if(historial.estaVacio()) {
            System.out.println("El historial esta vacio.");
            return;
        }

        System.out.print("Ingrese termino de busqueda (titulo o URL): ");
        String busqueda = scanner.nextLine().trim();

        if(busqueda.isEmpty()) {
            System.out.println("Debe ingresar un termino de busqueda.");
            return;
        }

        historial.buscarPagina(busqueda);
    }

    private static void limpiarHistorial() {
        System.out.println("\n--- LIMPIAR HISTORIAL ---");
        System.out.print("Esta seguro de limpiar todo el historial? (s/n): ");
        String confirmacion = scanner.nextLine().trim().toLowerCase();

        if(confirmacion.equals("s") || confirmacion.equals("si")) {
            historial.limpiarHistorial();
        } else {
            System.out.println("Operacion cancelada.");
        }
    }
}