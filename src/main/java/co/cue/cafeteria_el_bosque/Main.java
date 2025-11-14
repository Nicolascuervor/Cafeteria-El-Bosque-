package co.cue.cafeteria_el_bosque;


import co.cue.SistemaPedidosFacade;
import co.cue.cafeteria_el_bosque.models.entities.Producto;
import co.cue.cafeteria_el_bosque.patterns.decorator.Vendible;
import co.cue.cafeteria_el_bosque.patterns.decorator.concretedecorators.ExtraLecheDecorator;
import co.cue.cafeteria_el_bosque.patterns.decorator.concretedecorators.SinAzucarDecorator;
import co.cue.cafeteria_el_bosque.patterns.strategy.EstrategiaEstacionInvierno;
import co.cue.cafeteria_el_bosque.patterns.strategy.EstrategiaEstacionVerano;

import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {

    private static SistemaPedidosFacade cafeteria = new SistemaPedidosFacade();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN DE CAFETERÍA ===");
        mostrarMenuPrincipal();
        scanner.close();
        System.out.println("Cerrando sistema.");
    }

    /**
     * Bucle principal del menú (Refactorizado con opción de Strategy).
     */
    private static void mostrarMenuPrincipal() {
        boolean ejecutando = true;

        while (ejecutando) {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Ver Menú del Día (AF + Strategy)");
            System.out.println("2. Iniciar Nuevo Pedido (State + Proxy)");
            System.out.println("3. Agregar Item al Pedido Actual (Decorator)");
            System.out.println("4. Confirmar Pedido Actual (State + Observer)");
            System.out.println("5. [Simulación] Chef: Orden Lista");
            System.out.println("6. [Simulación] Mesero: Pedido Entregado");
            System.out.println("7. CAMBIAR ESTRATEGIA DE MENÚ (Strategy)");
            System.out.println("8. MOSTRAR ÓRDENES DEL DÍA (Proxy Cache)"); // NUEVA OPCIÓN
            System.out.println("9. Salir"); // Opción de salida actualizada
            System.out.print("Seleccione una opción: ");

            try {
                int opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1:
                        cafeteria.mostrarMenuActual();
                        break;
                    case 2:
                        gestionarIniciarPedido();
                        break;
                    case 3:
                        gestionarAgregarItem();
                        break;
                    case 4:
                        cafeteria.confirmarPedido();
                        break;
                    case 5:
                        cafeteria.simularChefTermina();
                        break;
                    case 6:
                        cafeteria.simularMeseroEntrega();
                        break;
                    case 7:
                        gestionarCambioEstrategia();
                        break;
                    case 8:
                        cafeteria.mostrarOrdenesDelDia();
                        break;
                    case 9:
                        ejecutando = false;
                        break;
                    default:
                        System.out.println("ERROR: Opción no válida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("ERROR: Por favor, ingrese un número.");
                scanner.nextLine();
            }
        }
    }


    private static void gestionarCambioEstrategia() {
        System.out.println("--- Cambiar Estrategia de Selección de Menú ---");
        System.out.println("1. Estrategia de Verano (Default)");
        System.out.println("2. Estrategia de Invierno");
        System.out.print("Seleccione la nueva estrategia: ");

        int optEstrategia = scanner.nextInt();
        scanner.nextLine();

        if (optEstrategia == 1) {
            cafeteria.setEstrategiaMenu(new EstrategiaEstacionVerano());
        } else if (optEstrategia == 2) {
            cafeteria.setEstrategiaMenu(new EstrategiaEstacionInvierno());
        } else {
            System.out.println("Opción no válida.");
            return;
        }

        System.out.println("¡Estrategia actualizada! El próximo menú mostrado será diferente.");
        cafeteria.mostrarMenuActual();
    }


    private static void gestionarIniciarPedido() {
        System.out.println("--- Iniciar Nuevo Pedido ---");
        System.out.print("Ingrese ID del cliente (ej. 1): ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Ingrese Nombre del cliente (ej. Ana): ");
        String nombre = scanner.nextLine();
        cafeteria.iniciarPedido(id, nombre);
    }

    private static void gestionarAgregarItem() {
        System.out.println("--- Agregar Item al Pedido ---");
        System.out.println("Seleccione producto base:");
        System.out.println("1. Café ($1.50)");
        System.out.println("2. Agua ($1.00)");
        int optBase = scanner.nextInt();
        scanner.nextLine();

        Vendible vendible;

        if (optBase == 1) {
            vendible = new Producto("Café", 1.50);
        } else {
            vendible = new Producto("Agua", 1.00);
        }

        while (true) {
            System.out.println("Producto actual: " + vendible.getDescripcion());
            System.out.println("Agregar Topping ");
            System.out.println("1. Extra Leche (+$0.50)");
            System.out.println("2. Sin Azúcar (+$0.00)");
            System.out.println("0. Terminar personalización");
            int optTopping = scanner.nextInt();
            scanner.nextLine();

            if (optTopping == 1) {
                vendible = new ExtraLecheDecorator(vendible);
            } else if (optTopping == 2) {
                vendible = new SinAzucarDecorator(vendible);
            } else {
                break;
            }
        }

        System.out.print("Ingrese la cantidad: ");
        int cantidad = scanner.nextInt();
        scanner.nextLine();

        cafeteria.agregarItemAPedido(vendible, cantidad);
        System.out.println("Item agregado: " + cantidad + "x " + vendible.getDescripcion());
    }
}
