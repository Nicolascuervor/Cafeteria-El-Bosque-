package co.cue.cafeteria_el_bosque.models.entities;

import co.cue.cafeteria_el_bosque.models.enums.RolUsuario;
import co.cue.cafeteria_el_bosque.patterns.observers.Observer;

public class Cliente extends Usuario implements Observer {

    private int id;

    public Cliente(int id, String nombre) {
        super(nombre, RolUsuario.CLIENTE);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    /**
     * Implementación del método de actualización (Patrón Observer).
     * El Cliente ahora reacciona directamente a los cambios en los pedidos.
     */
    @Override
    public void update(Pedido pedido) {
        if (pedido.getCliente().getId() != this.getId()) {
            return;
        }

        String estado = pedido.getNombreEstadoActual();
        String mensaje = "";

        switch (estado) {
            case "EstadoPreparando":
                mensaje = "¡Tu pedido #" + pedido.getId() + " está siendo preparado!";
                break;
            case "EstadoListo":
                mensaje = "¡Buenas noticias! Tu pedido #" + pedido.getId() + " está listo y en camino.";
                break;
            case "EstadoEntregado":
                mensaje = "Pedido #" + pedido.getId() + " entregado. ¡Que lo disfrutes!";
                break;
            case "EstadoCancelado":
                mensaje = "Tu pedido #" + pedido.getId() + " ha sido cancelado.";
                break;
            case "EstadoPendiente":
                break;
        }

        if (!mensaje.isEmpty()) {
            System.out.println("   [Notificación CLIENTE (" + this.nombre + ")]:" + mensaje);
        }
    }
}