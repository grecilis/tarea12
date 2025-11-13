package tarea1;

public class Curso {
    private String nombre;
    private String duracionHoras;
    private String precio;

    public static int contarcurso = 0;

    public Curso(String nombre, String duracionHoras, String precio) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
        this.precio = precio;
    }
    public static int obtenertotalCurso(){
        return contarcurso;

    }
    public void mostrarinfo(){
        System.out.println("el curso se llama = " + nombre);
        System.out.println("dura = " + duracionHoras);
        System.out.println("el costo es de  = " + precio);
        System.out.println("contarcurso = " + contarcurso);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(String duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    public String getPrecio() {
        return precio;
    }

    public void setPrecio(String precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Curso{" +
                "nombre='" + nombre + '\'' +
                ", duracionHoras='" + duracionHoras + '\'' +
                ", precio='" + precio + '\'' +
                '}';
    }
}


