public class Producto {

    private String codigo;
    private String nombre;
    private double precio;
    private int stock;

    public Producto(String cod, String nom, double precio, int stock) {
        this.codigo = cod;
        this.nombre = nom;
        this.precio = precio;
        this.stock = stock;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public boolean setPrecio(double nuevoPrecio) {
        if (nuevoPrecio < 0)
            return false;
        precio = nuevoPrecio;
        return true;
    }

    public boolean reponer(int cantidad) {
        if (cantidad <= 0)
            return false;
        stock += cantidad;
        return true;
    }

    public boolean vender(int cantidad) {
        if (cantidad < 0 || cantidad > stock)
            return false;
        stock -= cantidad;
        return true;
    }

    public boolean aplicarDescuento(double porcentaje) {
        if (porcentaje < 0 || porcentaje > 100)
            return false;
        precio -= precio * (porcentaje / 100);

        return true;
    }

    public boolean hayStock() {
        return stock > 0;
    }

    public double calcularValorStock() {
        return precio * stock;
    }

    @Override
    public String toString() {
        System.out.println(cod + " - " + nombre + " - " + precio + " - " + stock + ".");
    }

}
