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
                    String codigo = entrada.next();

                    System.out.println("Introduce el nombre: ");
                    String nombre = entrada.next();

                    System.out.println("Introduce el precio: ");
                    int precio = entrada.nextInt();

                    System.out.println("Introduce la cantidad: ");
                    int cantidad = entrada.nextInt();

                    inventario.add(new Producto(codigo, nombre, precio, cantidad));

                    break;
                case 3:

                    break;
                case 4:

                    break;
                case 5:

                    break;
                case 6:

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
