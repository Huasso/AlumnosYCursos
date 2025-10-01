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

    public void setRut(String rut) {
        this.rut = rut;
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
}
