package tareat;

public class Triangulo extends Circulo{
    private String base;
    private String altura;

    public Triangulo(String tamaño, String color, int cantidad, String base, String altura) {
        super(tamaño, color, cantidad);
        this.base = base;
        this.altura = altura;
    }
    public void mostrarinfo(){
        System.out.println(" su base es de = " + base);
        System.out.println("altura = " + altura);
    }
}
