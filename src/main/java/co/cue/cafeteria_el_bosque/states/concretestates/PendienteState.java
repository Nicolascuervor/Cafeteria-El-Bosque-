package co.cue.cafeteria_el_bosque.states.concretestates;

import co.cue.cafeteria_el_bosque.models.entities.Pedido;
import co.cue.cafeteria_el_bosque.models.enums.EstadoPedido;

/**
 * Implementación concreta del Estado "Pendiente".
 * Define qué transiciones son válidas y cuáles no.
 */
public class PendienteState implements co.cue.cafeteria_el_bosque.states.EstadoPedido {

    @Override
    public void chefAcepta(Pedido pedido, String tiempoEstimado) {
        // --- ¡Transición VÁLIDA! ---

        System.out.println("[Estado PENDIENTE]: El chef ha aceptado el pedido #" + pedido.getId() +
                ". Tiempo estimado: " + tiempoEstimado);

        // El estado actual (PendienteState) es responsable de
        // instanciar y asignar el SIGUIENTE estado (PreparandoState) al Pedido.

        // ¡Aquí ocurre la transición de estado!
        pedido.setEstado(new PreparandoState());
    }

    @Override
    public void chefTermina(Pedido pedido) {
        // --- Transición INVÁLIDA ---
        // No se puede "terminar" un pedido que ni siquiera ha empezado.

        throw new IllegalStateException("ERROR [Estado PENDIENTE]: No se puede 'terminar' un pedido (ID: " +
                pedido.getId() + ") que aún está PENDIENTE.");
    }

    @Override
    public void meseroEntrega(Pedido pedido) {
        // --- Transición INVÁLIDA ---
        // No se puede "entregar" un pedido pendiente.

        throw new IllegalStateException("ERROR [Estado PENDIENTE]: No se puede 'entregar' un pedido (ID: " +
                pedido.getId() + ") que aún está PENDIENTE.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        // --- ¡Transición VÁLIDA! ---
        // Un cliente o administrador puede cancelar un pedido pendiente.

        System.out.println("[Estado PENDIENTE]: El pedido #" + pedido.getId() + " ha sido CANCELADO.");

        // El estado "Cancelado" es un estado terminal.
        pedido.setEstado(new CanceladoState());
    }

    @Override
    public EstadoPedido getEstado() {
        return EstadoPedido.PENDIENTE;
    }

}