/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectocarfactory;

public class Material {
    public static final double FACTOR_PERDIDA = 0.6;

    // Códigos de los 6 materiales
    public static final int MOTOR_LUJO = 1;
    public static final int MOTOR_DEPORTIVO = 2;
    public static final int CARROCERIA = 3;
    public static final int CARROCERIA_ESPECIAL = 4;
    public static final int LLANTAS_DEPORTIVAS = 5;
    public static final int LLANTAS_TRABAJO = 6;

    private int tipo;

    public Material(int tipo) {
        this.tipo = tipo;
    }

    public static Material generarAleatorio() {
        int numero = (int) (Math.random() * 6) + 1;
        return new Material(numero);
    }

    public int getTipo() {
        return tipo;
    }

    public String getNombre() {
        if (tipo == MOTOR_LUJO) return "Motor de lujo";
        if (tipo == MOTOR_DEPORTIVO) return "Motor especial deportivo";
        if (tipo == CARROCERIA) return "Carrocería";
        if (tipo == CARROCERIA_ESPECIAL) return "Carrocería especial";
        if (tipo == LLANTAS_DEPORTIVAS) return "Llantas deportivas";
        return "Llantas únicas de trabajo";
    }

    public int getValor() {
        if (tipo == MOTOR_LUJO) return 500;
        if (tipo == MOTOR_DEPORTIVO) return 2000;
        if (tipo == CARROCERIA) return 500;
        if (tipo == CARROCERIA_ESPECIAL) return 800;
        if (tipo == LLANTAS_DEPORTIVAS) return 2000;
        return 800;
    }

    public double calcularPerdida() {
        return getValor() * FACTOR_PERDIDA;
    }

    public String toString() {
        return getNombre() + " ($" + getValor() + ")";
    }
}