/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectocarfactory;

public class CintaTransportadora {
    public static final int UMBRAL_RELLENADO = 3;
    private ListaEnlazada materiales;
    private int capacidad;

    public CintaTransportadora(int capacidad) {
        this.capacidad = capacidad;
        this.materiales = new ListaEnlazada();
        rellenar();
    }

    public int getCapacidad() {
        return capacidad;
    }

    public int getCantidadMateriales() {
        return materiales.getTamano();
    }

    public Material getMaterial(int posicion) {
        return (Material) materiales.obtener(posicion);
    }

    public boolean necesitaRellenar() {
        return materiales.getTamano() <= UMBRAL_RELLENADO;
    }

    public void rellenar() {
        while (materiales.getTamano() < capacidad) {
            materiales.insertarFinal(Material.generarAleatorio());
        }
    }

    public Material retirarMaterial(int posicion) {
        Material material = (Material) materiales.eliminar(posicion);
        if (necesitaRellenar()) {
            rellenar();
        }
        return material;
    }

    public double descartarMaterial(int posicion) {
        Material material = retirarMaterial(posicion);
        return material.calcularPerdida();
    }
}