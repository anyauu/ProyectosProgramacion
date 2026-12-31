import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class ProductoTest {

    @Test
    void constructorDatosCorrectos() {
        Producto producto = new Producto("P123", "Camisa", 20, 100);

        assertEquals("P123", producto.getCodigo());
        assertEquals("Camisa", producto.getNombre());
        assertEquals(20, producto.getPrecio());
        assertEquals(100, producto.getStock());
    }

    @Test
    void constructorPrecioNegativo() {
        Producto producto = new Producto("P123", "Camisa", -20, 100);

        assertEquals("P123", producto.getCodigo());
        assertEquals("Camisa", producto.getNombre());
        assertEquals(-20, producto.getPrecio());
        assertEquals(100, producto.getStock());
    }

    @Test
    void constructorStockNegativo() {
        Producto producto = new Producto("P123", "Camisa", 20, -100);

        assertEquals("P123", producto.getCodigo());
        assertEquals("Camisa", producto.getNombre());
        assertEquals(20, producto.getPrecio());
        assertEquals(-100, producto.getStock());
    }

    @Test
    void constructorNombreVacio() {
        Producto producto = new Producto("P001", "", 20, 100);

        assertEquals("P001", producto.getCodigo());
        assertEquals("", producto.getNombre());
        assertEquals(20, producto.getPrecio());
        assertEquals(100, producto.getStock());
    }

    @Test
    void ventaNormal() {
        Producto producto = new Producto("P123", "Camisa", 20, 100);

        producto.vender(5);

        assertEquals(95, producto.getStock());
    }

    @Test
    void ventaTotalStock() {
        Producto producto = new Producto("P123", "Camisa", 20, 100);

        producto.vender(100);

        assertEquals(0, producto.getStock());
    }

    @Test
    void venderMasQueElStockNoCambiaElStock() {
        Producto producto = new Producto("P123", "Camisa", 20, 10);

        producto.vender(11);

        assertEquals(10, producto.getStock());
    }

    @Test
    void venderCantidadCeroNoCambiaElStock() {
        Producto producto = new Producto("P123", "Camisa", 20, 10);

        producto.vender(0);

        assertEquals(10, producto.getStock());
    }

    @Test
    void venderCantidadNegativaNoCambiaElStock() {
        Producto producto = new Producto("P123", "Camisa", 20, 10);

        producto.vender(-3);

        assertEquals(10, producto.getStock());
    }

    @Test
    void reponerNormal() {
        Producto producto = new Producto("P123", "Camisa", 20, 10);

        producto.reponer(5);

        assertEquals(15, producto.getStock());
    }

    @Test
    void reponerCantidadCeroNoCambiaElStock() {
        Producto producto = new Producto("P123", "Camisa", 20, 10);

        producto.reponer(0);

        assertEquals(10, producto.getStock());
    }

    @Test
    void reponerCantidadNegativaNoCambiaElStock() {
        Producto producto = new Producto("P123", "Camisa", 20, 10);

        producto.reponer(-5);

        assertEquals(10, producto.getStock());
    }

    @Test
    void precioValido() {
        Producto producto = new Producto("P123", "Camisa", 20, 10);

        producto.setPrecio(35);

        assertEquals(35, producto.getPrecio());
    }

    @Test
    void precioCero() {
        Producto producto = new Producto("P123", "Camisa", 20, 10);

        producto.setPrecio(0);

        assertEquals(0, producto.getPrecio());
    }

    @Test
    void descuentoDelVeinticincoPorCiento() {
        Producto producto = new Producto("P123", "Camisa", 20, 10);

        producto.aplicarDescuento(25);

        assertEquals(15, producto.getPrecio());
    }

    @Test
    void descuentoCeroNoCambiaElPrecio() {
        Producto producto = new Producto("P123", "Camisa", 20, 10);

        producto.aplicarDescuento(0);

        assertEquals(20, producto.getPrecio());
    }

    @Test
    void descuentoCienPorCiento() {
        Producto producto = new Producto("P123", "Camisa", 20, 10);

        producto.aplicarDescuento(100);

        assertEquals(0, producto.getPrecio());
    }

    @Test
    void porcentajeFueraDeRangoNoCambiaElPrecio() {
        Producto producto = new Producto("P123", "Camisa", 20, 10);

        producto.aplicarDescuento(120);

        assertEquals(20, producto.getPrecio());
    }

    @Test
    void hayStockConStockCero() {
        Producto producto = new Producto("P123", "Camisa", 20, 0);

        assertFalse(producto.hayStock());
    }

    @Test
    void hayStockConStockPositivo() {
        Producto producto = new Producto("P123", "Camisa", 20, 1);

        assertTrue(producto.hayStock());
    }

    @Test
    void calcularValorStock() {
        Producto producto = new Producto("P123", "Camisa", 20, 10);

        assertEquals(200, producto.calcularValorStock());
    }
}
