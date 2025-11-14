package co.cue.cafeteria_el_bosque.patterns.decorator.concretedecorators;

import co.cue.cafeteria_el_bosque.patterns.decorator.ToppingDecorator;
import co.cue.cafeteria_el_bosque.patterns.decorator.Vendible;

public class SinAzucarDecorator extends ToppingDecorator {

    public SinAzucarDecorator(Vendible wrappee) {
        super(wrappee);
    }


    @Override
    public double getPrecio() {
        return super.getPrecio();
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + ", sin azúcar";
    }
}
