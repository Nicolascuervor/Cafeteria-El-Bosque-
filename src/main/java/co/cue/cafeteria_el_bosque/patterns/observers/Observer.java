package co.cue.cafeteria_el_bosque.patterns.observers;

import co.cue.cafeteria_el_bosque.models.entities.Pedido;

public interface Observer {
    void update(Pedido pedido);
}
