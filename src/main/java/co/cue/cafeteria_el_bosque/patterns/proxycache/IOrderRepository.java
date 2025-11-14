package co.cue.cafeteria_el_bosque.patterns.proxycache;

import co.cue.cafeteria_el_bosque.models.entities.Pedido;

import java.util.List;

public interface IOrderRepository {
    List<Pedido> getAllOrders();
    Pedido findById(int id);
    void save(Pedido pedido);
}
