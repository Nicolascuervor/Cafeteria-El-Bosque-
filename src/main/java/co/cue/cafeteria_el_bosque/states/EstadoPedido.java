package co.cue.cafeteria_el_bosque.states;

import co.cue.cafeteria_el_bosque.models.entities.Pedido;

public interface EstadoPedido {

    void chefAcepta(Pedido pedido, String tiempoEstimado);

    void chefTermina(Pedido pedido);

    void meseroEntrega(Pedido pedido);

    void cancelar(Pedido pedido);

    co.cue.cafeteria_el_bosque.models.enums.EstadoPedido getEstado();
}
