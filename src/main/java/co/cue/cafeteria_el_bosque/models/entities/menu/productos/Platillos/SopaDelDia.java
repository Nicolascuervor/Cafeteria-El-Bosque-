package co.cue.cafeteria_el_bosque.models.entities.menu.productos.Platillos;

import co.cue.cafeteria_el_bosque.models.entities.menu.PlatoPrincipal;

public class SopaDelDia implements PlatoPrincipal {

    @Override
    public String getNombre() {
        return "Sopa del Día";
    }

    @Override
    public String getDescripcion() {
        return "Una sopa caliente de vegetales de temporada.";
    }
}
