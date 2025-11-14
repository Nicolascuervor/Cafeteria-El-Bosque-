package co.cue.cafeteria_el_bosque.patterns.decorator;

public interface Vendible {

    /**
     * Obtiene el precio. Para el objeto base, es el precio base.
     * Para los decoradores, será el precio base + el costo del decorador.
     */
    double getPrecio();

    /**
     * Obtiene la descripción. Para el objeto base, es el nombre.
     * Para los decoradores, será la descripción base + la del decorador.
     */
    String getDescripcion();
}