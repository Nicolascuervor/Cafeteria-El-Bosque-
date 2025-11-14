package co.cue.cafeteria_el_bosque.models.entities.menu.concretefactory;

import co.cue.cafeteria_el_bosque.models.entities.menu.Bebida;
import co.cue.cafeteria_el_bosque.models.entities.menu.IMenuFactory;
import co.cue.cafeteria_el_bosque.models.entities.menu.PlatoPrincipal;
import co.cue.cafeteria_el_bosque.models.entities.menu.productos.Platillos.SopaDelDia;
import co.cue.cafeteria_el_bosque.models.entities.menu.productos.bebidas.ChocolateCaliente;

public class InviernoFactory implements IMenuFactory {

    @Override
    public Bebida crearBebida() {
        return new ChocolateCaliente();
    }

    @Override
    public PlatoPrincipal crearPlatoPrincipal() {
        return new SopaDelDia();
    }
}
