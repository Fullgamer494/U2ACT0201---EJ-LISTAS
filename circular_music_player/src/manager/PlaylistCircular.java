package manager;

import model.Cancion;

import java.util.ArrayList;
import java.util.List;

public class PlaylistCircular {
    private List<Cancion> playlist;
    private int indiceActual;

    public PlaylistCircular() {
        playlist = new ArrayList<>();
        indiceActual = -1;
    }

    public void agregarCancion(String titulo, String artista) {
        Cancion nuevaCancion = new Cancion(titulo, artista);
        playlist.add(nuevaCancion);

        if(indiceActual == -1) {
            indiceActual = 0;
        }

        System.out.println("Cancion agregada exitosamente!");
    }

    public void reproducirSiguiente() {
        if(playlist.isEmpty()) {
            System.out.println("La playlist esta vacia.");
            return;
        }

        indiceActual = (indiceActual + 1) % playlist.size();
        System.out.println("\nReproduciendo: " + playlist.get(indiceActual));
    }

    public void reproducirAnterior() {
        if(playlist.isEmpty()) {
            System.out.println("La playlist esta vacia.");
            return;
        }

        indiceActual = (indiceActual - 1 + playlist.size()) % playlist.size();
        System.out.println("\nReproduciendo: " + playlist.get(indiceActual));
    }

    public void eliminarCancionActual() {
        if(playlist.isEmpty()) {
            System.out.println("La playlist esta vacia.");
            return;
        }

        System.out.println("Cancion eliminada: " + playlist.get(indiceActual));
        playlist.remove(indiceActual);

        if(playlist.isEmpty()) {
            indiceActual = -1;
            System.out.println("La playlist esta ahora vacia.");
        } else {
            indiceActual = indiceActual % playlist.size();
            System.out.println("Ahora reproduciendo: " + playlist.get(indiceActual));
        }
    }

    public void mostrarCancionActual() {
        if(playlist.isEmpty()) {
            System.out.println("La playlist esta vacia.");
            return;
        }

        System.out.println("\nCancion actual: " + playlist.get(indiceActual));
    }

    public void mostrarTodasLasCanciones() {
        if(playlist.isEmpty()) {
            System.out.println("La playlist esta vacia.");
            return;
        }

        System.out.println("\n--- PLAYLIST COMPLETA ---");
        System.out.println("Total de canciones: " + playlist.size());
        System.out.println();

        for(int i = 0; i < playlist.size(); i++) {
            String marcador = (i == indiceActual) ? " <-- ACTUAL" : "";
            System.out.println((i + 1) + ". " + playlist.get(i) + marcador);
        }
    }

    public void modoAleatorio() {
        if(playlist.isEmpty()) {
            System.out.println("La playlist esta vacia.");
            return;
        }

        List<Cancion> cancionesRestantes = new ArrayList<>(playlist);
        System.out.println("\n--- MODO ALEATORIO ACTIVADO ---");
        System.out.println("Se reproduciran todas las canciones en orden aleatorio sin repetir.");
        System.out.println();

        int contador = 1;
        while(!cancionesRestantes.isEmpty()) {
            int indiceAleatorio = (int)(Math.random() * cancionesRestantes.size());
            Cancion cancionAleatoria = cancionesRestantes.get(indiceAleatorio);

            System.out.println(contador + ". Reproduciendo: " + cancionAleatoria);
            cancionesRestantes.remove(indiceAleatorio);
            contador++;
        }

        System.out.println("\nTodas las canciones han sido reproducidas en modo aleatorio.");
    }

    public boolean estaVacia() {
        return playlist.isEmpty();
    }

    public int getCantidadCanciones() {
        return playlist.size();
    }
}