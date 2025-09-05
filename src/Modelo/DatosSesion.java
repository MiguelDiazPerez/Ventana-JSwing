package Modelo;

public class DatosSesion {
    private final Usuario usuario;

    public DatosSesion(Usuario usuario) {
        this.usuario = usuario;
    }

    public void agregarTarea(Tarea tarea) {
        usuario.getTareas().add(tarea);
    }
}
