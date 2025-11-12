package model;

public class Tarea {
    private String descripcion;
    private String prioridad;
    private boolean completada;

    public Tarea(String descripcion, String prioridad) {
        this.descripcion = descripcion;
        this.prioridad = prioridad.toLowerCase();
        this.completada = false;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void setCompletada(boolean completada) {
        this.completada = completada;
    }

    public int getPrioridadNumerica() {
        switch(prioridad) {
            case "alta":
                return 3;
            case "media":
                return 2;
            case "baja":
                return 1;
            default:
                return 0;
        }
    }

    @Override
    public String toString() {
        String estado = completada ? "[COMPLETADA]" : "[PENDIENTE]";
        return estado + " Prioridad: " + prioridad.toUpperCase() + " - " + descripcion;
    }
}