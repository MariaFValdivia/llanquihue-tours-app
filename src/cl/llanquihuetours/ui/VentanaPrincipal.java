package cl.llanquihuetours.ui;

import cl.llanquihuetours.data.*;
import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private GestorEntidades gestor;
    private JTextArea areaListado;

    public VentanaPrincipal() {
        gestor = new GestorEntidades();
        setTitle("Llanquihue Tours - Gestión de Servicios y Guías");
        setSize(760, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel titulo = new JLabel("Llanquihue Tours - Panel de Registros", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 16));
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
        add(titulo, BorderLayout.NORTH);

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

        btnRuta.addActionListener(e -> crearRutaGastronomica());
        btnPaseo.addActionListener(e -> crearPaseoLacuestre());
        btnExcursion.addActionListener(e -> crearExcursionCultural());
        btnGuia.addActionListener(e -> crearGuiaTuristico());

        panelBotones.add(btnRuta);
        panelBotones.add(btnPaseo);
        panelBotones.add(btnExcursion);
        panelBotones.add(btnGuia);
        add(panelBotones, BorderLayout.SOUTH);

        actualizarVista();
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
                JOptionPane.showMessageDialog(this, "Verifica que ID, Costo y Paradas sean números válidos.", "Error de ingreso", JOptionPane.ERROR_MESSAGE);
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
                JOptionPane.showMessageDialog(this, "Verifica que ID, Costo y Personas sean números válidos.", "Error de ingreso", JOptionPane.ERROR_MESSAGE);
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
                JOptionPane.showMessageDialog(this, "Verifica que ID y Costo sean números válidos.", "Error de ingreso", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void crearGuiaTuristico() {
        JTextField txtRut = new JTextField();
        JTextField txtNombre = new JTextField();
        JTextField txtIdioma = new JTextField();
        JTextField txtExp = new JTextField();

        Object[] form = {
                "RUT:", txtRut,
                "Nombre completo:", txtNombre,
                "Idiomas:", txtIdioma,
                "Años de experiencia:", txtExp
        };

        if (JOptionPane.showConfirmDialog(this, form, "Nuevo Guía Turístico", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
            try {
                GuiaTuristico gt = new GuiaTuristico(
                        txtRut.getText().trim(),
                        txtNombre.getText().trim(),
                        txtIdioma.getText().trim(),
                        Integer.parseInt(txtExp.getText().trim())
                );
                gestor.agregarEntidad(gt);
                actualizarVista();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Los años de experiencia deben ser un número entero.", "Error de ingreso", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void actualizarVista() {
        areaListado.setText(gestor.obtenerResumenCompleto());
        areaListado.setCaretPosition(0);
    }
}