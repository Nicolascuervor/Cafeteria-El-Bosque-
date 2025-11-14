package co.cue.cafeteria_el_bosque.models.entities.menu.concretefactory;

import co.cue.cafeteria_el_bosque.models.entities.menu.Bebida;
import co.cue.cafeteria_el_bosque.models.entities.menu.IMenuFactory;
import co.cue.cafeteria_el_bosque.models.entities.menu.PlatoPrincipal;
import co.cue.cafeteria_el_bosque.models.entities.menu.productos.Platillos.EnsaladaVerano;
import co.cue.cafeteria_el_bosque.models.entities.menu.productos.bebidas.Limonada;

public class VeranoFactory implements IMenuFactory {

    @Override
    public Bebida crearBebida() {
        // Instancia la bebida específica de verano
        return new Limonada();
    }

    @Override
    public PlatoPrincipal crearPlatoPrincipal() {
        // Instancia el plato específico de verano
        return new EnsaladaVerano();
    }
}
