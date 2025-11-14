package co.cue.cafeteria_el_bosque.states.concretestates;

import co.cue.cafeteria_el_bosque.models.entities.Pedido;
import co.cue.cafeteria_el_bosque.models.enums.EstadoPedido;


public class CanceladoState implements EstadoPedido {

    private void lanzarErrorTerminal(String accion) {
        throw new IllegalStateException("ERROR: El pedido está CANCELADO. No se puede '" + accion + "'.");
    }

    @Override
    public void chefAcepta(Pedido pedido, String tiempoEstimado) {
        lanzarErrorTerminal("aceptar");
    }

    @Override
    public void chefTermina(Pedido pedido) {
        lanzarErrorTerminal("terminar");
    }

    @Override
    public void meseroEntrega(Pedido pedido) {
        lanzarErrorTerminal("entregar");
    }

    @Override
    public void cancelar(Pedido pedido) {
        lanzarErrorTerminal("cancelar (de nuevo)");
    }

    @Override
    public String getNombreEstado() { return "CANCELADO"; }
}
