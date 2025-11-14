package co.cue.cafeteria_el_bosque.models.entities;

import co.cue.cafeteria_el_bosque.observers.Observer;
import co.cue.cafeteria_el_bosque.observers.Subject;
import co.cue.cafeteria_el_bosque.states.EstadoPedido;
import co.cue.cafeteria_el_bosque.states.concretestates.PendienteState;

import java.util.ArrayList;
import java.util.List;

/**
 * Nuestra clase Pedido. Es un POJO "Rico" que actúa como
 * Contexto (State) y Sujeto (Observer).
 */
public class Pedido implements Subject {

    // --- Campos de Dominio ---
    private final Long id;
    private final List<ItemPedido> items;
    private final Cliente cliente;
    private static long contadorId = 0; // Simulación de Autoincremental

    // --- Implementación del Patrón State ---

    /**
     * El 'Pedido' (Contexto) mantiene una referencia a su estado actual.
     * No sabe qué estado es, solo delega las acciones a él.
     */
    private EstadoPedido estadoActual;

    // --- Implementación del Patrón Observer ---

    /**
     * El 'Pedido' (Sujeto) mantiene una lista de sus observadores.
     * (Esta lista NO es persistente, es de tiempo de ejecución).
     */
    private final List<Observer> observers = new ArrayList<>();


    /**
     * Constructor
     */
    public Pedido(Cliente cliente, List<ItemPedido> items) {
        this.id = ++contadorId;
        this.cliente = cliente;
        this.items = items;

        this.estadoActual = new PendienteState();
    }


    public void setEstado(EstadoPedido nuevoEstado) {
        this.estadoActual = nuevoEstado;
        System.out.println("[PEDIDO " + this.id + "]: Nuevo estado -> " + nuevoEstado.getNombreEstado());


        this.notifyObservers(); // Se notifica el cambio a los observadores
    }

    /**
     * Estos son los métodos públicos que la 'Facade' llamará.
     * El Pedido no sabe CÓMO manejar la acción,
     * simplemente DELEGA la llamada a su estado actual.
     */
    public void chefAcepta(String tiempoEstimado) {
        // Delegamos la acción al objeto Estado
        this.estadoActual.chefAcepta(this, tiempoEstimado);
    }

    public void chefTermina() {
        this.estadoActual.chefTermina(this);
    }

    public void meseroEntrega() {
        this.estadoActual.meseroEntrega(this);
    }

    public void cancelar() {
        this.estadoActual.cancelar(this);
    }


    @Override
    public void addObserver(Observer o) {
        if (!observers.contains(o)) {
            observers.add(o);
        }
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        System.out.println("[Subject-Pedido " + this.id + "]: Notificando a " + observers.size() + " observadores...");
        // Notificamos a cada observador
        for (Observer observer : observers) {
            observer.update(this); // Pasamos este Pedido (el contexto)
        }
    }


    public Long getId() { return id; }

    public Cliente getCliente() {
        return cliente;
    }

    public String getEstadoActualNombre() {
        return this.estadoActual.getEstado().name();
    }
}