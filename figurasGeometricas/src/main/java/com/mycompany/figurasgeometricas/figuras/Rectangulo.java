/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.figurasgeometricas.figuras;

/**
 *
 * @author dhincapier
 */
public class Rectangulo {
    
    
    private final Punto esquinaSuperiorIzq;
    private final int lado1;
    private final int lado2;

    public Rectangulo(Punto esquinaSuperiorIzq, int lado1, int lado2) {
        this.esquinaSuperiorIzq = esquinaSuperiorIzq;
        this.lado1 = lado1;
        this.lado2 = lado2;
    }

    public void imprimir() {
        System.out.print("Esquina: ");
        esquinaSuperiorIzq.imprimir();
        System.out.println("Lado #1: " + lado1 + "; Lado #2: " + lado2);
    }
    
}
