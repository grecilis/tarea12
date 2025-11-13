package tarea1;

public class Cursoonline extends Curso{
    private String plataforma;
    private String laptop;

    public Cursoonline(String nombre, String duracionHoras, String precio, String plataforma, String laptop) {
        super(nombre, duracionHoras, precio);
        this.plataforma = plataforma;
        this.laptop = laptop;
    }
    public void mostrarinfo(){
        System.out.println("las clases son mediante= " + plataforma);
        System.out.println(" es recomendado usar= " + laptop);
    }
}
