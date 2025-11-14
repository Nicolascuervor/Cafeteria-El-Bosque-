package co.cue.cafeteria_el_bosque.models.entities;

import co.cue.cafeteria_el_bosque.models.enums.RolUsuario;

public class Admin extends Usuario {

    public Admin(String nombre) {
        super(nombre, RolUsuario.ADMIN);
    }

}
