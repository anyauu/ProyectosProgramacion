import java.util.ArrayList;
import java.util.Scanner;

public class AppInventario {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        ArrayList<Producto> inventario = new ArrayList<>();

        inventario.add(new Producto("P001", "Teclado", 19.99, 12));
        inventario.add(new Producto("P002", "Ratón", 12.50, 20));
        inventario.add(new Producto("P003", "Monitor", 149.99, 6));

        int opcion = 0;
        do {
            System.out.println("=====Inventario Tienda====");
            System.out.println("1. Listar productos\r\n" + //
                    "2. Añadir producto\r\n" + //
                    "3. Vender unidades\r\n" + //
                    "4. Reponer stock\r\n" + //
                    "5. Aplicar descuento\r\n" + //
                    "6. Valor total del inventario\r\n" + //
                    "0. Salir");

            opcion = entrada.nextInt();
            entrada.nextLine();

            if (opcion > 6 || opcion < 0) {
                System.out.println("Opcion no valida");
                System.out.println("");
            }

            switch (opcion) {
                case 1:
                    System.out.println("\n--- Lista de productos ---");
                    for (Producto p : inventario) {
                        System.out.println(p);
                    }

                    break;
                case 2:
                    System.out.println("\n--- Añadir producto ---");
                    System.out.println("Introduce el codigo: ");
                    String codigo = entrada.nextLine();

                    System.out.println("Introduce el nombre: ");
                    String nombre = entrada.nextLine();

                    System.out.println("Introduce el precio: ");
                    double precio = entrada.nextDouble();

                    System.out.println("Introduce la cantidad: ");
                    int stock = entrada.nextInt();
                    entrada.nextLine();

                    inventario.add(new Producto(codigo, nombre, precio, stock));
                    System.out.println("Producto añadido correctamente");
                    break;

                case 3:
                    System.out.print("Introduce el código del producto: ");
                    String codigoVenta = entrada.nextLine();

                    boolean encontrado = false;

                    for (Producto p : inventario) {
                        if (p.getCodigo().equalsIgnoreCase(codigoVenta)) {
                            encontrado = true;

                            System.out.print("Introduce la cantidad a vender: ");
                            int cantidad = entrada.nextInt();
                            entrada.nextLine();

                            if (p.vender(cantidad)) {
                                System.out.println("Operación realizada.");
                            } else {
                                System.out.println("Error: cantidad invalida o stock insuficiente");
                            }
                            break;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Producto no encontrado.");
                    }
                    break;
                case 4:
                    System.out.print("Introduce el código del producto: ");
                    String codigoReponer = entrada.nextLine();

                    boolean encontradoReponer = false;

                    for (Producto p : inventario) {
                        if (p.getCodigo().equalsIgnoreCase(codigoReponer)) {
                            encontradoReponer = true;

                            System.out.print("Introduce la cantidad a reponer: ");
                            int cantidad = entrada.nextInt();
                            entrada.nextLine();

                            if (p.reponer(cantidad)) {
                                System.out.println("Operación realizada.");
                            } else {
                                System.out.println("Error: la cantidad debe ser mayor que 0");
                            }
                            break;
                        }
                    }

                    if (!encontradoReponer) {
                        System.out.println("Producto no encontrado.");
                    }
                    break;

                case 5:
                    System.out.print("Introduce el código del producto: ");
                    String codigoDescuento = entrada.nextLine();

                    boolean encontradoDescuento = false;

                    for (Producto p : inventario) {
                        if (p.getCodigo().equalsIgnoreCase(codigoDescuento)) {
                            encontradoDescuento = true;

                            System.out.print("Introduce el porcentaje de descuento (0-100): ");
                            double porcentaje = entrada.nextDouble();
                            entrada.nextLine();

                            if (p.aplicarDescuento(porcentaje)) {
                                System.out.println("Operación realizada.");
                            } else {
                                System.out.println("Error: el descuento debe estar entre 0 y 100");
                            }
                            break;
                        }
                    }

                    if (!encontradoDescuento) {
                        System.out.println("Producto no encontrado.");
                    }
                    break;
                case 6:
                    double total = 0;
                    for (Producto p : inventario) {
                        total += p.calcularValorStock();
                    }
                    System.out.println("Valor total del inventario: " + total + "$");
                    break;
                case 0:

                    break;
                default:
                    break;
            }

        } while (opcion != 0);
        entrada.close();
    }
}
