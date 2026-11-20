/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectocarfactory;

// Lista dinámica utilizada para la cinta transportadora, el HUB y las líneas de construcción
public class ListaEnlazada {
    private Nodo cabeza;
    private int tamano;

    public ListaEnlazada() {
        this.cabeza = null;
        this.tamano = 0;
    }

    public int getTamano() {
        return tamano;
    }

    public boolean estaVacia() {
        return tamano == 0;
    }

    public void insertarFinal(Object dato) {
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevo);
        }
        tamano++;
    }

    public Object obtener(int posicion) {
        validarPosicion(posicion);
        Nodo actual = cabeza;
        for (int i = 0; i < posicion; i++) {
            actual = actual.getSiguiente();
        }
        return actual.getDato();
    }

    public Object eliminar(int posicion) {
        validarPosicion(posicion);
        Object eliminado;
        if (posicion == 0) {
            eliminado = cabeza.getDato();
            cabeza = cabeza.getSiguiente();
        } else {
            Nodo anterior = cabeza;
            for (int i = 0; i < posicion - 1; i++) {
                anterior = anterior.getSiguiente();
            }
            Nodo objetivo = anterior.getSiguiente();
            eliminado = objetivo.getDato();
            anterior.setSiguiente(objetivo.getSiguiente());
        }
        tamano--;
        return eliminado;
    }

    private void validarPosicion(int posicion) {
        if (posicion < 0 || posicion >= tamano) {
            throw new IllegalArgumentException("Posición inválida: " + posicion);
        }
    }
}