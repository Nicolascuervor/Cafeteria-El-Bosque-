package co.cue.cafeteria_el_bosque.models.entities;

import co.cue.cafeteria_el_bosque.patterns.decorator.Vendible;

public class Producto implements Vendible {

    private String nombre;
    private double precioBase;

    public Producto(String nombre, double precioBase) {
        this.nombre = nombre;
        this.precioBase = precioBase;
    }

    @Override
    public double getPrecio() {
        return this.precioBase;
    }

    @Override
    public String getDescripcion() {
        return this.nombre;
    }

    // Getters originales (pueden ser útiles para otras partes)
    public String getNombre() { return nombre; }
    public double getPrecioBase() { return precioBase; }
}