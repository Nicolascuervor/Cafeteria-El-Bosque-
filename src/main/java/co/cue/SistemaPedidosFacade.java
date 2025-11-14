package co.cue;

import co.cue.cafeteria_el_bosque.patterns.decorator.Vendible;
import co.cue.cafeteria_el_bosque.models.entities.*;
import co.cue.cafeteria_el_bosque.models.entities.menu.Bebida;
import co.cue.cafeteria_el_bosque.models.entities.menu.IMenuFactory;
import co.cue.cafeteria_el_bosque.models.entities.menu.PlatoPrincipal;
import co.cue.cafeteria_el_bosque.patterns.proxycache.IOrderRepository;
import co.cue.cafeteria_el_bosque.patterns.proxycache.OrderRepositoryProxyCache;
import co.cue.cafeteria_el_bosque.patterns.strategy.EstrategiaEstacionVerano;
import co.cue.cafeteria_el_bosque.patterns.strategy.ISelectorMenuStrategy;

import java.util.List;

public class SistemaPedidosFacade {

    private ISelectorMenuStrategy selectorMenuStrategy;

    private Chef chef;

    private Mesero mesero;

    private Cliente clienteActual;

    private Pedido pedidoActual;

    private IOrderRepository orderRepository;


    public SistemaPedidosFacade() {
        this.chef = new Chef("Chef Principal");
        this.mesero = new Mesero("Mesero A");
        this.selectorMenuStrategy = new EstrategiaEstacionVerano();
        this.orderRepository = new OrderRepositoryProxyCache();
    }



    public void setEstrategiaMenu(ISelectorMenuStrategy estrategia) {
        System.out.println("[Facade] Cambiando estrategia de menú a: "
                + estrategia.getClass().getSimpleName());
        this.selectorMenuStrategy = estrategia;
    }


    public void mostrarMenuActual() {
        System.out.println("--- Mostrando Menú (según " + selectorMenuStrategy.getClass().getSimpleName() + ") ---");

        IMenuFactory factory = this.selectorMenuStrategy.seleccionarFactory();

        Bebida bebida = factory.crearBebida();
        PlatoPrincipal plato = factory.crearPlatoPrincipal();

        System.out.println("Bebida del día: " + bebida.getNombre());
        System.out.println("Plato del día: " + plato.getNombre());
    }


    /** (Observer + State) Inicia un nuevo pedido, crea el contexto y suscribe los observadores. */
    public void iniciarPedido(int clienteId, String clienteNombre) {
        this.clienteActual = new Cliente(clienteId, clienteNombre);
        this.pedidoActual = new Pedido(101 + (int)(Math.random() * 1000), this.clienteActual); // ID aleatorio

        // Suscribir observadores
        this.pedidoActual.addObserver(this.clienteActual);
        this.pedidoActual.addObserver(this.chef);
        this.pedidoActual.addObserver(this.mesero);

        System.out.println("\n[Facade] Pedido " + this.pedidoActual.getId()
                + " iniciado para " + this.clienteActual.getNombre());

        System.out.println("[Facade] Guardando nuevo pedido en la persistencia...");
        this.orderRepository.save(this.pedidoActual);
    }

    /** (Decorator + State) Agrega un ítem (posiblemente decorado) al pedido actual. */

    public void agregarItemAPedido(Vendible vendible, int cantidad) {
        if (this.pedidoActual == null) {
            System.out.println("[Facade] ERROR: Debe iniciar un pedido primero.");
            return;
        }
        ItemPedido item = new ItemPedido(vendible, cantidad);

        this.pedidoActual.agregarItem(item);
    }

    /** (State + Observer) Confirma el pedido, disparando el cambio de estado y las notificaciones. */
    public void confirmarPedido() {
        if (this.pedidoActual == null) {
            System.out.println("[Facade] ERROR: No hay pedido activo.");
            return;
        }

        this.pedidoActual.confirmarPedido();
    }

    public void mostrarOrdenesDelDia() {
        System.out.println("\n[Facade] Solicitando todas las órdenes del día al repositorio...");
        List<Pedido> ordenes = this.orderRepository.getAllOrders();

        System.out.println("[Facade] ---- REPORTE DE ÓRDENES ----");
        if (ordenes.isEmpty()) {
            System.out.println("No hay órdenes registradas.");
            return;
        }

        for (Pedido p : ordenes) {
            System.out.println(" - Pedido #" + p.getId()
                    + " (" + p.getCliente().getNombre() + ")"
                    + " | Estado: " + p.getNombreEstadoActual());
        }
        System.out.println("-----------------------------------");
    }


    /**
     * Simula la acción del Chef
     */
    public void simularChefTermina() {
        System.out.println("\n[SIMULACION] El Chef ha terminado el pedido.");
        this.pedidoActual.ordenLista();
    }

    /**
     * Simula la acción del Mesero
     */
    public void simularMeseroEntrega() {
        System.out.println("\n[SIMULACION] El Mesero ha entregado el pedido.");
        this.pedidoActual.entregarPedido();
    }
}
