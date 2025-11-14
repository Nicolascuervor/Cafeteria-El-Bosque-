package co.cue.cafeteria_el_bosque.patterns.states.concretestates;


import co.cue.cafeteria_el_bosque.models.entities.ItemPedido;
import co.cue.cafeteria_el_bosque.models.entities.Pedido;
import co.cue.cafeteria_el_bosque.patterns.states.EstadoPedido;

public class EstadoListo implements EstadoPedido {


    @Override
    public void agregarItem(Pedido pedido, ItemPedido item) {
        System.out.println("ERROR (EstadoListo): El pedido " + pedido.getId() + " ya está listo.");
    }

    @Override
    public void confirmarPedido(Pedido pedido) {
        System.out.println("INFO (EstadoListo): El pedido " + pedido.getId() + " ya está listo.");
    }

    @Override
    public void ordenLista(Pedido pedido) {
        System.out.println("INFO (EstadoListo): El pedido " + pedido.getId() + " ya fue marcado como listo.");
    }

    @Override
    public void entregarPedido(Pedido pedido) {
        System.out.println("Pedido " + pedido.getId() + " ENTREGADO al cliente en la mesa.");
        pedido.setEstado(new EstadoEntregado());
    }

    @Override
    public void cancelarPedido(Pedido pedido) {
        // NO PERMITIDO (Demasiado tarde para cancelar automáticamente)
        System.out.println("ERROR (EstadoListo): El pedido " + pedido.getId() + " ya está listo y no puede ser cancelado.");
    }
}