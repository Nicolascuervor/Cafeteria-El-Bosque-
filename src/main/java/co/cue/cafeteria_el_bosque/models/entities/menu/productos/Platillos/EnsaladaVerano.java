package co.cue.cafeteria_el_bosque.models.entities.menu.productos.Platillos;

import co.cue.cafeteria_el_bosque.models.entities.menu.PlatoPrincipal;

public class EnsaladaVerano implements PlatoPrincipal {

    @Override
    public String getNombre() {
        return "Ensalada de Verano";
    }

    @Override
    public String getDescripcion() {
        return "Una mezcla ligera de vegetales frescos y aderezo cítrico.";
    }
}
