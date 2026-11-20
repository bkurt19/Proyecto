/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectocarfactory;

public class PedidoConstruccion {
    // Códigos de los 4 autos
    public static final int SEDAN = 1;
    public static final int PICKUP = 2;
    public static final int MAQUINARIA = 3;
    public static final int SUPERAUTO = 4;

    private int tipo;

    public PedidoConstruccion(int tipo) {
        this.tipo = tipo;
    }

    public static PedidoConstruccion generarAleatorio() {
        int numero = (int) (Math.random() * 4) + 1;
        return new PedidoConstruccion(numero);
    }

    public int getTipo() {
        return tipo;
    }

    public String getNombre() {
        if (tipo == SEDAN) return "Sedan de lujo";
        if (tipo == PICKUP) return "Pick-up de alta gama";
        if (tipo == MAQUINARIA) return "Maquinaria de alta gama";
        return "Superauto deportivo";
    }

    public int getGanancia() {
        if (tipo == SEDAN) return 5000;
        if (tipo == PICKUP) return 12000;
        if (tipo == MAQUINARIA) return 17500;
        return 20000;
    }

    public int getCantidadMateriales() {
        if (tipo == SEDAN || tipo == PICKUP) {
            return 2;
        }
        return 3;
    }

    public boolean necesita(int tipoMaterial) {
        if (tipo == SEDAN || tipo == PICKUP) {
            return tipoMaterial == Material.MOTOR_LUJO || tipoMaterial == Material.CARROCERIA;
        }
        if (tipo == MAQUINARIA) {
            return tipoMaterial == Material.MOTOR_DEPORTIVO
                || tipoMaterial == Material.CARROCERIA_ESPECIAL
                || tipoMaterial == Material.LLANTAS_TRABAJO;
        }
        return tipoMaterial == Material.MOTOR_DEPORTIVO
            || tipoMaterial == Material.CARROCERIA
            || tipoMaterial == Material.LLANTAS_DEPORTIVAS;
    }

    public String toString() {
        return getNombre() + " ($" + getGanancia() + ")";
    }
}
