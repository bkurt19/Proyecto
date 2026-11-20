/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectocarfactory;

public class LineaConstruccion {
    private PedidoConstruccion pedido;
    private ListaEnlazada colocados;

    public LineaConstruccion() {
        this.pedido = null;
        this.colocados = new ListaEnlazada();
    }

    public boolean estaLibre() {
        return pedido == null;
    }

    public PedidoConstruccion getPedido() {
        return pedido;
    }

    public int getCantidadMateriales() {
        return colocados.getTamano();
    }

    public Material getMaterial(int posicion) {
        return (Material) colocados.obtener(posicion);
    }

    public void asignarPedido(PedidoConstruccion pedido) {
        this.pedido = pedido;
    }

    public boolean puedeRecibir(Material material) {
        if (pedido == null) {
            return false;
        }
        return pedido.necesita(material.getTipo()) && !yaTiene(material.getTipo());
    }

    public void agregarMaterial(Material material) {
        colocados.insertarFinal(material);
    }

    public int faltantes() {
        return pedido.getCantidadMateriales() - colocados.getTamano();
    }

    public boolean estaCompleta() {
        return pedido != null && faltantes() == 0;
    }

    public int completar() {
        int ganancia = pedido.getGanancia();
        pedido = null;
        colocados = new ListaEnlazada();
        return ganancia;
    }

    private boolean yaTiene(int tipoMaterial) {
        for (int i = 0; i < colocados.getTamano(); i++) {
            Material m = (Material) colocados.obtener(i);
            if (m.getTipo() == tipoMaterial) {
                return true;
            }
        }
        return false;
    }
}