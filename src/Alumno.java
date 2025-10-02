public class Alumno {
    // Atributos
    private String nombre;
    private String carrera;
    private String rut;

    public Alumno(){
    }

    public Alumno(String nombre, String carrera, String rut) {
        this.nombre = nombre;
        this.carrera = carrera;
        this.rut = rut;
    }

    // Métodos getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public String getRut() {
        return rut;
    }

    // Méthodo para mostrar información
    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Carrera: " + carrera);
        System.out.println("RUT: " + rut);
    }
    @Override
    public String toString() {
        return "Alumno{" +
                "nombre='" + nombre + '\'' +
                ", carrera='" + carrera + '\'' +
                ", rut='" + rut + '\'' +
                '}';
    }

    public static Alumno alumno1 = new Alumno("Juan", "Informatica", "12.345.678-9");
    public static Alumno alumno2 = new Alumno("Maria", "Informatica", "98.765.432-1");
    public static Alumno alumno3 = new Alumno("Pedro", "Informatica", "11.111.111-1");
    public static Alumno alumno4 = new Alumno("Damian", "Informatica", "12.324.454-6");
    public static Alumno alumno5 = new Alumno("Alexis", "Electrica", "24.653.975-k");

}
