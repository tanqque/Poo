/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.figurasgeometricas.figuras;

/**
 *
 * @author dhincapier
 */
public class Punto3D {

    private final int x;
    private final int y;
    private final int z;

    public Punto3D(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public void imprimir() {
        System.out.println("x=" + x + "; y=" + y + "; z=" + z);
    }  
}
