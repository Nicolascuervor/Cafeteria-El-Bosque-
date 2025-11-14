package co.cue.cafeteria_el_bosque.patterns.states.concretestates;


import co.cue.cafeteria_el_bosque.models.entities.ItemPedido;
import co.cue.cafeteria_el_bosque.models.entities.Pedido;
import co.cue.cafeteria_el_bosque.patterns.states.EstadoPedido;

public class EstadoEntregado implements EstadoPedido {

    @Override
    public void agregarItem(Pedido pedido, ItemPedido item) {
        System.out.println("ERROR (EstadoEntregado): El pedido " + pedido.getId() + " ya fue entregado.");
    }

    @Override
    public void confirmarPedido(Pedido pedido) {
        System.out.println("ERROR (EstadoEntregado): El pedido " + pedido.getId() + " ya fue entregado.");
    }

    @Override
    public void ordenLista(Pedido pedido) {
        System.out.println("ERROR (EstadoEntregado): El pedido " + pedido.getId() + " ya fue entregado.");
    }

    @Override
    public void entregarPedido(Pedido pedido) {
        System.out.println("INFO (EstadoEntregado): El pedido " + pedido.getId() + " ya fue entregado.");
    }

    @Override
    public void cancelarPedido(Pedido pedido) {
        System.out.println("ERROR (EstadoEntregado): El pedido " + pedido.getId() + " ya fue entregado y no puede ser cancelado.");
    }
}