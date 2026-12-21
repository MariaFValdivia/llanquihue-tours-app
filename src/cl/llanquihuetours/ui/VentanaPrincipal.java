package cl.llanquihuetours.ui;

import cl.llanquihuetours.data.*;
import cl.llanquihuetours.model.Registrable;
import cl.llanquihuetours.utils.RutInvalidoException;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class VentanaPrincipal extends JFrame {

    private GestorEntidades gestor;
    private JTextArea areaListado;
    private JTextField txtBuscar;

    public VentanaPrincipal() {
        gestor = new GestorEntidades();
        setTitle("Llanquihue Tours - Sistema de Gestión");
        setSize(820, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelSuperior = new JPanel(new BorderLayout(5, 5));
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));

        JLabel titulo = new JLabel("Llanquihue Tours - Panel de Registros", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 16));
        panelSuperior.add(titulo, BorderLayout.NORTH);

        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 5));
        txtBuscar = new JTextField(25);
        JButton btnBuscar = new JButton("Buscar");
        JButton btnMostrarTodo = new JButton("Mostrar todo");

        btnBuscar.addActionListener(e -> filtrarRegistros());
        btnMostrarTodo.addActionListener(e -> {
            txtBuscar.setText("");
            actualizarVista();
        });

        panelBusqueda.add(new JLabel("Buscar:"));
        panelBusqueda.add(txtBuscar);
        panelBusqueda.add(btnBuscar);
        panelBusqueda.add(btnMostrarTodo);
        panelSuperior.add(panelBusqueda, BorderLayout.SOUTH);

        add(panelSuperior, BorderLayout.NORTH);

        areaListado = new JTextArea();
        areaListado.setEditable(false);
        areaListado.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaListado.setMargin(new Insets(10, 10, 10, 10));
        add(new JScrollPane(areaListado), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnRuta = new JButton("+ Ruta Gastronómica");
        JButton btnPaseo = new JButton("+ Paseo Lacuestre");
        JButton btnExcursion = new JButton("+ Excursión Cultural");
        JButton btnGuia = new JButton("+ Guía Turístico");
        JButton btnCliente = new JButton("+ Cliente");

        btnRuta.addActionListener(e -> crearRutaGastronomica());
        btnPaseo.addActionListener(e -> crearPaseoLacuestre());
        btnExcursion.addActionListener(e -> crearExcursionCultural());
        btnGuia.addActionListener(e -> crearGuiaTuristico());
        btnCliente.addActionListener(e -> crearCliente());

        panelBotones.add(btnRuta);
        panelBotones.add(btnPaseo);
        panelBotones.add(btnExcursion);
        panelBotones.add(btnGuia);
        panelBotones.add(btnCliente);
        add(panelBotones, BorderLayout.SOUTH);

        actualizarVista();
    }

    private void filtrarRegistros() {
        String texto = txtBuscar.getText();
        List<Registrable> resultados = gestor.buscarPorTexto(texto);
        areaListado.setText(gestor.obtenerResumen(resultados));
        areaListado.setCaretPosition(0);
    }

    private void crearRutaGastronomica() {
        JTextField txtId = new JTextField();
        JTextField txtNombre = new JTextField();
        JTextField txtDesc = new JTextField();
        JTextField txtCosto = new JTextField();
        String[] tiposRuta = {"1 - Buffet", "2 - Cata de Vinos", "3 - Comida local", "4 - Degustación de quesos", "5 - Brunch"};
        JComboBox<String> cbTipo = new JComboBox<>(tiposRuta);
        JTextField txtParadas = new JTextField();
        JTextField txtLocales = new JTextField();
        JCheckBox chkAlojamiento = new JCheckBox("Incluye alojamiento extra");
        JCheckBox chkTransporte = new JCheckBox("Incluye transporte", true);

        Object[] form = {
                "ID Servicio:", txtId,
                "Nombre Servicio:", txtNombre,
                "Descripción:", txtDesc,
                "Costo ($ CLP):", txtCosto,
                "Tipo de Ruta:", cbTipo,
                "Cantidad de paradas:", txtParadas,
                "Locales visitados:", txtLocales,
                chkAlojamiento,
                chkTransporte
        };

        if (JOptionPane.showConfirmDialog(this, form, "Nueva Ruta Gastronómica", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
            try {
                RutaGastronomica rg = new RutaGastronomica(
                        txtNombre.getText().trim(),
                        txtDesc.getText().trim(),
                        1,
                        Double.parseDouble(txtCosto.getText().trim()),
                        true,
                        Integer.parseInt(txtId.getText().trim()),
                        cbTipo.getSelectedIndex() + 1,
                        Integer.parseInt(txtParadas.getText().trim()),
                        txtLocales.getText().trim(),
                        chkAlojamiento.isSelected(),
                        chkTransporte.isSelected()
                );
                gestor.agregarEntidad(rg);
                actualizarVista();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Verifica que ID, Costo y Paradas sean números válidos.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void crearPaseoLacuestre() {
        JTextField txtId = new JTextField();
        JTextField txtNombre = new JTextField();
        JTextField txtDesc = new JTextField();
        JTextField txtCosto = new JTextField();
        String[] tiposPaseo = {"1 - Paseo Terrestre", "2 - Paseo Acuático", "3 - Paseo Aéreo"};
        JComboBox<String> cbTipo = new JComboBox<>(tiposPaseo);
        cbTipo.setSelectedIndex(1);
        JTextField txtLugar = new JTextField();
        JTextField txtEmbarcacion = new JTextField();
        JTextField txtPersonas = new JTextField();

        Object[] form = {
                "ID Servicio:", txtId,
                "Nombre Servicio:", txtNombre,
                "Descripción:", txtDesc,
                "Costo ($ CLP):", txtCosto,
                "Tipo de Paseo:", cbTipo,
                "Lugar de paseo:", txtLugar,
                "Tipo de embarcación:", txtEmbarcacion,
                "Cantidad de personas:", txtPersonas
        };

        if (JOptionPane.showConfirmDialog(this, form, "Nuevo Paseo Lacuestre", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
            try {
                PaseoLacuestre pl = new PaseoLacuestre(
                        txtNombre.getText().trim(),
                        txtDesc.getText().trim(),
                        2,
                        Double.parseDouble(txtCosto.getText().trim()),
                        true,
                        Integer.parseInt(txtId.getText().trim()),
                        cbTipo.getSelectedIndex() + 1,
                        txtLugar.getText().trim(),
                        txtEmbarcacion.getText().trim(),
                        Integer.parseInt(txtPersonas.getText().trim())
                );
                gestor.agregarEntidad(pl);
                actualizarVista();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Verifica que ID, Costo y Personas sean números válidos.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void crearExcursionCultural() {
        JTextField txtId = new JTextField();
        JTextField txtNombre = new JTextField();
        JTextField txtDesc = new JTextField();
        JTextField txtCosto = new JTextField();
        String[] tiposExc = {"1 - Trekking", "2 - Histórica", "3 - Acuática"};
        JComboBox<String> cbTipo = new JComboBox<>(tiposExc);
        JTextField txtLugar = new JTextField();
        JCheckBox chkHistorico = new JCheckBox("Es lugar histórico", true);
        JCheckBox chkTransporte = new JCheckBox("Incluye transporte");
        JCheckBox chkComida = new JCheckBox("Incluye comida");

        Object[] form = {
                "ID Servicio:", txtId,
                "Nombre Servicio:", txtNombre,
                "Descripción:", txtDesc,
                "Costo ($ CLP):", txtCosto,
                "Tipo Excursión:", cbTipo,
                "Lugar de visita:", txtLugar,
                chkHistorico,
                chkTransporte,
                chkComida
        };

        if (JOptionPane.showConfirmDialog(this, form, "Nueva Excursión Cultural", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
            try {
                ExcursionCultural ec = new ExcursionCultural(
                        txtNombre.getText().trim(),
                        txtDesc.getText().trim(),
                        3,
                        Double.parseDouble(txtCosto.getText().trim()),
                        true,
                        Integer.parseInt(txtId.getText().trim()),
                        cbTipo.getSelectedIndex() + 1,
                        txtLugar.getText().trim(),
                        chkHistorico.isSelected(),
                        chkTransporte.isSelected(),
                        chkComida.isSelected()
                );
                gestor.agregarEntidad(ec);
                actualizarVista();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Verifica que ID y Costo sean números válidos.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void crearGuiaTuristico() {
        JTextField txtRut = new JTextField();
        JTextField txtNombre = new JTextField();
        JTextField txtIdioma = new JTextField();
        JTextField txtExp = new JTextField();

        Object[] form = {
                "RUT (ej: 18.345.678-9):", txtRut,
                "Nombre completo:", txtNombre,
                "Idiomas:", txtIdioma,
                "Años de experiencia:", txtExp
        };

        if (JOptionPane.showConfirmDialog(this, form, "Nuevo Guía Turístico", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
            try {
                Rut rut = new Rut(txtRut.getText().trim());
                GuiaTuristico gt = new GuiaTuristico(
                        rut,
                        txtNombre.getText().trim(),
                        txtIdioma.getText().trim(),
                        Integer.parseInt(txtExp.getText().trim())
                );
                gestor.agregarEntidad(gt);
                actualizarVista();
            } catch (RutInvalidoException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "RUT inválido", JOptionPane.WARNING_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Los años de experiencia deben ser un número entero.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void crearCliente() {
        JTextField txtRut = new JTextField();
        JTextField txtNombre = new JTextField();
        JTextField txtCorreo = new JTextField();
        JTextField txtTelefono = new JTextField();

        Object[] form = {
                "RUT (ej: 19.456.789-2):", txtRut,
                "Nombre completo:", txtNombre,
                "Correo electrónico:", txtCorreo,
                "Teléfono:", txtTelefono
        };

        if (JOptionPane.showConfirmDialog(this, form, "Nuevo Cliente", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
            try {
                Rut rut = new Rut(txtRut.getText().trim());
                Cliente cliente = new Cliente(
                        rut,
                        txtNombre.getText().trim(),
                        txtCorreo.getText().trim(),
                        txtTelefono.getText().trim()
                );
                gestor.agregarEntidad(cliente);
                actualizarVista();
            } catch (RutInvalidoException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "RUT inválido", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void actualizarVista() {
        areaListado.setText(gestor.obtenerResumenCompleto());
        areaListado.setCaretPosition(0);
    }
}
