package co.cue.cafeteria_el_bosque.patterns.proxycache;

import co.cue.cafeteria_el_bosque.models.entities.Pedido;

import java.util.List;

public class OrderRepositoryProxyCache implements IOrderRepository {

    private IOrderRepository realRepository;

    private List<Pedido> cache = null;

    public OrderRepositoryProxyCache() {
        this.realRepository = new MySqlOrderRepository();
    }

    @Override
    public void save(Pedido pedido) {
        System.out.println("PROXY: Enviando escritura a MySQL...");
        this.realRepository.save(pedido);
        if (this.cache != null) {
            System.out.println("PROXY: Actualizando caché local con Pedido #" + pedido.getId());
            this.cache.add(pedido);
        }
    }


    @Override
    public List<Pedido> getAllOrders() {
        System.out.println("\nPROXY: Petición recibida para 'getAllOrders'.");

        if (this.cache == null) {
            System.out.println("PROXY: Caché vacía. Realizando llamada costosa a MySQL...");
            this.cache = this.realRepository.getAllOrders();

        } else {
            System.out.println("PROXY: Caché activa. Devolviendo resultados (instantáneo).");
        }

        return this.cache;
    }

    @Override
    public Pedido findById(int id) {
        if (this.cache != null) {
            for (Pedido p : this.cache) {
                if (p.getId() == id) {
                    System.out.println("PROXY: Pedido #" + id + " encontrado en caché.");
                    return p;
                }
            }
        }
        System.out.println("PROXY: Pedido #" + id + " no está en caché. Buscando en MySQL...");
        return this.realRepository.findById(id);
    }
}