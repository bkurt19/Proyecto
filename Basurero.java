/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectocarfactory;

public class Basurero {
    private final Pila descartados;
    private double perdidaTotal;

    public Basurero() {
        this.descartados = new Pila();
        this.perdidaTotal = 0;
    }

    public void descartar(Material material) {
        descartados.apilar(material);
        perdidaTotal += material.calcularPerdida();
    }

    public double getPerdidaTotal() {
        return perdidaTotal;
    }

    public int getCantidadDescartados() {
        return descartados.getTamano();
    }

    public Material getUltimoDescartado() {
        if (descartados.estaVacia()) {
            return null;
        }
        return (Material) descartados.verCima();
    }
}