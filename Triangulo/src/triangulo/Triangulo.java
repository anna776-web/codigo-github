/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package triangulo;
/**
 *
 * @author USUARIO
 */
import java.util.Scanner;

public class Triangulo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // Pedimos datos al usuario
        try (Scanner sc = new Scanner(System.in)) // para leer desde consola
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
    
}
