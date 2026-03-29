package cibercafe.gui;

import cibercafe.dao.ClienteDAO;
import cibercafe.modelo.Cliente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * FormClientes - Interfaz gráfica Swing para gestionar clientes del cibercafé.
 * Implementa las operaciones: Insertar, Consultar, Actualizar y Eliminar.
 *
 * Proyecto : Sistema de Gestión CiberCafe
 * Evidencia: GA7-220501096-AA2-EV01
 */
public class FormClientes extends JFrame {

    // -------------------------------------------------------
    // Componentes de la interfaz
    // -------------------------------------------------------
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtCedula;
    private JTextField txtCorreo;
    private JTextField txtTelefono;

    private JButton btnInsertar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnLimpiar;

    private JTable tablaClientes;
    private DefaultTableModel modeloTabla;

    // -------------------------------------------------------
    // DAO
    // -------------------------------------------------------
    private final ClienteDAO clienteDAO = new ClienteDAO();

    // ID del cliente seleccionado en la tabla
    private int idClienteSeleccionado = -1;

    // -------------------------------------------------------
    // Constructor
    // -------------------------------------------------------
    public FormClientes() {
        initComponentes();
        cargarTabla();
    }

    // -------------------------------------------------------
    // Inicializar componentes
    // -------------------------------------------------------
    private void initComponentes() {
        setTitle("CiberCafe - Gestión de Clientes");
        setSize(820, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // --- Panel formulario (NORTE) ---
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos del Cliente"));
        panelFormulario.setBackground(new Color(240, 248, 255));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 10, 6, 10);
        gbc.anchor = GridBagConstraints.WEST;

        // Fila 0: Nombre / Apellido
        agregarEtiqueta(panelFormulario, "Nombre:",   gbc, 0, 0);
        txtNombre   = agregarCampo(panelFormulario, gbc, 1, 0);
        agregarEtiqueta(panelFormulario, "Apellido:", gbc, 2, 0);
        txtApellido = agregarCampo(panelFormulario, gbc, 3, 0);

        // Fila 1: Cédula / Teléfono
        agregarEtiqueta(panelFormulario, "Cédula:",   gbc, 0, 1);
        txtCedula   = agregarCampo(panelFormulario, gbc, 1, 1);
        agregarEtiqueta(panelFormulario, "Teléfono:", gbc, 2, 1);
        txtTelefono = agregarCampo(panelFormulario, gbc, 3, 1);

        // Fila 2: Correo (ancho completo)
        agregarEtiqueta(panelFormulario, "Correo:", gbc, 0, 2);
        txtCorreo = new JTextField(30);
        gbc.gridx = 1; gbc.gridy = 2; gbc.gridwidth = 3; gbc.fill = GridBagConstraints.HORIZONTAL;
        panelFormulario.add(txtCorreo, gbc);
        gbc.gridwidth = 1; gbc.fill = GridBagConstraints.NONE;

        add(panelFormulario, BorderLayout.NORTH);

        // --- Panel botones (CENTRO-ESTE) ---
        JPanel panelBotones = new JPanel(new GridLayout(4, 1, 5, 5));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        btnInsertar   = crearBoton("Insertar",    new Color(46, 139, 87));
        btnActualizar = crearBoton("Actualizar",  new Color(70, 130, 180));
        btnEliminar   = crearBoton("Eliminar",    new Color(178, 34, 34));
        btnLimpiar    = crearBoton("Limpiar",     new Color(105, 105, 105));

        panelBotones.add(btnInsertar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);

        add(panelBotones, BorderLayout.EAST);

        // --- Tabla (CENTRO) ---
        String[] columnas = {"ID", "Nombre", "Apellido", "Cédula", "Correo", "Teléfono"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        tablaClientes = new JTable(modeloTabla);
        tablaClientes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaClientes.getColumnModel().getColumn(0).setPreferredWidth(40);
        tablaClientes.setRowHeight(22);

        JScrollPane scroll = new JScrollPane(tablaClientes);
        scroll.setBorder(BorderFactory.createTitledBorder("Lista de Clientes"));
        add(scroll, BorderLayout.CENTER);

        // --- Listeners ---
        btnInsertar.addActionListener(e   -> accionInsertar());
        btnActualizar.addActionListener(e -> accionActualizar());
        btnEliminar.addActionListener(e   -> accionEliminar());
        btnLimpiar.addActionListener(e    -> limpiarFormulario());

        tablaClientes.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) cargarFilaSeleccionada();
        });
    }

    // -------------------------------------------------------
    // Acciones CRUD
    // -------------------------------------------------------

    /** Inserta un nuevo cliente con los datos del formulario. */
    private void accionInsertar() {
        if (!validarCampos()) return;

        Cliente cliente = obtenerClienteDelFormulario();
        boolean exito = clienteDAO.insertar(cliente);

        if (exito) {
            JOptionPane.showMessageDialog(this, "Cliente insertado correctamente.",
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarFormulario();
            cargarTabla();
        } else {
            JOptionPane.showMessageDialog(this,
                "No se pudo insertar el cliente. Verifique la cédula (debe ser única).",
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Actualiza el cliente seleccionado con los datos del formulario. */
    private void accionActualizar() {
        if (idClienteSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente de la tabla primero.",
                "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!validarCampos()) return;

        Cliente cliente = obtenerClienteDelFormulario();
        cliente.setIdCliente(idClienteSeleccionado);

        boolean exito = clienteDAO.actualizar(cliente);
        if (exito) {
            JOptionPane.showMessageDialog(this, "Cliente actualizado correctamente.",
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarFormulario();
            cargarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo actualizar el cliente.",
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Elimina el cliente seleccionado previa confirmación. */
    private void accionEliminar() {
        if (idClienteSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente de la tabla primero.",
                "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmar = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de que desea eliminar este cliente?",
            "Confirmar eliminación", JOptionPane.YES_NO_OPTION);

        if (confirmar == JOptionPane.YES_OPTION) {
            boolean exito = clienteDAO.eliminar(idClienteSeleccionado);
            if (exito) {
                JOptionPane.showMessageDialog(this, "Cliente eliminado correctamente.",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
                limpiarFormulario();
                cargarTabla();
            } else {
                JOptionPane.showMessageDialog(this,
                    "No se pudo eliminar. El cliente puede tener sesiones registradas.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // -------------------------------------------------------
    // Métodos auxiliares
    // -------------------------------------------------------

    /** Carga todos los clientes desde la BD y los muestra en la tabla. */
    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        List<Cliente> lista = clienteDAO.consultarTodos();
        for (Cliente c : lista) {
            modeloTabla.addRow(new Object[]{
                c.getIdCliente(),
                c.getNombre(),
                c.getApellido(),
                c.getCedula(),
                c.getCorreo(),
                c.getTelefono()
            });
        }
    }

    /** Rellena el formulario con los datos de la fila seleccionada. */
    private void cargarFilaSeleccionada() {
        int fila = tablaClientes.getSelectedRow();
        if (fila == -1) return;

        idClienteSeleccionado = (int) modeloTabla.getValueAt(fila, 0);
        txtNombre.setText((String) modeloTabla.getValueAt(fila, 1));
        txtApellido.setText((String) modeloTabla.getValueAt(fila, 2));
        txtCedula.setText((String) modeloTabla.getValueAt(fila, 3));
        txtCorreo.setText((String) modeloTabla.getValueAt(fila, 4));
        txtTelefono.setText((String) modeloTabla.getValueAt(fila, 5));
    }

    /** Limpia el formulario y resetea la selección. */
    private void limpiarFormulario() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtCedula.setText("");
        txtCorreo.setText("");
        txtTelefono.setText("");
        tablaClientes.clearSelection();
        idClienteSeleccionado = -1;
        txtNombre.requestFocus();
    }

    /** Valida que los campos obligatorios no estén vacíos. */
    private boolean validarCampos() {
        if (txtNombre.getText().trim().isEmpty()  ||
            txtApellido.getText().trim().isEmpty() ||
            txtCedula.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Los campos Nombre, Apellido y Cédula son obligatorios.",
                "Validación", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    /** Construye un objeto Cliente a partir de los valores del formulario. */
    private Cliente obtenerClienteDelFormulario() {
        return new Cliente(
            txtNombre.getText().trim(),
            txtApellido.getText().trim(),
            txtCedula.getText().trim(),
            txtCorreo.getText().trim(),
            txtTelefono.getText().trim()
        );
    }

    // -------------------------------------------------------
    // Métodos auxiliares para construir la UI
    // -------------------------------------------------------
    private void agregarEtiqueta(JPanel panel, String texto,
                                  GridBagConstraints gbc, int x, int y) {
        gbc.gridx = x; gbc.gridy = y;
        panel.add(new JLabel(texto), gbc);
    }

    private JTextField agregarCampo(JPanel panel, GridBagConstraints gbc, int x, int y) {
        JTextField campo = new JTextField(14);
        gbc.gridx = x; gbc.gridy = y;
        panel.add(campo, gbc);
        return campo;
    }

    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setFont(new Font("Arial", Font.BOLD, 12));
        return boton;
    }

    // -------------------------------------------------------
    // Main (punto de entrada para probar el formulario solo)
    // -------------------------------------------------------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FormClientes().setVisible(true);
        });
    }
}
