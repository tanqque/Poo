/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.figurasgeometricas.figuras;

/**
 *
 * @author dhincapier
 */
public class Cuadrado {
    
    
    private final Punto esquinaSuperiorIzq;
    private final int lado;

    public Cuadrado(Punto esquinaSuperiorIzq, int lado) {
        this.esquinaSuperiorIzq = esquinaSuperiorIzq;
        this.lado = lado;
    }

    public void imprimir() {
        System.out.print("Esquina: ");
        esquinaSuperiorIzq.imprimir();
        System.out.println("Lado: " + lado);
        
    }
}
