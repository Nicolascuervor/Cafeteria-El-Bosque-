package co.cue.cafeteria_el_bosque.models.entities;

import co.cue.cafeteria_el_bosque.models.enums.RolUsuario;
import co.cue.cafeteria_el_bosque.patterns.observers.Observer;

public class Mesero extends Usuario implements Observer {

    public Mesero(String nombre) {
        super(nombre, RolUsuario.MESERO);
    }

    /**
     * Implementación del método de actualización (Patrón Observer).
     */
    @Override
    public void update(Pedido pedido) {
        if ("EstadoListo".equals(pedido.getNombreEstadoActual())) {
            System.out.println("   [Notificación MESERO (" + this.nombre + ")]:"
                    + " El pedido #" + pedido.getId()
                    + " está LISTO. Recoger de cocina y entregar a mesa.");
        }
    }
}
