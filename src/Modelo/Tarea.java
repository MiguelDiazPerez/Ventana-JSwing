package Modelo;

public class Tarea {
    private final String descripcion;
    private final Prioridad prioridad;
    private final boolean completada;

    public Tarea(String descripcion, Prioridad prioridad, boolean completada) {
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.completada = completada;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    public boolean isCompletada() {
        return completada;
    }
}