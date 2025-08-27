/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.figurasgeometricas.figuras;

/**
 *
 * @author dhincapier
 */
public class Punto {
    
    
    private final int x;
    private final int y;

    public Punto(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void imprimir() {
        System.out.println("x=" + x + "; y=" + y);
    }

    public int getX() { return x; }
    public int getY() { return y; }
    
}
