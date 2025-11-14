package co.cue.cafeteria_el_bosque.patterns.decorator;

public abstract class ToppingDecorator implements Vendible {

    // Referencia al objeto envuelto
    protected Vendible wrappee;


    public ToppingDecorator(Vendible wrappee) {
        this.wrappee = wrappee;
    }


    @Override
    public double getPrecio() {
        return this.wrappee.getPrecio();
    }


    @Override
    public String getDescripcion() {
        return this.wrappee.getDescripcion();
    }
}
