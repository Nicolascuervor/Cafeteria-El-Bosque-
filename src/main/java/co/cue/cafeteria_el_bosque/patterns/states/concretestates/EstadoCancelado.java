package co.cue.cafeteria_el_bosque.patterns.states.concretestates;


import co.cue.cafeteria_el_bosque.models.entities.ItemPedido;
import co.cue.cafeteria_el_bosque.models.entities.Pedido;
import co.cue.cafeteria_el_bosque.patterns.states.EstadoPedido;

public class EstadoCancelado implements EstadoPedido {

    @Override
    public void agregarItem(Pedido pedido, ItemPedido item) {
        System.out.println("ERROR (EstadoCancelado): El pedido " + pedido.getId() + " está cancelado.");
    }

    @Override
    public void confirmarPedido(Pedido pedido) {
        System.out.println("ERROR (EstadoCancelado): El pedido " + pedido.getId() + " ya está cancelado.");
    }


    @Override
    public void ordenLista(Pedido pedido) {
        System.out.println("ERROR (EstadoCancelado): El pedido " + pedido.getId() + " está cancelado.");
    }


    @Override
    public void entregarPedido(Pedido pedido) {
        System.out.println("ERROR (EstadoCancelado): El pedido " + pedido.getId() + " está cancelado.");
    }

    @Override
    public void cancelarPedido(Pedido pedido) {
        System.out.println("INFO (EstadoCancelado): El pedido " + pedido.getId() + " ya se encuentra cancelado.");
    }
}
