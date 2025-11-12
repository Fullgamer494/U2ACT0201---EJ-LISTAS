import manager.PlaylistCircular;

import java.util.Scanner;

public class Main {
    private static PlaylistCircular playlist = new PlaylistCircular();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        System.out.println("===========================================");
        System.out.println("   BIENVENIDO A PLAYLIST MUSICAL CIRCULAR");
        System.out.println("===========================================");

        do {
            mostrarMenu();
            opcion = leerOpcion();

            switch(opcion) {
                case 1:
                    agregarCancion();
                    break;
                case 2:
                    playlist.reproducirSiguiente();
                    break;
                case 3:
                    playlist.reproducirAnterior();
                    break;
                case 4:
                    playlist.eliminarCancionActual();
                    break;
                case 5:
                    playlist.mostrarCancionActual();
                    break;
                case 6:
                    playlist.mostrarTodasLasCanciones();
                    break;
                case 7:
                    playlist.modoAleatorio();
                    break;
                case 8:
                    System.out.println("\nGracias por usar Playlist Musical Circular!");
                    System.out.println("Saliendo del programa...");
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
        System.out.println("\n===========================================");
        System.out.println("              MENU PRINCIPAL");
        System.out.println("===========================================");
        System.out.println("1. Agregar cancion");
        System.out.println("2. Reproducir siguiente cancion");
        System.out.println("3. Reproducir cancion anterior");
        System.out.println("4. Eliminar cancion actual");
        System.out.println("5. Mostrar cancion actual");
        System.out.println("6. Mostrar todas las canciones");
        System.out.println("7. Modo aleatorio");
        System.out.println("8. Salir");
        System.out.println("===========================================");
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

    private static void agregarCancion() {
        System.out.println("\n--- AGREGAR NUEVA CANCION ---");

        System.out.print("Titulo de la cancion: ");
        String titulo = scanner.nextLine();

        if(titulo.trim().isEmpty()) {
            System.out.println("El titulo no puede estar vacio.");
            return;
        }

        System.out.print("Artista: ");
        String artista = scanner.nextLine();

        if(artista.trim().isEmpty()) {
            System.out.println("El artista no puede estar vacio.");
            return;
        }

        playlist.agregarCancion(titulo, artista);
    }
}