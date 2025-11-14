package co.cue.cafeteria_el_bosque.models.entities;

import co.cue.cafeteria_el_bosque.models.enums.RolUsuario;

public abstract class Usuario {

    protected String nombre;
    protected RolUsuario rol;

    public Usuario(String nombre, RolUsuario rol) {
        this.nombre = nombre;
        this.rol = rol;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public RolUsuario getRol() {
        return rol;
    }
}
