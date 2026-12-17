import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import static org.junit.Assert.assertArrayEquals;

public class ProductoTest {

    @Test
    void constuctorDatosCorrectos() {
        Producto producto123 = new Producto("P123", "Camisa", 20, 100);
        assertEquals("P123", producto123.getCodigo());
        assertEquals("Camisa", producto123.getNombre());
        assertEquals(20, producto123.getPrecio());
        assertEquals(100, producto123.getStock());
    }

    @Test
    void constructorPrecioNegativo() {
        Producto producto123 = new Producto("P123", "Camisa", -20, 100);
        assertEquals("P123", producto123.getCodigo());
        assertEquals("Camisa", producto123.getNombre());
        assertEquals(-20, producto123.getPrecio());
        assertEquals(100, producto123.getStock());
    }

    @Test
    void constuctorStockNegativo() {
        Producto producto123 = new Producto("P123", "Camisa", 20, -100);
        assertEquals("P123", producto123.getCodigo());
        assertEquals("Camisa", producto123.getNombre());
        assertEquals(20, producto123.getPrecio());
        assertEquals(-100, producto123.getStock());
    }

    @Test
    void constuctorNombreVacio() {
        Producto producto123 = new Producto("P001", "", 20, 100);
        assertEquals("P123", producto123.getCodigo());
        assertEquals("", producto123.getNombre());
        assertEquals(20, producto123.getPrecio());
        assertEquals(100, producto123.getStock());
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
