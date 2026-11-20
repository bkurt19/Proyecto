/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectocarfactory;

public class Fabrica {
    public static final int CANTIDAD_PEDIDOS = 20;
    public static final int MAXIMO_HUB = 5;

    private int numero;
    private int objetivo;
    private double dineroObtenido;
    private CintaTransportadora cinta;
    private Basurero basurero;
    private LineaConstruccion linea1;
    private LineaConstruccion linea2;
    private LineaConstruccion linea3;
    private ListaEnlazada pedidosHub;
    private Cola pedidosPendientes;

    public Fabrica(int numero) {
        this.numero = numero;
        this.objetivo = 90000;
        this.dineroObtenido = 0;
        this.cinta = new CintaTransportadora(2 + numero);
        this.basurero = new Basurero();
        this.linea1 = new LineaConstruccion();
        this.linea2 = new LineaConstruccion();
        this.linea3 = new LineaConstruccion();
        this.pedidosHub = new ListaEnlazada();
        this.pedidosPendientes = new Cola();
        generarPedidos();
        llenarHub();
    }

    // Genera la lista inicial aleatoria de pedidos
    private void generarPedidos() {
        for (int i = 0; i < CANTIDAD_PEDIDOS; i++) {
            pedidosPendientes.encolar(PedidoConstruccion.generarAleatorio());
        }
    }

    private void llenarHub() {
        while (pedidosHub.getTamano() < MAXIMO_HUB && !pedidosPendientes.estaVacia()) {
            pedidosHub.insertarFinal(pedidosPendientes.desencolar());
        }
    }

    public int getNumero() {
        return numero;
    }

    public int getObjetivo() {
        return objetivo;
    }

    public double getDineroObtenido() {
        return dineroObtenido;
    }

    public CintaTransportadora getCinta() {
        return cinta;
    }

    public Basurero getBasurero() {
        return basurero;
    }

    public int getCantidadPedidosHub() {
        return pedidosHub.getTamano();
    }

    public PedidoConstruccion getPedido(int posicion) {
        return (PedidoConstruccion) pedidosHub.obtener(posicion);
    }

    public LineaConstruccion getLinea(int numeroLinea) {
        if (numeroLinea == 1) return linea1;
        if (numeroLinea == 2) return linea2;
        if (numeroLinea == 3) return linea3;
        return null;
    }

    public boolean asignarPedido(int posicionPedido, int numeroLinea) {
        LineaConstruccion linea = getLinea(numeroLinea);
        if (linea == null || !linea.estaLibre()) {
            return false;
        }
        PedidoConstruccion seleccionado = (PedidoConstruccion) pedidosHub.eliminar(posicionPedido);
        linea.asignarPedido(seleccionado);
        llenarHub();
        return true;
    }

    public boolean colocarMaterial(int posicionMaterial, int numeroLinea) {
        LineaConstruccion linea = getLinea(numeroLinea);
        Material material = cinta.getMaterial(posicionMaterial);
        if (linea == null || !linea.puedeRecibir(material)) {
            return false;
        }
        cinta.retirarMaterial(posicionMaterial);
        linea.agregarMaterial(material);
        if (linea.estaCompleta()) {
            dineroObtenido += linea.completar();
        }
        return true;
    }

    public void descartarMaterial(int posicionMaterial) {
        Material material = cinta.getMaterial(posicionMaterial);
        cinta.descartarMaterial(posicionMaterial);
        basurero.descartar(material);
        dineroObtenido -= material.calcularPerdida();
    }

    public boolean objetivoCumplido() {
        return dineroObtenido >= objetivo;
    }

    public boolean sinPedidos() {
        return pedidosHub.estaVacia() && pedidosPendientes.estaVacia()
            && linea1.estaLibre() && linea2.estaLibre() && linea3.estaLibre();
    }
}