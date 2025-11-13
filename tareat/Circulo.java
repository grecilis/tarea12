package tareat;

public class Circulo {
    private String tamaño;
    private String color;
    private int cantidad;
    public static int contarcirculos = 0;

    public Circulo(String tamaño, String color, int cantidad) {
        this.tamaño = tamaño;
        this.color = color;
        this.cantidad = cantidad;
    }public static int contartotalcirculos(){
        return contartotalcirculos();
    }
    public void mostrarinfo() {
        System.out.println("su tamaño es = " + tamaño);
        System.out.println(" su color es = " + color);
        System.out.println("es la cantidad de = " + cantidad);
    }

    public String getTamaño() {
        return tamaño;
    }

    public void setTamaño(String tamaño) {
        this.tamaño = tamaño;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "Circulo{" +
                "tamaño='" + tamaño + '\'' +
                ", color='" + color + '\'' +
                ", cantidad=" + cantidad +
                '}';
    }
}

