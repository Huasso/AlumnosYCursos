import java.util.ArrayList;

public class Curso {

    private String nombre;
    private String codigo;
    public ArrayList<Alumno> alumnos;


    public Curso() {this.alumnos = new ArrayList<>();}

    public Curso(String nombre, String codigo) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.alumnos = new ArrayList<>();
    }


    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }


    public boolean agregarAlumno(Alumno alumno) {
        for (Alumno i : alumnos) {
            if (i.getRut().equals(alumno.getRut())) {
                System.out.println("El alumno con RUT " + alumno.getRut() + " ya está en el curso.");
                return false;
            }
        }
        alumnos.add(alumno);
        return true;
    }


    public boolean eliminarAlumno(String rut) {
        for (Alumno i : alumnos) {
            if (i.getRut().equals(rut)) {
                alumnos.remove(i);
                return true;
            }
        }
        System.out.println("No se encontró alumno con RUT " + rut + " en el curso.");
        return false;
    }


    public boolean perteneceAlumno(String rut) {
        for (Alumno i : alumnos) {
            if (i.getRut().equals(rut)) {
                return true;
            }
        }
        return false;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Curso: ").append(nombre)
                .append(" (Codigo: ").append(codigo).append(")\n")
                .append("Alumnos inscritos:\n");

        if (alumnos.isEmpty()) {
            sb.append("   [Sin alumnos inscritos]\n");
        } else {
            for (Alumno a : alumnos) {
                sb.append("   - ").append(a.toString()).append("\n");
            }
        }
        return sb.toString();
    }
}

