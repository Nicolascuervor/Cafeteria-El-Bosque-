package co.cue.cafeteria_el_bosque.models.entities;


import co.cue.cafeteria_el_bosque.patterns.observers.Observer;
import co.cue.cafeteria_el_bosque.patterns.observers.Subject;
import co.cue.cafeteria_el_bosque.patterns.states.EstadoPedido;
import co.cue.cafeteria_el_bosque.patterns.states.concretestates.EstadoPendiente;

import java.util.ArrayList;
import java.util.List;

public class Pedido implements Subject {

    private int id;
    private List<ItemPedido> items;
    private Cliente cliente;
    private EstadoPedido estado;

    private List<Observer> observers;

    public Pedido(int id, Cliente cliente) {
        this.id = id;
        this.cliente = cliente;
        this.items = new ArrayList<>();
        this.estado = new EstadoPendiente();
        this.observers = new ArrayList<>();
    }


    public void agregarItem(ItemPedido item) {
        this.estado.agregarItem(this, item);
    }


    public void confirmarPedido() {
        this.estado.confirmarPedido(this);
    }

    public void ordenLista() {
        this.estado.ordenLista(this);
    }

    public void entregarPedido() {
        this.estado.entregarPedido(this);
    }

    public void cancelarPedido() {
        this.estado.cancelarPedido(this);
    }

    @Override
    public void addObserver(Observer o) {
        System.out.println("SUSCRIPCION: " + o.getClass().getSimpleName() + " suscrito al Pedido " + this.id);
        this.observers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        this.observers.remove(o);
    }

    /**
     * Notifica a todos los suscriptores.
     * El método 'update' del Observer ahora solo necesita el Pedido,
     * ya que el estado está encapsulado dentro del mismo.
     */
    @Override
    public void notifyObservers() {
        for (Observer observer : this.observers) {
            observer.update(this);
        }
    }


    public void setEstado(EstadoPedido nuevoEstado) {
        this.estado = nuevoEstado;

        // --- DISPARADOR DE NOTIFICACIÓN ---
        System.out.println("\n--- NOTIFICANDO OBSERVADORES [Pedido: " + this.id + ", Nuevo Estado: " + getNombreEstadoActual() + "] ---");
        notifyObservers(); // Llama al método de Subject
    }
    public double calcularTotal() {
        double total = 0;
        for (ItemPedido item : items) {
            total += item.calcularSubtotal();
        }
        return total;
    }

    public int getId() { return id; }
    public Cliente getCliente() { return cliente; }


    public List<ItemPedido> getItems() {
        return items;
    }


    public String getNombreEstadoActual() {
        return this.estado.getClass().getSimpleName();
    }
}