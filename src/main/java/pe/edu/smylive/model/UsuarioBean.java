package pe.edu.smylive.model;

import java.io.Serializable;
public record UsuarioBean(long id, String nombre, String correo, String rol) implements Serializable {
    public boolean es(String... roles) { for (String r : roles) if (rol.equals(r)) return true; return false; }
}
