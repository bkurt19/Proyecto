/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectocarfactory;

public class Juego {
    private int fabricaActual;
    private Fabrica fabrica;
    private ArbolAscensos arbol;
    private String nombreJugador;
    private boolean avanceCompletado;

    public void iniciarJuego(String nombreJugador) {
        this.nombreJugador = nombreJugador;
        this.fabricaActual = 1;
        this.fabrica = new Fabrica(1);
        this.arbol = new ArbolAscensos(nombreJugador);
        this.avanceCompletado = false;
    }

    public void ganarFabrica() {
        if (fabricaActual == 1) {
            arbol.avanzarPrimeraRonda(true);
            fabricaActual = 2;
            avanceCompletado = true;
        }
    }

    public void perderFabrica() {
        arbol.avanzarPrimeraRonda(false);
        avanceCompletado = true;
    }

    public Fabrica getFabrica() {
        return fabrica;
    }

    public ArbolAscensos getArbol() {
        return arbol;
    }

    public String getNombreJugador() {
        return nombreJugador;
    }

    public int getFabricaActual() {
        return fabricaActual;
    }

    public boolean isAvanceCompletado() {
        return avanceCompletado;
    }
}