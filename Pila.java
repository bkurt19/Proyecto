/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectocarfactory;

// Estructura LIFO para apilar los materiales desechados en el basurero
public class Pila {
    private Nodo cima;
    private int tamano;

    public Pila() {
        this.cima = null;
        this.tamano = 0;
    }

    public int getTamano() {
        return tamano;
    }

    public boolean estaVacia() {
        return tamano == 0;
    }

    public void apilar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.setSiguiente(cima);
        cima = nuevo;
        tamano++;
    }

    public Object desapilar() {
        if (estaVacia()) {
            throw new IllegalStateException("La pila está vacía");
        }
        Object dato = cima.getDato();
        cima = cima.getSiguiente();
        tamano--;
        return dato;
    }

    public Object verCima() {
        if (estaVacia()) {
            throw new IllegalStateException("La pila está vacía");
        }
        return cima.getDato();
    }
}