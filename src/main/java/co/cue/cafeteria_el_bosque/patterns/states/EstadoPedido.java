package co.cue.cafeteria_el_bosque.patterns.states;

import co.cue.cafeteria_el_bosque.models.entities.ItemPedido;
import co.cue.cafeteria_el_bosque.models.entities.Pedido;

public interface EstadoPedido {

    void agregarItem(Pedido pedido, ItemPedido item);


    /** Transiciónes de estado **/

    void confirmarPedido(Pedido pedido);

    void ordenLista(Pedido pedido);

    void entregarPedido(Pedido pedido);

    void cancelarPedido(Pedido pedido);

}
