package com.mycompany.proyectocarfactory;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class VentanaPrincipal extends JFrame {

    private Juego juego = new Juego();
    private JTextField txtNombre = new JTextField(15);

    private JLabel lblInfoFabrica = new JLabel("", JLabel.CENTER);
    private JPanel panelPedidos = new JPanel(new FlowLayout());
    private JPanel panelLineas = new JPanel(new GridLayout(1, 3, 5, 5));
    private JPanel panelCinta = new JPanel(new FlowLayout());
    private JLabel lblBasurero = new JLabel("", JLabel.CENTER);
    private JLabel lblEstado = new JLabel(" ", JLabel.CENTER);

    private int pedidoSeleccionado = -1;
    private int materialSeleccionado = -1;

    public VentanaPrincipal() {
        setTitle("CarFactory-Fide (Avance 2)");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 550);
        setLocationRelativeTo(null);
        mostrarInicio();
    }

    // Pantalla 1: Inicio
    private void mostrarInicio() {
        JPanel panel = new JPanel(new GridLayout(4, 1, 4, 4));

        JLabel titulo = new JLabel("CarFactory-Fide", JLabel.CENTER);
        JLabel etiqueta = new JLabel("Ingrese su nombre:", JLabel.CENTER);
        JButton btnIniciar = new JButton("Entrar");

        btnIniciar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nombre = txtNombre.getText().trim();
                if (nombre.isEmpty()) {
                    nombre = "Jugador";
                }
                juego.iniciarJuego(nombre);
                mostrarAscensos("Inicio del juego - Propuesta de Ascensos");
            }
        });

        panel.add(titulo);
        panel.add(etiqueta);
        panel.add(txtNombre);
        panel.add(btnIniciar);

        cambiarPantalla(panel);
    }

    // Pantalla 2: Árbol de ascensos
    private void mostrarAscensos(String mensaje) {
        JPanel panel = new JPanel(new BorderLayout(5, 5));

        JLabel lblTitulo = new JLabel(mensaje, JLabel.CENTER);

        JTextArea areaArbol = new JTextArea();
        areaArbol.setEditable(false);
        areaArbol.setText("Cargo actual: " + juego.getArbol().getCargoActual()
                + "\n\nEstructura de Ascensos:\n" + juego.getArbol().descripcion());

        JButton btnContinuar = new JButton();
        if (juego.isAvanceCompletado()) {
            btnContinuar.setText("Fábrica 2: EN DESARROLLO (Volver al inicio)");
        } else {
            btnContinuar.setText("Jugar Fábrica 1");
        }

        btnContinuar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (juego.isAvanceCompletado()) {
                    mostrarInicio();
                } else {
                    mostrarFabrica();
                }
            }
        });

        panel.add(lblTitulo, BorderLayout.NORTH);
        panel.add(new JScrollPane(areaArbol), BorderLayout.CENTER);
        panel.add(btnContinuar, BorderLayout.SOUTH);

        cambiarPantalla(panel);
    }

    // Pantalla 3: Fábrica 1
    private void mostrarFabrica() {
        pedidoSeleccionado = -1;
        materialSeleccionado = -1;
        lblEstado.setText("Seleccione un pedido o un material.");

        JPanel panel = new JPanel(new BorderLayout(5, 5));

        JPanel hub = new JPanel(new GridLayout(3, 1));
        hub.add(new JLabel("--- HUB DE PEDIDOS ---", JLabel.CENTER));
        hub.add(lblInfoFabrica);
        hub.add(panelPedidos);

        JPanel basurero = new JPanel(new GridLayout(3, 1));
        basurero.add(new JLabel("--- BASURERO ---", JLabel.CENTER));
        JButton btnDescartar = new JButton("Descartar");
        btnDescartar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                descartar();
            }
        });
        basurero.add(lblBasurero);
        basurero.add(btnDescartar);

        JPanel sur = new JPanel(new GridLayout(3, 1));
        sur.add(new JLabel("--- CINTA TRANSPORTADORA ---", JLabel.CENTER));
        sur.add(panelCinta);
        sur.add(lblEstado);

        panel.add(hub, BorderLayout.NORTH);
        panel.add(panelLineas, BorderLayout.CENTER);
        panel.add(basurero, BorderLayout.EAST);
        panel.add(sur, BorderLayout.SOUTH);

        actualizarFabrica();
        cambiarPantalla(panel);
    }

    private void cambiarPantalla(JPanel nuevoPanel) {
        setContentPane(nuevoPanel);
        revalidate();
        repaint();
    }

    private void actualizarFabrica() {
        Fabrica f = juego.getFabrica();

        lblInfoFabrica.setText("Fábrica " + f.getNumero()
                + " | Jugador: " + juego.getNombreJugador()
                + " | Dinero: $" + Math.round(f.getDineroObtenido())
                + " / Meta: $" + f.getObjetivo());

        panelPedidos.removeAll();
        for (int i = 0; i < f.getCantidadPedidosHub(); i++) {
            final int pos = i;
            String texto = f.getPedido(i).toString();
            if (i == pedidoSeleccionado) {
                texto = "* " + texto + " *";
            }
            JButton btn = new JButton(texto);
            btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    pedidoSeleccionado = pos;
                    materialSeleccionado = -1;
                    lblEstado.setText("Pedido seleccionado. Elija una línea libre.");
                    actualizarFabrica();
                }
            });
            panelPedidos.add(btn);
        }

        panelLineas.removeAll();
        for (int n = 1; n <= 3; n++) {
            final int numLinea = n;
            JButton btn = new JButton(textoLinea(n, f.getLinea(n)));
            btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    clicLinea(numLinea);
                }
            });
            panelLineas.add(btn);
        }

        panelCinta.removeAll();
        CintaTransportadora cinta = f.getCinta();
        for (int i = 0; i < cinta.getCantidadMateriales(); i++) {
            final int pos = i;
            String texto = cinta.getMaterial(i).toString();
            if (i == materialSeleccionado) {
                texto = "* " + texto + " *";
            }
            JButton btn = new JButton(texto);
            btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    materialSeleccionado = pos;
                    pedidoSeleccionado = -1;
                    lblEstado.setText("Material seleccionado. Elija una línea o Descartar.");
                    actualizarFabrica();
                }
            });
            panelCinta.add(btn);
        }

        Basurero basurero = f.getBasurero();
        lblBasurero.setText("Pérdida: $" + Math.round(basurero.getPerdidaTotal())
                + " | Descartados: " + basurero.getCantidadDescartados());

        revalidate();
        repaint();
    }

    private String textoLinea(int numero, LineaConstruccion linea) {
        if (linea.estaLibre()) {
            return "Línea " + numero + ": Libre";
        }
        return "Línea " + numero + ": " + linea.getPedido().getNombre()
                + " (Faltan " + linea.faltantes() + ")";
    }

    private void clicLinea(int numeroLinea) {
        Fabrica f = juego.getFabrica();
        if (pedidoSeleccionado >= 0) {
            if (f.asignarPedido(pedidoSeleccionado, numeroLinea)) {
                lblEstado.setText("Pedido asignado a la línea " + numeroLinea);
            } else {
                lblEstado.setText("La línea " + numeroLinea + " está ocupada.");
            }
        } else if (materialSeleccionado >= 0) {
            if (f.colocarMaterial(materialSeleccionado, numeroLinea)) {
                lblEstado.setText("Material colocado en la línea " + numeroLinea);
            } else {
                lblEstado.setText("Material incorrecto para esa línea.");
            }
        } else {
            lblEstado.setText("Seleccione un pedido o material primero.");
        }
        revisarEstadoJuego();
    }

    private void descartar() {
        if (materialSeleccionado >= 0) {
            juego.getFabrica().descartarMaterial(materialSeleccionado);
            lblEstado.setText("Material descartado.");
        } else {
            lblEstado.setText("Seleccione un material de la cinta.");
        }
        revisarEstadoJuego();
    }

    private void revisarEstadoJuego() {
        pedidoSeleccionado = -1;
        materialSeleccionado = -1;
        actualizarFabrica();

        Fabrica f = juego.getFabrica();
        if (f.objetivoCumplido()) {
            juego.ganarFabrica();
            mostrarAscensos("¡Meta de Fábrica 1 cumplida! Fábrica 2 EN DESARROLLO.");
        } else if (f.sinPedidos()) {
            juego.perderFabrica();
            mostrarAscensos("Se acabaron los pedidos. Fábrica 2 EN DESARROLLO.");
        }
    }
}