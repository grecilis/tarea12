package tarea1;

public class Curspresencial extends Curso {
    private String aula;

    public Curspresencial(String nombre, String duracionHoras, String precio, String aula) {
        super(nombre, duracionHoras, precio);
        this.aula = aula;
    }
    public void mostrarinfo(){
        System.out.println("en el aula  = " + aula);
    }
}


