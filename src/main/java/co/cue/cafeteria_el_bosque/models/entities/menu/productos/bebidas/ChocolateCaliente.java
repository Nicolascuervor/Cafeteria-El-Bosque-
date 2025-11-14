package co.cue.cafeteria_el_bosque.models.entities.menu.productos.bebidas;

import co.cue.cafeteria_el_bosque.models.entities.menu.Bebida;

public class ChocolateCaliente implements Bebida {

    @Override
    public String getNombre() {
        return "Chocolate Caliente Espeso";
    }

    @Override
    public int getCalorias() {
        return 250;
    }
}
