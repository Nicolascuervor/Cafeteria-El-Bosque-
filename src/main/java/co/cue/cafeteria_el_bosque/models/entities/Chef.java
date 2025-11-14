package co.cue.cafeteria_el_bosque.models.entities;

import co.cue.cafeteria_el_bosque.models.enums.RolUsuario;
import co.cue.cafeteria_el_bosque.patterns.observers.Observer;

public class Chef extends Usuario implements Observer {

    public Chef(String nombre) {
        super(nombre, RolUsuario.CHEF);
    }

    /**
     * Implementación del método de actualización (Patrón Observer).
     */
    @Override
    public void update(Pedido pedido) {
        String estadoActual = pedido.getNombreEstadoActual();

        if ("EstadoPreparando".equals(estadoActual)) {
            System.out.println("   [Notificación CHEF (" + this.nombre + ")]:"
                    + " El pedido #" + pedido.getId()
                    + " ha sido confirmado. ¡A preparar!");

        } else if ("EstadoCancelado".equals(estadoActual)) {
            System.out.println("   [Notificación CHEF (" + this.nombre + ")]:"
                    + " El pedido #" + pedido.getId()
                    + " fue cancelado. Detener preparación.");
        }
    }
}

