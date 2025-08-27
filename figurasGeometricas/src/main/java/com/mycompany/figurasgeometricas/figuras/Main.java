/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.figurasgeometricas.figuras;

/**
 *
 * @author dhincapier
 */
public class Main {
    
    
    public static void main(String[] args) {
        // P.1
        Punto p1 = new Punto(2, 3);
        p1.imprimir();

        // P.2
        Punto p2 = new Punto(5, 7);
        Linea linea = new Linea(p1, p2);
        linea.imprimir();

        // P.3
        Circulo circulo = new Circulo(p1, 10);
        circulo.imprimir();

        // P.4
        Rectangulo rect = new Rectangulo(p1, 4, 6);
        rect.imprimir();

        // P.5
        Cuadrado cuad = new Cuadrado(p1, 5);
        cuad.imprimir();

        // P.6
        Punto3D p3d = new Punto3D(1, 2, 3);
        p3d.imprimir();
    }
    
}
