package co.cue.cafeteria_el_bosque.models.entities;

import co.cue.cafeteria_el_bosque.patterns.decorator.Vendible;


public class ItemPedido {

    private Vendible vendible;
    private int cantidad;


    public ItemPedido(Vendible vendible, int cantidad) {
        this.vendible = vendible;
        this.cantidad = cantidad;
    }


    public double calcularSubtotal() {
        return this.vendible.getPrecio() * this.cantidad;
    }


    public Vendible getVendible() {
        return vendible;
    }

    public int getCantidad() {
        return cantidad;
    }


    public String getDetalleItem() {
        return this.cantidad + "x " + this.vendible.getDescripcion();
    }
}