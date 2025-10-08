package com.evidencia.unidad3;

import com.evidencia.unidad3.models.Customer;
import com.evidencia.unidad3.models.Product;
import com.evidencia.unidad3.models.Order;
import com.evidencia.unidad3.factory.ProductFactory;
import com.evidencia.unidad3.singleton.SystemManager;
import com.evidencia.unidad3.exceptions.InvalidDataException;

import java.util.*;
import java.util.stream.Collectors;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SystemManager manager = SystemManager.getInstance();

        // Datos  para no empezar vacío
        manager.addProduct(ProductFactory.createProduct("Book", "El Principito", 25.0));
        manager.addProduct(ProductFactory.createProduct("Book", "Clean Code", 40.0));
        manager.addProduct(ProductFactory.createProduct("Magazine", "Revista Java", 10.0));

        manager.addCustomer(new Customer(1, "Valeria", "valeria@example.com"));
        manager.addCustomer(new Customer(2, "Carlos", "carlos@example.com"));

        boolean running = true;
        while (running) {
            try {
                System.out.println("\n--- MENÚ (como estudiante principiante) ---");
                System.out.println("1. Mostrar productos");
                System.out.println("2. Crear pedido");
                System.out.println("3. Reportes (Streams)");
                System.out.println("4. Salir");
                System.out.print("Opción: ");
                String line = scanner.nextLine();
                int option = Integer.parseInt(line.trim());

                switch (option) {
                    case 1:
                        showProducts(manager);
                        break;
                    case 2:
                        createOrder(scanner, manager);
                        break;
                    case 3:
                        reports(manager);
                        break;
                    case 4:
                        running = false;
                        break;
                    default:
                        System.out.println("Opción inválida, por favor intenta de nuevo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: debes ingresar un número. Ejemplo: 1, 2, 3...");
            } catch (InvalidDataException e) {
                System.out.println("Dato inválido: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Ocurrió un error inesperado: " + e.getMessage());
            } finally {
                // El ciclo continúa, scanner se cierra al final
            }
        }

        scanner.close();
        System.out.println("Programa finalizado. ¡Listo!");
    }

    private static void showProducts(SystemManager manager) {
        System.out.println("\nLista de productos:");
        manager.getProducts().forEach(System.out::println);
    }

    private static void createOrder(Scanner scanner, SystemManager manager) throws InvalidDataException {
        System.out.println("\n--- Crear pedido ---");
        System.out.println("Clientes disponibles:");
        manager.getCustomers().forEach(c -> System.out.println(c.getId() + " - " + c.getName()));
        System.out.print("Ingresa el id del cliente: ");
        String line = scanner.nextLine();
        int cid = Integer.parseInt(line.trim());
        Optional<Customer> cust = manager.getCustomers().stream().filter(c -> c.getId() == cid).findFirst();
        if (!cust.isPresent()) {
            throw new InvalidDataException("Cliente no encontrado para id: " + cid);
        }
        Customer customer = cust.get();
        Order order = new Order(UUID.randomUUID().toString(), customer);

        while (true) {
            System.out.println("\nEscribe el id del producto para agregar (0 para terminar):");
            manager.getProducts().forEach(p -> System.out.println(p.getId() + " - " + p.getName() + " - $" + p.getPrice()));
            String pidLine = scanner.nextLine();
            int pid = Integer.parseInt(pidLine.trim());
            if (pid == 0) break;
            Optional<Product> productOpt = manager.getProducts().stream().filter(p -> p.getId() == pid).findFirst();
            if (!productOpt.isPresent()) {
                System.out.println("Producto no existe, intenta otra vez.");
            } else {
                order.addProduct(productOpt.get());
                System.out.println("Producto agregado: " + productOpt.get().getName());
            }
        }
        manager.addOrder(order);
        System.out.println("Pedido creado. Total: $" + order.getTotal());
    }

    private static void reports(SystemManager manager) {
        System.out.println("\n--- Reportes usando Streams ---");
        // Filtrar productos caros
        List<Product> caros = manager.getProducts().stream()
                .filter(p -> p.getPrice() > 20)
                .collect(Collectors.toList());
        System.out.println("Productos con precio > 20:");
        caros.forEach(System.out::println);

        // Precio promedio de productos
        double promedio = manager.getProducts().stream()
                .mapToDouble(Product::getPrice)
                .average().orElse(0);
        System.out.println("Precio promedio: " + promedio);

        // Clientes que han hecho pedidos (distinct)
        List<String> clientesConPedidos = manager.getOrders().stream()
                .map(o -> o.getCustomer().getName())
                .distinct()
                .collect(Collectors.toList());
        System.out.println("Clientes con pedidos:");
        clientesConPedidos.forEach(System.out::println);
    }
}
