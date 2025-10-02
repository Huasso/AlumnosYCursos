public class Main {
    public static void main(String[] args) {
        Curso curso1 = new Curso("PROG. ORIENTADA A OBJETOS", "ICC490-1");

        curso1.agregarAlumno(Alumno.alumno1);
        curso1.agregarAlumno(Alumno.alumno2);
        curso1.agregarAlumno(Alumno.alumno3);
        curso1.agregarAlumno(Alumno.alumno4);
        curso1.agregarAlumno(Alumno.alumno5);

        System.out.println(curso1);
    }


}
