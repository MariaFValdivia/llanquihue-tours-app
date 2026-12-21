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
        add(panelBotones
