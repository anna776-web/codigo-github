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
    double base;
    double altura;
   
    //constructor
    public AreaTriangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;                              
    }
    //metodo
    public double calcularArea(){
    
        return (base*altura)/2;
    }   
}
