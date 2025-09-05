package Controlador;

import Modelo.DatosLogin;
import Modelo.Usuario;

public class Login {
    public Usuario autenticar(String nombre, String clave, DatosLogin datosLogin) {
        for (Usuario u : datosLogin.getUsuarios()) {
            if (u.getNombre().equalsIgnoreCase(nombre)) {
                return u;
            }
        }
        return null;
    }
}