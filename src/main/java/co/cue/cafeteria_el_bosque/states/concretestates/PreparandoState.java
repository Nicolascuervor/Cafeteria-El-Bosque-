package co.cue.cafeteria_el_bosque.states.concretestates;

import co.cue.cafeteria_el_bosque.models.entities.Pedido;
import co.cue.cafeteria_el_bosque.models.enums.EstadoPedido;
import org.springframework.stereotype.Component;

@Component
public class PreparandoState implements co.cue.cafeteria_el_bosque.states.EstadoPedido {

    @Override
    public void chefAcepta(Pedido pedido, String tiempoEstimado) {
        throw new IllegalStateException("El pedido ya está EN PREPARACIÓN.");
    }

    @Override
    public void chefTermina(Pedido pedido) {
        System.out.println("El Chef ha terminado de preparar el pedido.");

        // 1. Cambiar el estado
        pedido.setEstado(EstadoPedido.LISTO);

        // 2. Publicar evento para notificar al MESERO
    }

    @Override
    public void meseroEntrega(Pedido pedido) {
        throw new IllegalStateException("El pedido aún está EN PREPARACIÓN, no puede ser entregado.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        // Regla de negocio: se puede cancelar mientras se prepara
        System.out.println("El pedido ha sido CANCELADO (durante preparación).");
        pedido.setEstado(EstadoPedido.CANCELADO);
    }

    @Override
    public EstadoPedido getEstado() {
        return EstadoPedido.PREPARANDO;
    }
}
