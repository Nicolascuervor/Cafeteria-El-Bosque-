package co.cue.cafeteria_el_bosque.patterns.proxycache;


import co.cue.cafeteria_el_bosque.models.entities.Pedido;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;


public class MySqlOrderRepository implements IOrderRepository {

    private List<Pedido> databaseTable;

    public MySqlOrderRepository() {
        this.databaseTable = new ArrayList<>();
        System.out.println("CONEXION: Abriendo conexión costosa a MySQL...");
    }

    @Override
    public void save(Pedido pedido) {
        // Simula la latencia de una escritura en DB
        simularLatencia(300);
        this.databaseTable.add(pedido);
        System.out.println("-> MySQL: Guardando Pedido #" + pedido.getId());
    }

    @Override
    public Pedido findById(int id) {
        simularLatencia(200);
        System.out.println("-> MySQL: Buscando Pedido #" + id);
        for (Pedido p : this.databaseTable) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }


    @Override
    public List<Pedido> getAllOrders() {
        System.out.println("\n-> MySQL: [OPERACIÓN COSTOSA] Consultando todas las órdenes del día...");

        // Simula una consulta pesada (ej. un JOIN complejo)
        simularLatencia(2000); // 2 segundos de demora

        System.out.println("-> MySQL: Consulta completada.");
        return this.databaseTable;
    }


    private void simularLatencia(long millis) {
        try {
            TimeUnit.MILLISECONDS.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
