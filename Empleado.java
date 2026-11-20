/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectocarfactory;

public class Empleado {
    private final String nombre;
    private final boolean jugador;

    public Empleado(String nombre, boolean jugador) {
        this.nombre = nombre;
        this.jugador = jugador;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean esJugador() {
        return jugador;
    }
}