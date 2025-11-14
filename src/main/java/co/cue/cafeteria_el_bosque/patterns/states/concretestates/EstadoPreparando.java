package co.cue.cafeteria_el_bosque.patterns.states.concretestates;


import co.cue.cafeteria_el_bosque.models.entities.ItemPedido;
import co.cue.cafeteria_el_bosque.models.entities.Pedido;
import co.cue.cafeteria_el_bosque.patterns.states.EstadoPedido;

public class EstadoPreparando implements EstadoPedido {

    @Override
    public void agregarItem(Pedido pedido, ItemPedido item) {
        // NO PERMITIDO
        System.out.println("ERROR (EstadoPreparando): No se pueden agregar items. El pedido " + pedido.getId() + " ya está en preparación.");
    }

    @Override
    public void confirmarPedido(Pedido pedido) {
        // NO PERMITIDO (Ya está confirmado)
        System.out.println("INFO (EstadoPreparando): El pedido " + pedido.getId() + " ya está en preparación.");
    }

    @Override
    public void ordenLista(Pedido pedido) {
        // TRANSICIÓN: A Listo
        System.out.println("Pedido " + pedido.getId() + " está LISTO para entregar (Chef -> Mesero).");
        pedido.setEstado(new EstadoListo());
    }

    @Override
    public void entregarPedido(Pedido pedido) {
        // NO PERMITIDO
        System.out.println("ERROR (EstadoPreparando): El pedido " + pedido.getId() + " aún no está listo.");
    }

    @Override
    public void cancelarPedido(Pedido pedido) {
        // PERMITIDO (Ej. El cliente se arrepiente, o se acaba un ingrediente)
        System.out.println("Pedido " + pedido.getId() + " ha sido CANCELADO (durante preparación).");
        pedido.setEstado(new EstadoCancelado());
    }
}
