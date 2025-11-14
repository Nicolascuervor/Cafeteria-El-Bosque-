package co.cue.cafeteria_el_bosque.patterns.decorator.concretedecorators;

import co.cue.cafeteria_el_bosque.patterns.decorator.ToppingDecorator;
import co.cue.cafeteria_el_bosque.patterns.decorator.Vendible;

public class ExtraLecheDecorator extends ToppingDecorator {

    private double costoAdicional = 0.50;

    public ExtraLecheDecorator(Vendible wrappee) {
        super(wrappee);
    }

    /**
     * Sobrescribe el método para añadir el costo adicional.
     */
    @Override
    public double getPrecio() {
        return super.getPrecio() + this.costoAdicional;
    }

    /**
     * Sobrescribe el método para añadir la descripción.
     */
    @Override
    public String getDescripcion() {
        return super.getDescripcion() + ", con extra leche";
    }
}
