package tarea1;

public class MainCurso {
    public static void main(String[] args) {
        Curso curso1 = new Curso("mate","2","220");
        curso1.mostrarinfo();
        Cursoonline cursoonline1 = new Cursoonline("ingles","4","500","google","hp");
        cursoonline1.mostrarinfo();
        Curspresencial curspresencial1 = new Curspresencial("auditoria","4","120","a1");
        curspresencial1.mostrarinfo();
        System.out.println(" en total de cursos es = " + Curso.contarcurso );
    }
}
