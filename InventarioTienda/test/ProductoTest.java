import org.junit.jupiter.api.Test;
import static org.junit.Assert.assertArrayEquals;

public class ProductoTest {

    @Test
    void constuctorDatosCorrectos() {
        Producto producto123 = new Producto("P123", "Camisa", 20, 100);
        assertEquals("P123", Producto.getCodigo());
        assertEquals("Camisa", Producto.getNombre());
        assertEquals(20, Producto.getPrecio());
        assertEquals(100, Producto.getStock());
    }

    @Test
    void constructorPrecioNegativo() {
        Producto producto123 = new Producto("P123", "Camisa", -20, 100);
        assertEquals("P123", Producto.getCodigo());
        assertEquals("Camisa", Producto.getNombre());
        assertEquals(-20, Producto.getPrecio());
        assertEquals(100, Producto.getStock());
    }

    @Test
    void constuctorStockNegativo() {
        Producto producto123 = new Producto("P123", "Camisa", 20, -100);
        assertEquals("P123", Producto.getCodigo());
        assertEquals("Camisa", Producto.getNombre());
        assertEquals(20, Producto.getPrecio());
        assertEquals(-100, Producto.getStock());
    }

    @Test
    void constuctorNombreVacio() {
        Producto producto123 = new Producto("P001", "", 20, 100);
        assertEquals("P123", Producto.getCodigo());
        assertEquals("", Producto.getNombre());
        assertEquals(20, Producto.getPrecio());
        assertEquals(100, Producto.getStock());
    }

    @Test
    void VentaNormal() {

    }

    @Test
    void ventaTotalStock() {

    }

    @Test
    void venderMas() {

    }

    @Test
    void venderCantidad0() {

    }

    @Test
    void venderNegativa() {

    }

    @Test
    void reponerNormal() {

    }

    @Test
    void reponerCantidad0() {

    }

    @Test
    void reponerNegativo() {

    }

    @Test
    void precioValido() {

    }

    @Test
    void precio0() {

    }

    @Test
    void descuento25De20() {

    }

    @Test
    void descuento0() {

    }

    @Test
    void descuento100() {

    }

    @Test
    void porcentajeFueraRango() {

    }

    @Test
    void hayStock0() {

    }

    @Test
    void hayStock1() {

    }

    @Test
    void calcularValorStock() {

    }

}

public class Producto {

    private String codigo;
    private String nombre;
    private double precio;
    private int stock;

    public Producto(String codigo, String nombre, double precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

}
