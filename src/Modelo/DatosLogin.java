package Modelo;

import java.util.ArrayList;
import java.util.List;

public class DatosLogin {
    private final List<Usuario> usuarios = new ArrayList<>();

    public DatosLogin() {
        usuarios.add(new Usuario("diego"));
        usuarios.add(new Usuario("miguel"));
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }
}