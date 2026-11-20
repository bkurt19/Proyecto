/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectocarfactory;

public class NodoLlave {
    private Empleado empleado;
    private final String cargo;
    private final int ronda;
    private final NodoLlave izquierdo;
    private final NodoLlave derecho;

    public NodoLlave(Empleado empleado) {
        this.empleado = empleado;
        this.cargo = "Empleado";
        this.ronda = 0;
        this.izquierdo = null;
        this.derecho = null;
    }

    public NodoLlave(String cargo, int ronda, NodoLlave izquierdo, NodoLlave derecho) {
        this.empleado = null;
        this.cargo = cargo;
        this.ronda = ronda;
        this.izquierdo = izquierdo;
        this.derecho = derecho;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public String getCargo() {
        return cargo;
    }

    public int getRonda() {
        return ronda;
    }

    public NodoLlave getIzquierdo() {
        return izquierdo;
    }

    public NodoLlave getDerecho() {
        return derecho;
    }

    public boolean esHoja() {
        return ronda == 0;
    }
}