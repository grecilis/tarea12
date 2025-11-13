package tarea2;

public class Pedidorestaurante extends  Pedido{
    private String comida;
    private String cliente;
    private String moso;

    public Pedidorestaurante(String nombre, String fecha, String cantidad, String precio, String comida, String cliente, String moso) {
        super(nombre, fecha, cantidad, precio);
        this.comida = comida;
        this.cliente = cliente;
        this.moso = moso;
    }
    public  void  mostrarinfo(){
        System.out.println("que comida se servira = " + comida);
        System.out.println(" nombre del cliente = " + cliente);
        System.out.println(" nombre del moso = " + moso);
    }
}
