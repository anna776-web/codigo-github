/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package triangulo;
/**
 *
 * @author USUARIO
 */
public class AreaTriangulo {
    //Atributos
    private double base;
    private double altura;
   
    //constructor
    public AreaTriangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;                              
    }    

     // Sobrecarga: calcular área con base y altura
    public double calcularArea() {
        if(base <= 0 || altura <= 0){
            throw new IllegalArgumentException("Base y altura deben ser mayores a 0");
        }
        return (base * altura) / 2;
    }

    // Sobrecarga: calcular área con 3 lados (Herón)
    public double calcularArea(double a, double b, double c) {
        if(a <= 0 || b <= 0 || c <= 0){
            throw new IllegalArgumentException("Los lados deben ser mayores a 0");
        }
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
    
}
