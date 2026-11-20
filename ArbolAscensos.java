/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectocarfactory;

public class ArbolAscensos {
    private NodoLlave raiz;
    private int rondaActual;

    public ArbolAscensos(String nombreJugador) {
        NodoLlave regional1 = new NodoLlave("Gerente Regional", 1, hoja("Valeria", false), hoja("Christopher", false));
        NodoLlave regional2 = new NodoLlave("Gerente Regional", 1, hoja("Martina", false), hoja(nombreJugador, true));
        NodoLlave regional3 = new NodoLlave("Gerente Regional", 1, hoja("Valeria", false), hoja("Isabel", false));
        NodoLlave regional4 = new NodoLlave("Gerente Regional", 1, hoja("Andrew", false), hoja("Daniel", false));
        NodoLlave produccion1 = new NodoLlave("Gerente de Producción", 2, regional1, regional2);
        NodoLlave produccion2 = new NodoLlave("Gerente de Producción", 2, regional3, regional4);
        this.raiz = new NodoLlave("Gerente General", 3, produccion1, produccion2);
        this.rondaActual = 1;
    }

    private NodoLlave hoja(String nombre, boolean jugador) {
        return new NodoLlave(new Empleado(nombre, jugador));
    }

    // Registra el ascenso de la primera ronda; las siguientes rondas quedan para la entrega final
    public void avanzarPrimeraRonda(boolean jugadorGana) {
        if (rondaActual == 1) {
            NodoLlave llaveJugador = raiz.getIzquierdo().getDerecho();
            if (jugadorGana) {
                llaveJugador.setEmpleado(llaveJugador.getDerecho().getEmpleado());
            } else {
                llaveJugador.setEmpleado(llaveJugador.getIzquierdo().getEmpleado());
            }
            rondaActual = 2;
        }
    }

    public String getCargoActual() {
        if (rondaActual == 1) {
            return "Supervisor de Producción";
        }
        return "Gerente Regional (Siguientes ascensos EN DESARROLLO)";
    }

    public String descripcion() {
        return mostrar(raiz, 0);
    }

    private String mostrar(NodoLlave nodo, int nivel) {
        if (nodo == null) {
            return "";
        }
        String sangria = "";
        for (int i = 0; i < nivel; i++) {
            sangria += "    ";
        }
        String texto;
        if (nodo.esHoja()) {
            Empleado emp = nodo.getEmpleado();
            texto = sangria + "- " + emp.getNombre() + (emp.esJugador() ? " [JUGADOR]" : "");
        } else if (nodo.getEmpleado() == null) {
            texto = sangria + "* " + nodo.getCargo();
        } else {
            texto = sangria + "* " + nodo.getCargo() + ": " + nodo.getEmpleado().getNombre();
        }
        return texto + "\n" + mostrar(nodo.getIzquierdo(), nivel + 1) + mostrar(nodo.getDerecho(), nivel + 1);
    }
}