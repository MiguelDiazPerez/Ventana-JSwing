package Modelo;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private final String nombre;
    private final List<Tarea> tareas;

    public Usuario(String nombre) {
        this.nombre = nombre;
        this.tareas = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public List<Tarea> getTareas() {
        return tareas;
    }
}