/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author 06alo
 */


import controlador.Controlador;
import modelo.Huesped;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Vista principal del patrón MVC.
 * Contiene el formulario de captura y el JTextArea para listar registros.
 * Diseño basado en la maquetación del ejercicio (figura de referencia).
 */
public class VentanaPrincipal extends JFrame {

    // ── Componentes del formulario (izquierda) ──────────────────────────────
    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtApellidos;
    private JTextField txtProcedencia;

    // ── Componentes de listado (derecha) ────────────────────────────────────
    private JTextArea txtAreaLista;

    // ── Botones ─────────────────────────────────────────────────────────────
    private JButton btnRegistrar;
    private JButton btnListar;

    // ── Controlador ─────────────────────────────────────────────────────────
    private Controlador controlador;

    // ────────────────────────────────────────────────────────────────────────
    //  Constructor
    // ────────────────────────────────────────────────────────────────────────
    public VentanaPrincipal() {
        controlador = new Controlador();
        initComponents();
        configurarVentana();
        asignarEventos();
    }

    // ────────────────────────────────────────────────────────────────────────
    //  Inicializar componentes y layout
    // ────────────────────────────────────────────────────────────────────────
    private void initComponents() {

        // ── Panel principal ──────────────────────────────────────────────
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panelPrincipal.setBackground(new Color(245, 245, 250));

        // ── Panel izquierdo: formulario ──────────────────────────────────
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBackground(new Color(245, 245, 250));
        panelFormulario.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(100, 100, 200), 1),
                "Datos del Huésped",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 12),
                new Color(60, 60, 180)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ID
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        panelFormulario.add(new JLabel("ID:"), gbc);
        txtId = new JTextField(12);
        gbc.gridx = 1; gbc.weightx = 1;
        panelFormulario.add(txtId, gbc);

        // Nombre
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panelFormulario.add(new JLabel("Nombre:"), gbc);
        txtNombre = new JTextField(12);
        gbc.gridx = 1; gbc.weightx = 1;
        panelFormulario.add(txtNombre, gbc);

        // Apellidos
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        panelFormulario.add(new JLabel("Apellidos:"), gbc);
        txtApellidos = new JTextField(12);
        gbc.gridx = 1; gbc.weightx = 1;
        panelFormulario.add(txtApellidos, gbc);

        // Procedencia
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        panelFormulario.add(new JLabel("Procedencia:"), gbc);
        txtProcedencia = new JTextField(12);
        gbc.gridx = 1; gbc.weightx = 1;
        panelFormulario.add(txtProcedencia, gbc);

        // ── Panel derecho: lista ─────────────────────────────────────────
        JPanel panelLista = new JPanel(new BorderLayout());
        panelLista.setBackground(new Color(245, 245, 250));
        panelLista.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(100, 100, 200), 1),
                "Lista de Huéspedes",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 12),
                new Color(60, 60, 180)));

        txtAreaLista = new JTextArea(12, 30);
        txtAreaLista.setEditable(false);
        txtAreaLista.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtAreaLista.setBackground(new Color(255, 255, 255));
        JScrollPane scrollPane = new JScrollPane(txtAreaLista);
        panelLista.add(scrollPane, BorderLayout.CENTER);

        // ── Panel central: formulario + lista lado a lado ────────────────
        JPanel panelCentro = new JPanel(new GridLayout(1, 2, 10, 0));
        panelCentro.setBackground(new Color(245, 245, 250));
        panelCentro.add(panelFormulario);
        panelCentro.add(panelLista);

        // ── Panel inferior: botones ──────────────────────────────────────
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 8));
        panelBotones.setBackground(new Color(245, 245, 250));

        btnRegistrar = new JButton("Registrar");
        estilizarBoton(btnRegistrar, new Color(60, 120, 200));

        btnListar = new JButton("Listar");
        estilizarBoton(btnListar, new Color(80, 160, 80));

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnListar);

        // ── Ensamblar ventana ────────────────────────────────────────────
        panelPrincipal.add(panelCentro, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        setContentPane(panelPrincipal);
    }

    private void estilizarBoton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(130, 35));
    }

    // ────────────────────────────────────────────────────────────────────────
    //  Configuración de la ventana principal
    // ────────────────────────────────────────────────────────────────────────
    private void configurarVentana() {
        setTitle("Crear y Leer XML - Huéspedes");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setMinimumSize(new Dimension(700, 380));
        setLocationRelativeTo(null); // centrar en pantalla
        setVisible(true);
    }

    // ────────────────────────────────────────────────────────────────────────
    //  Asignar eventos a los botones
    // ────────────────────────────────────────────────────────────────────────
    private void asignarEventos() {

        // ── Botón Registrar ──────────────────────────────────────────────
        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    controlador.registrarHuesped(
                            txtId.getText(),
                            txtNombre.getText(),
                            txtApellidos.getText(),
                            txtProcedencia.getText()
                    );
                    JOptionPane.showMessageDialog(
                            VentanaPrincipal.this,
                            "Huésped registrado correctamente.",
                            "Éxito",
                            JOptionPane.INFORMATION_MESSAGE);
                    limpiarCampos();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(
                            VentanaPrincipal.this,
                            "Error: " + ex.getMessage(),
                            "Error al registrar",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // ── Botón Listar ─────────────────────────────────────────────────
        btnListar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    List<Huesped> lista = controlador.listarHuespedes();
                    txtAreaLista.setText(""); // limpiar antes de mostrar

                    if (lista.isEmpty()) {
                        txtAreaLista.setText("No hay huéspedes registrados.");
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append(String.format("%-5s %-15s %-20s %-15s%n",
                                "ID", "Nombre", "Apellidos", "Procedencia"));
                        sb.append("-".repeat(58)).append("\n");
                        for (Huesped h : lista) {
                            sb.append(String.format("%-5d %-15s %-20s %-15s%n",
                                    h.getIdHuesped(),
                                    h.getNombre(),
                                    h.getApellidos(),
                                    h.getProcedencia()));
                        }
                        txtAreaLista.setText(sb.toString());
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(
                            VentanaPrincipal.this,
                            "Error al listar: " + ex.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    // ────────────────────────────────────────────────────────────────────────
    //  Limpiar los campos del formulario
    // ────────────────────────────────────────────────────────────────────────
    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtApellidos.setText("");
        txtProcedencia.setText("");
        txtId.requestFocus();
    }
}