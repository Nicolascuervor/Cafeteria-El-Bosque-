package co.cue.cafeteria_el_bosque.models.entities.menu.productos.bebidas;

import co.cue.cafeteria_el_bosque.models.entities.menu.Bebida;

public class Limonada implements Bebida {

    @Override
    public String getNombre() {
        return "Limonada Refrescante";
    }

    @Override
    public int getCalorias() {
        return 90;
    }
}
