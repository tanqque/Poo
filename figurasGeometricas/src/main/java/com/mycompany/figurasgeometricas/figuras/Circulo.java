/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.figurasgeometricas.figuras;

/**
 *
 * @author dhincapier
 */
public class Circulo {
    
    private final Punto esquinaSuperiorIzq;
    private final int radio;

    public Circulo(Punto esquinaSuperiorIzq, int radio) {
        this.esquinaSuperiorIzq = esquinaSuperiorIzq;
        this.radio = radio;
    }

    public void imprimir() {
        System.out.print("Esquina: ");
        esquinaSuperiorIzq.imprimir();
        System.out.println("Radio: " + radio);
    }
}
