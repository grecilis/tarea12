package tarea2;

public class MainPedido {
    public static void main(String[] args) {
        Pedido pedido1 = new Pedido("menu","martes"," 5 platos","12");
        pedido1.mosstrarinfo();
        Pedidodelivery pedidodelivery1 = new Pedidodelivery("lomo","lunes","5","50","9875412",5);
        pedidodelivery1.mostrarinfo();
        Pedidorestaurante pedidorestaurante1 = new Pedidorestaurante("caldo","jueves","2","20","caldo","rosa","lucas");
        pedidodelivery1.mostrarinfo();
        System.out.println(" mostrar cantidad  = " + Pedido.contarcatidadpedidos() );
    }

}
