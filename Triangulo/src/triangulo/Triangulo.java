/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package triangulo;
/**
 *
 * @author USUARIO
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Triangulo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<AreaTriangulo> triangulos = new ArrayList<>();

        // Triángulo por base y altura
        try {
            System.out.print("Ingrese base del triángulo: ");
            double base = sc.nextDouble();
            System.out.print("Ingrese altura del triángulo: ");
            double altura = sc.nextDouble();

            AreaTriangulo t1 = new AreaTriangulo(base, altura);
            System.out.println("Área (base/altura): " + t1.calcularArea());
            triangulos.add(t1); // guardar en colección
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }

        // Triángulo por 3 lados
        try {
            System.out.print("Ingrese lado a: ");
            double a = sc.nextDouble();
            System.out.print("Ingrese lado b: ");
            double b = sc.nextDouble();
            System.out.print("Ingrese lado c: ");
            double c = sc.nextDouble();

            AreaTriangulo t2 = new AreaTriangulo(1, 1); // constructor dummy
            System.out.println("Área (3 lados): " + t2.calcularArea(a, b, c));
            triangulos.add(t2); // guardar en colección
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }

        // Mostrar todas las áreas almacenadas en la colección
        System.out.println("\n=== Áreas de todos los triángulos guardados ===");
        for (AreaTriangulo t : triangulos) {
            try {
                System.out.println("Área: " + t.calcularArea());
            } catch (IllegalArgumentException e) {
                System.out.println("Error al calcular área: " + e.getMessage());
            }
        }

        sc.close();
    }
        
}
        
        // Pedimos datos al usuario
    /*try (Scanner sc = new Scanner(System.in)) // para leer desde consola
       {
            // Pedimos datos al usuario
            System.out.print("Ingrese la base del triangulo: ");
            double base = sc.nextDouble();
            System.out.print("Ingrese la altura del triangulo: ");
            double altura = sc.nextDouble();
            //objeto o instanciación de la clase.
            AreaTriangulo a1 = new AreaTriangulo(base, altura);
            // llamar método
            //double area = a1.calcularArea();
            // Mostrar resultado
            System.out.println("El area del triangulo es: " + a1.calcularArea());
            // cerramos el scanner (buena práctica)
        }
    }
    */