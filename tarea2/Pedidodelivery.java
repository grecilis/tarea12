package tarea2;

public class Pedidodelivery  extends Pedido{
    private String telefono;
    private  int cantidad;

    public Pedidodelivery(String nombre, String fecha, String cantidad, String precio, String telefono, int cantidad1) {
        super(nombre, fecha, cantidad, precio);
        this.telefono = telefono;
        this.cantidad = cantidad1;
    }

    public void   mostrarinfo(){
        System.out.println("llamar = " + telefono);
        System.out.println("la cantidad es = " + cantidad);
}
    }

