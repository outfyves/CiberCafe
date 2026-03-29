package cibercafe.gui;

import javax.swing.*;
import java.awt.*;

/**
 * VentanaPrincipal - Ventana principal del Sistema de Gestión CiberCafe.
 * Sirve como punto de entrada y menú de navegación.
 *
 * Proyecto : Sistema de Gestión CiberCafe
 * Evidencia: GA7-220501096-AA2-EV01
 */
public class VentanaPrincipal extends JFrame {

    public VentanaPrincipal() {
        initComponentes();
    }

    private void initComponentes() {
        setTitle("Sistema de Gestión - CiberCafe");
        setSize(500, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- Encabezado ---
        JLabel lblTitulo = new JLabel("Sistema CiberCafe", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 26));
        lblTitulo.setOpaque(true);
        lblTitulo.setBackground(new Color(30, 80, 140));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(lblTitulo, BorderLayout.NORTH);

        // --- Panel central con botones de módulos ---
        JPanel panelMenu = new JPanel(new GridLayout(3, 1, 15, 15));
        panelMenu.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));
        panelMenu.setBackground(new Color(245, 248, 255));

        JButton btnClientes  = crearBotonMenu("Gestión de Clientes",  new Color(46, 139, 87));
        JButton btnEquipos   = crearBotonMenu("Gestión de Equipos",   new Color(70, 130, 180));
        JButton btnSesiones  = crearBotonMenu("Registrar Sesión",     new Color(153, 101, 21));

        panelMenu.add(btnClientes);
        panelMenu.add(btnEquipos);
        panelMenu.add(btnSesiones);

        add(panelMenu, BorderLayout.CENTER);

        // --- Pie ---
        JLabel lblPie = new JLabel("GA7-220501096-AA2-EV01  •  JDBC + MySQL",
            SwingConstants.CENTER);
        lblPie.setFont(new Font("Arial", Font.ITALIC, 11));
        lblPie.setForeground(Color.GRAY);
        lblPie.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
        add(lblPie, BorderLayout.SOUTH);

        // --- Acciones ---
        btnClientes.addActionListener(e -> new FormClientes().setVisible(true));
        btnEquipos.addActionListener(e ->
            JOptionPane.showMessageDialog(this,
                "Módulo de Equipos — próximamente.", "Info",
                JOptionPane.INFORMATION_MESSAGE));
        btnSesiones.addActionListener(e ->
            JOptionPane.showMessageDialog(this,
                "Módulo de Sesiones — próximamente.", "Info",
                JOptionPane.INFORMATION_MESSAGE));
    }

    private JButton crearBotonMenu(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Arial", Font.BOLD, 14));
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return boton;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {}
            new VentanaPrincipal().setVisible(true);
        });
    }
}
