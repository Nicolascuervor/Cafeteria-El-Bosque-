package co.cue.cafeteria_el_bosque.patterns.states.concretestates;

import co.cue.cafeteria_el_bosque.models.entities.ItemPedido;
import co.cue.cafeteria_el_bosque.models.entities.Pedido;
import co.cue.cafeteria_el_bosque.patterns.states.EstadoPedido;

public class EstadoPendiente implements EstadoPedido {

    @Override
    public void agregarItem(Pedido pedido, ItemPedido item) {
        // PERMITIDO: El pedido está abierto
        pedido.getItems().add(item);
        System.out.println("Item '" + item.getDetalleItem() + "' agregado al pedido " + pedido.getId());
    }

    @Override
    public void confirmarPedido(Pedido pedido) {
        // TRANSICIÓN: A Preparando
        System.out.println("Pedido " + pedido.getId() + " confirmado. Pasando a PREPARANDO.");
        pedido.setEstado(new EstadoPreparando());
    }

    @Override
    public void cancelarPedido(Pedido pedido) {
        // TRANSICIÓN: A Cancelado
        System.out.println("Pedido " + pedido.getId() + " ha sido CANCELADO.");
        pedido.setEstado(new EstadoCancelado());
    }

    @Override
    public void ordenLista(Pedido pedido) {
        // NO PERMITIDO
        System.out.println("ERROR (EstadoPendiente): El pedido " + pedido.getId() + " aún no se ha confirmado.");
    }

    @Override
    public void entregarPedido(Pedido pedido) {
        // NO PERMITIDO
        System.out.println("ERROR (EstadoPendiente): El pedido " + pedido.getId() + " aún no se ha confirmado.");
    }
}