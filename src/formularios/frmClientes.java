package formularios;

import clases.Datos;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import javax.swing.event.InternalFrameEvent;
import javax.swing.event.InternalFrameListener;
import javax.swing.table.DefaultTableModel;

public class frmClientes extends JInternalFrame {

    //Definicion de objetos
    private JLabel lblIdClientes;
    private JLabel lblTipoId;
    private JLabel lblNombres;
    private JLabel lblApellidos;
    private JLabel lblDireccion;
    private JLabel lblTelefono;
    private JLabel lblCiudad;
    private JLabel lblFechaNacimientos;
    private JLabel lblFechaIngreso;
    private JLabel lblMensajes;
    private JTextField txtIdClientes;
    private JTextField txtNombres;
    private JTextField txtApellidos;
    private JTextField txtDireccion;
    private JTextField txtTelefono;
    private JComboBox cmbTipoId;
    private JComboBox cmbCiudad;
    private JDateChooser dchFechaNacimiento;
    private JDateChooser dchFechaIngreso;
    private JButton btnPrimero;
    private JButton btnAnterior;
    private JButton btnSiguiente;
    private JButton btnUltimo;
    private JButton btnNuevo;
    private JButton btnModificar;
    private JButton btnGuardar;
    private JButton btnCancelar;
    private JButton btnBorrar;
    private JButton btnBuscar;
    private JTable tblTabla;
    private JScrollPane scrTabla;

    //Atributos
    private Datos misDatos;
    private DefaultTableModel miTabla;
    private int cliAct= 0;
    private String tiposId[] = {"Cedula de Ciudadania", "Tarjeta de Identidad","Registro civil", "Pasaporte", "Cedula de Extranjeria"};
    private String ciudades[] = {"Medellin", "Bogota", "Cali", "Pasto", "Barranquilla"};
    private boolean esNuevo = false;

    //Metodos
    public void setDatos (Datos datos) {
        misDatos = datos;
    }

    //Constructor
    public frmClientes() {
        //Propiedades del formulario
        setClosable(true);
        setIconifiable(true);
        setResizable(false);
        setTitle("Clientes");
        setLayout(null);
        setSize(650, 500);

        //Creacion de los iconos
        Icon icoPrimero = new ImageIcon(getClass().getResource("/images/Primera.png"));
        Icon icoAnterior = new ImageIcon(getClass().getResource("/images/Anterior.png"));
        Icon icoSiguiente = new ImageIcon(getClass().getResource("/images/Siguiente.png"));
        Icon icoUltimo = new ImageIcon(getClass().getResource("/images/Ultimo.png"));
        Icon icoNuevo = new ImageIcon(getClass().getResource("/images/Nueva.png"));
        Icon icoModificar = new ImageIcon(getClass().getResource("/images/Modificar.png"));
        Icon icoGuardar = new ImageIcon(getClass().getResource("/images/Guardar.png"));
        Icon icoCancelar = new ImageIcon(getClass().getResource("/images/Cancelar2.png"));
        Icon icoBorrar = new ImageIcon(getClass().getResource("/images/Borrar2.png"));
        Icon icoBuscar = new ImageIcon(getClass().getResource("/images/Buscar.png"));

        //creacion de objetos
        lblIdClientes = new JLabel( "ID Cliente: ");
        txtIdClientes = new JTextField(12);
        lblTipoId = new JLabel("Tipo identificacion: ");
        cmbTipoId = new JComboBox(tiposId);
        lblNombres = new JLabel("Nombres: ");
        txtNombres = new JTextField(30);
        lblApellidos = new JLabel("Apellidos: ");
        txtApellidos = new JTextField(30);
        lblDireccion = new JLabel("Direccion: ");
        txtDireccion = new JTextField(50);
        lblTelefono = new JLabel("Telefono: ");
        txtTelefono = new JTextField(20);
        lblCiudad = new JLabel("Ciudad: ");
        cmbCiudad = new JComboBox(ciudades);
        lblFechaNacimientos = new JLabel("Fecha Nacimiento: ");
        dchFechaNacimiento = new JDateChooser();
        lblFechaIngreso = new JLabel("Fecha Ingreso: ");
        dchFechaIngreso = new JDateChooser();
        lblMensajes = new JLabel("Csmpos obligatorios ");
        btnPrimero = new JButton(icoPrimero);
        btnAnterior = new JButton(icoAnterior);
        btnSiguiente = new JButton(icoSiguiente);
        btnUltimo = new JButton(icoUltimo);
        btnNuevo = new JButton(icoNuevo);
        btnModificar = new JButton(icoModificar);
        btnGuardar = new JButton(icoGuardar);
        btnCancelar = new JButton(icoCancelar);
        btnBorrar = new JButton(icoBorrar);
        btnBuscar = new JButton(icoBuscar);
        tblTabla = new JTable();
        scrTabla = new JScrollPane(tblTabla);

        //Propiedades de los objetos
        btnPrimero.setToolTipText("Va al primer registro");
        btnAnterior.setToolTipText("Va al anterior registro");
        btnSiguiente.setToolTipText("Va al siguiente registro");
        btnUltimo.setToolTipText("Va al ultimo registro");
        btnNuevo.setToolTipText("Va al nuevo registro");
        btnModificar.setToolTipText("Modifica el registro antiguo");
        btnGuardar.setToolTipText("Guarda los cambios en el registro");
        btnCancelar.setToolTipText("Cancela los cambios hechos al registro");
        btnBorrar.setToolTipText("Borra el registro actual");
        btnBuscar.setToolTipText("Busca un registro");

        //Ligamos la tabla al sroll
        scrTabla.setViewportView(tblTabla);


        //Adicionamos los objetos al formulario
        add(lblIdClientes);
        add(txtIdClientes);
        add(lblTipoId);
        add(cmbTipoId);
        add(lblNombres);
        add(txtNombres);
        add(lblApellidos);
        add(txtApellidos);
        add(lblDireccion);
        add(txtDireccion);
        add(lblTelefono);
        add(txtTelefono);
        add(lblCiudad);
        add(cmbCiudad);
        add(lblFechaNacimientos);
        add(dchFechaNacimiento);
        add(lblFechaIngreso);
        add(dchFechaIngreso);
        add(lblMensajes);
        add(btnPrimero);
        add(btnAnterior);
        add(btnSiguiente);
        add(btnUltimo);
        add(btnNuevo);
        add(btnModificar);
        add(btnGuardar);
        add(btnCancelar);
        add(btnBorrar);
        add(btnBuscar);
        add(scrTabla);

        //Ubicacion de kis objetos en el formulario
        lblIdClientes.reshape              ( 20, 20, 110, 20);
        txtIdClientes.reshape              (130, 20, 100, 20);
        lblTipoId.reshape                  (250, 20, 120, 20);
        cmbTipoId.reshape                  (380, 20, 130, 20);

        lblNombres.reshape                 (20,  45, 110, 20);
        txtNombres.reshape                 (130, 45, 370, 20);

        lblApellidos.reshape               (20,  70, 110, 20);
        txtApellidos.reshape               (130, 70, 370, 20);

        lblDireccion.reshape               (20,  95, 110, 20);
        txtDireccion.reshape               (130, 95, 370, 20);

        lblTelefono.reshape                (20,  120, 110, 20);
        txtTelefono.reshape                (130, 120, 100, 20);
        lblCiudad.reshape                  (300, 120, 120, 20);
        cmbCiudad.reshape                  (400, 120, 100, 20);

        lblFechaNacimientos.reshape        (20,  145, 110, 20);
        dchFechaNacimiento.reshape         (130, 145, 100, 20);
        lblFechaIngreso.reshape            (300, 145, 120, 20);
        dchFechaIngreso.reshape            (400, 145, 100, 20);

        lblMensajes.reshape                (20, 170,400,  20);

        btnPrimero.reshape                 (20,  195, 45, 45);
        btnAnterior.reshape                (70,  195, 45, 45);
        btnSiguiente.reshape               (120, 195, 45, 45);
        btnUltimo.reshape                  (170, 195, 45, 45);
        btnNuevo.reshape                   (220, 195, 45, 45);
        btnModificar.reshape               (270, 195, 45, 45);
        btnGuardar.reshape                 (320, 195, 45, 45);
        btnCancelar.reshape                (370, 195, 45, 45);
        btnBorrar.reshape                  (420, 195, 45, 45);
        btnBuscar.reshape                  (470, 195, 45, 45);

        scrTabla.reshape                   (20, 245, 600, 200);

        addInternalFrameListener(new InternalFrameListener() {
            @Override
            public void internalFrameOpened(InternalFrameEvent e) {
                forminternalFrameOpened(e);

            }

            @Override
            public void internalFrameClosing(InternalFrameEvent e) {

            }

            @Override
            public void internalFrameClosed(InternalFrameEvent e) {

            }

            @Override
            public void internalFrameIconified(InternalFrameEvent e) {

            }

            @Override
            public void internalFrameDeiconified(InternalFrameEvent e) {

            }

            @Override
            public void internalFrameActivated(InternalFrameEvent e) {

            }

            @Override
            public void internalFrameDeactivated(InternalFrameEvent e) {

            }
        });

    }

    private void forminternalFrameOpened (InternalFrameEvent e) {
        cargarTabla();
        mostrarRegistro();
        deshabilitarCampos();
    }

    private void cargarTabla() {
        String titulos[] = {"ID Cliente", "Tipo ID", "Nombres", "Apellidos", "Direccion", "Telefono","Ciudad",
                 "F. Nacimiento", "F. Ingreso"};
        String registro[] = new String[10];
        miTabla = new DefaultTableModel(null, titulos);

        for(int i = 0; i < misDatos.getNumeroClientes(); i++){
            registro[0] = misDatos.getClientes()[i].getIdCliente();
            registro[1] = tipoId(misDatos.getClientes()[i].getTipoId());
            registro[2] = misDatos.getClientes()[i].getNombres();
            registro[3] = misDatos.getClientes()[i].getApellidos();
            registro[4] = misDatos.getClientes()[i].getDireccion();
            registro[5] = misDatos.getClientes()[i].getTelefono();
            registro[6] = ciudad(misDatos.getClientes()[i].getCiudad());
            registro[7] = "" + misDatos.getClientes()[i].getFechaNacimiento();
            registro[8] = "" + misDatos.getClientes()[i].getFechaIngreso();
            miTabla.addRow(registro);
        }

        tblTabla.setModel(miTabla);
    }

    private void mostrarRegistro(){
        txtIdClientes.setText(misDatos.getClientes()[cliAct].getIdCliente());
        cmbTipoId.setSelectedIndex(misDatos.getClientes()[cliAct].getTipoId());
        txtNombres.setText(misDatos.getClientes()[cliAct].getNombres());
        txtApellidos.setText(misDatos.getClientes()[cliAct].getApellidos());
        txtDireccion.setText(misDatos.getClientes()[cliAct].getDireccion());
        txtTelefono.setText(misDatos.getClientes()[cliAct].getTelefono());
        cmbCiudad.setSelectedIndex(misDatos.getClientes()[cliAct].getCiudad());
        dchFechaNacimiento.setDate(misDatos.getClientes()[cliAct].getFechaNacimiento());
        dchFechaIngreso.setDate(misDatos.getClientes()[cliAct].getFechaIngreso());
    }

    private void  deshabilitarCampos() {
        btnPrimero.setEnabled(true);
        btnAnterior.setEnabled(true);
        btnSiguiente.setEnabled(true);
        btnUltimo.setEnabled(true);
        btnNuevo.setEnabled(true);
        btnModificar.setEnabled(true);
        btnGuardar.setEnabled(false);
        btnCancelar.setEnabled(false);
        btnBorrar.setEnabled(true);
        btnBuscar.setEnabled(true);

        txtIdClientes.setEnabled(false);
        cmbTipoId.setEnabled(false);
        txtNombres.setEnabled(false);
        txtApellidos.setEnabled(false);
        txtDireccion.setEnabled(false);
        txtTelefono.setEnabled(false);
        cmbCiudad.setEnabled(false);
        dchFechaNacimiento.setEnabled(false);
        dchFechaIngreso.setEnabled(false);
    }

    private void  habilitarCampos() {
        btnPrimero.setEnabled(false);
        btnAnterior.setEnabled(false);
        btnSiguiente.setEnabled(false);
        btnUltimo.setEnabled(false);
        btnNuevo.setEnabled(false);
        btnModificar.setEnabled(false);
        btnGuardar.setEnabled(true);
        btnCancelar.setEnabled(true);
        btnBorrar.setEnabled(false);
        btnBuscar.setEnabled(false);

        txtIdClientes.setEnabled(true);
        cmbTipoId.setEnabled(true);
        txtNombres.setEnabled(true);
        txtApellidos.setEnabled(true);
        txtDireccion.setEnabled(true);
        txtTelefono.setEnabled(true);
        cmbCiudad.setEnabled(true);
        dchFechaNacimiento.setEnabled(true);
        dchFechaIngreso.setEnabled(true);
    }


    private String tipoId(int id){
        switch (id){
            case 0: return "Cedula de Ciudadania";
            case 1: return "Tarjeta de Identidad";
            case 2: return "Registro civil";
            case 3: return "Pasaporte";
            case 4: return "Cedula de Extranjeria";
            default: return "Desconocido";
        }
    }

    private String ciudad(int id){
        switch (id){
            case 0: return "Medellin";
            case 1: return "Bogota";
            case 2: return "Cali";
            case 3: return "Pasto";
            case 4: return "Barranquilla";
            default: return "Desconocido";
        }
    }


}
