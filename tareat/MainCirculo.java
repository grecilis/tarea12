package tareat;

public class MainCirculo {
    public static void main(String[] args) {
        Circulo circulo1 = new Circulo("1.2","rojo",5);
        circulo1.mostrarinfo();
        Cuadrado cuadrado1 = new Cuadrado("2.2","negro",5,"2.5","rosa");
        cuadrado1.mostrarinfo();
        Triangulo triangulo1 = new Triangulo("1,5","marron",5,"5,2","5.6");
        triangulo1.mostrarinfo();
        System.out.println("cuantos hay = " + Circulo.contartotalcirculos());
    }

}
