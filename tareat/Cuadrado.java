package tareat;

public class Cuadrado extends Circulo{
    private String area;
    private String color;

    public Cuadrado(String tamaño, String color, int cantidad, String area, String color1) {
        super(tamaño, color, cantidad);
        this.area = area;
        this.color = color1;
    }
    public void mostrarinfo(){
        System.out.println("su area es = " + area);
        System.out.println("su color = " + color);
    }

}
