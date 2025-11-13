package tarea2;

public class Pedido {
    private String nombre;
    private String fecha;
    private String cantidad;
    private String precio;
    public static int contarcatidad = 0;

    public Pedido(String nombre, String fecha, String cantidad, String precio) {
        this.nombre = nombre;
        this.fecha = fecha;
        this.cantidad = cantidad;
        this.precio = precio;
    }
    public static int contarcatidadpedidos() {
        return contarcatidadpedidos();
    }
    public void mosstrarinfo() {
        System.out.println(" nombre del pedido = " + nombre);
        System.out.println("fecha entrega = " + fecha);
        System.out.println("que cantidad es = " + cantidad);
        System.out.println("el precio es de precio = " + precio);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getCantidad() {
        return cantidad;
    }

    public void setCantidad(String cantidad) {
        this.cantidad = cantidad;
    }

    public String getPrecio() {
        return precio;
    }

    public void setPrecio(String precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "nombre='" + nombre + '\'' +
                ", fecha='" + fecha + '\'' +
                ", cantidad='" + cantidad + '\'' +
                ", precio='" + precio + '\'' +
                '}';
    }
}

