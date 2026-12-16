import java.util.Scanner;

public class AppInventario {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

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
            }
        } while (opcion != 0);

        entrada.close();
    }
}
