package co.cue.cafeteria_el_bosque.states.concretestates;

import co.cue.cafeteria_el_bosque.models.entities.Pedido;
import co.cue.cafeteria_el_bosque.models.enums.EstadoPedido;
import org.springframework.stereotype.Component;

@Component
public class EntregadoState implements co.cue.cafeteria_el_bosque.states.EstadoPedido {
    @Override
    public void chefAcepta(Pedido pedido, String tiempoEstimado) {}

    @Override
    public void chefTermina(Pedido pedido) {}

    @Override
    public void meseroEntrega(Pedido pedido) {}

    @Override
    public void cancelar(Pedido pedido) {}

    @Override
    public EstadoPedido getEstado() {
        return null;
    }
}
