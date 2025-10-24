package Caso01;

import java.util.Scanner;

public class LecturaDatosSimples {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(
System.in
);

        System.out.print("Ingrese su nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Ingrese su edad: ");
        int edad = scanner.nextInt();
        
        System.out.print("Ingrese su altura en metros (por ejemplo, 1.75): "); //Ingresar altura con (.) o (,)
        double altura = scanner.nextDouble();

        System.out.print("¿Es estudiante? (si/no): ");
        boolean esEstudiante = scanner.nextBoolean();

        System.out.println("\n--- DATOS INGRESADOS ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Altura: " + altura + " m");
        System.out.println("¿Es estudiante?: " + esEstudiante);

        scanner.close();
    }
} 