package manager;

import model.PaginaWeb;

import java.util.ArrayList;
import java.util.List;

public class HistorialNavegacion {
    private List<PaginaWeb> historial;
    private int indiceActual;
    private static final int LIMITE_PAGINAS = 10;

    public HistorialNavegacion() {
        historial = new ArrayList<>();
        indiceActual = -1;
    }

    public void agregarPagina(String url, String titulo) {
        PaginaWeb nuevaPagina = new PaginaWeb(url, titulo);

        if(indiceActual < historial.size() - 1) {
            for(int i = historial.size() - 1; i > indiceActual; i--) {
                historial.remove(i);
            }
        }

        historial.add(nuevaPagina);
        indiceActual++;

        while(historial.size() > LIMITE_PAGINAS) {
            historial.remove(0);
            indiceActual--;
        }

        System.out.println("\nPagina agregada al historial!");
        System.out.println("Pagina actual: " + nuevaPagina);
    }

    public void navegarAtras() {
        if(historial.isEmpty()) {
            System.out.println("\nEl historial esta vacio.");
            return;
        }

        if(indiceActual <= 0) {
            System.out.println("\nNo hay paginas anteriores en el historial.");
            return;
        }

        indiceActual--;
        System.out.println("\nNavegando hacia atras...");
        System.out.println("Pagina actual: " + historial.get(indiceActual));
    }

    public void navegarAdelante() {
        if(historial.isEmpty()) {
            System.out.println("\nEl historial esta vacio.");
            return;
        }

        if(indiceActual >= historial.size() - 1) {
            System.out.println("\nNo hay paginas siguientes en el historial.");
            return;
        }

        indiceActual++;
        System.out.println("\nNavegando hacia adelante...");
        System.out.println("Pagina actual: " + historial.get(indiceActual));
    }

    public void mostrarHistorialCompleto() {
        if(historial.isEmpty()) {
            System.out.println("\nEl historial esta vacio.");
            return;
        }

        System.out.println("\n========================================");
        System.out.println("        HISTORIAL DE NAVEGACION");
        System.out.println("========================================");
        System.out.println("Total de paginas: " + historial.size());
        System.out.println("Limite maximo: " + LIMITE_PAGINAS + " paginas");
        System.out.println();

        for(int i = 0; i < historial.size(); i++) {
            String marcador = "";
            if(i == indiceActual) {
                marcador = " <-- PAGINA ACTUAL";
            } else if(i < indiceActual) {
                marcador = " (atras)";
            } else {
                marcador = " (adelante)";
            }

            System.out.println((i + 1) + ". " + historial.get(i) + marcador);
        }
        System.out.println("========================================");
    }

    public void buscarPagina(String busqueda) {
        if(historial.isEmpty()) {
            System.out.println("\nEl historial esta vacio.");
            return;
        }

        System.out.println("\n--- RESULTADOS DE BUSQUEDA ---");
        boolean encontrado = false;

        for(int i = 0; i < historial.size(); i++) {
            PaginaWeb pagina = historial.get(i);
            if(pagina.getTitulo().toLowerCase().contains(busqueda.toLowerCase()) ||
                    pagina.getUrl().toLowerCase().contains(busqueda.toLowerCase())) {
                System.out.println((i + 1) + ". " + pagina);
                encontrado = true;
            }
        }

        if(!encontrado) {
            System.out.println("No se encontraron paginas que coincidan con: " + busqueda);
        }
    }

    public void limpiarHistorial() {
        if(historial.isEmpty()) {
            System.out.println("\nEl historial ya esta vacio.");
            return;
        }

        int cantidad = historial.size();
        historial.clear();
        indiceActual = -1;

        System.out.println("\nHistorial limpiado exitosamente.");
        System.out.println("Se eliminaron " + cantidad + " paginas del historial.");
    }

    public void mostrarPaginaActual() {
        if(historial.isEmpty() || indiceActual < 0) {
            System.out.println("\nNo hay pagina actual.");
            return;
        }

        System.out.println("\n--- PAGINA ACTUAL ---");
        System.out.println(historial.get(indiceActual));
        System.out.println("Posicion: " + (indiceActual + 1) + " de " + historial.size());
    }

    public boolean estaVacio() {
        return historial.isEmpty();
    }

    public int getCantidadPaginas() {
        return historial.size();
    }
}