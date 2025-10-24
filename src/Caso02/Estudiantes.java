package Caso02;
import java.util.Scanner;

class Estudiantes {
    private String nombre;
    private int edad;
    private String carrera;
    private double promedio;

    public Estudiantes(String nombre, int edad, String carrera, double promedio) {
        this.nombre = nombre;
        this.edad = edad;
        this.carrera = carrera;
        this.promedio = promedio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    public void mostrarDatos() {
        long promedioRedondeado = Math.round(promedio);
        System.out.println("\n--- Datos del Estudiante ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Carrera: " + carrera);
        System.out.println("Promedio: " + promedioRedondeado);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese la edad del estudiante: ");
        int edad = sc.nextInt();
        sc.nextLine();

        System.out.print("Ingrese la carrera del estudiante: ");
        String carrera = sc.nextLine();

        System.out.print("Ingrese el promedio del estudiante: ");
        double promedio = sc.nextDouble();

        Estudiantes est = new Estudiantes(nombre, edad, carrera, promedio);
        est.mostrarDatos();

        sc.close();
    }
}
