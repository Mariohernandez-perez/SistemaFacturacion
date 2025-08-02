package formularios;

import clases.Datos;
import clases.Usuario;

import javax.swing.*;
import javax.swing.event.InternalFrameEvent;
import javax.swing.event.InternalFrameListener;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;

public class frmUsuarios extends JInternalFrame {
    //Definicion de objetos
    private JLabel lblIdusuario;
    private JLabel lblPerfil;
    private JLabel lblNombres;
    private JLabel lblApellidos;
    private JLabel lblClave;
    private JLabel lblConfirmacion;
    private JLabel lblMensajes;
    private JTextField txtNombres;
    private JTextField txtIdUsuario;
    private JTextField txtApellidos;
    private JPasswordField txtClave;
    private JPasswordField txtConfirmacion;
    private JComboBox cmbPerfil;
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
    private int usuAct= 0;
    private String perfiles[] = {"Administrador","Empleado" };
    private boolean esNuevo = false;

    //Metodos
    public void setDatos (Datos datos) {
        misDatos = datos;
    }

    //Constructor
    public frmUsuarios() {
        //Propiedades del formulario
        setClosable(true);
        setIconifiable(true);
        setResizable(false);
        setTitle("Usuarios");
        setLayout(null);
        setSize(550, 450);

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
        lblIdusuario = new JLabel( "ID Usuario: ");
        txtIdUsuario = new JTextField(10);
        lblPerfil = new JLabel("Perfil: ");
        cmbPerfil = new JComboBox(perfiles);
        lblNombres = new JLabel("Nombres: ");
        txtNombres = new JTextField(30);
        lblApellidos = new JLabel("Apellidos: ");
        txtApellidos = new JTextField(30);
        lblClave = new JLabel("Clave: ");
        txtClave = new JPasswordField(10);
        lblConfirmacion = new JLabel("Confirmacion: ");
        txtConfirmacion = new JPasswordField(10);
        lblMensajes = new JLabel("Csmpos obligatorios");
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
        add(lblIdusuario);
        add(txtIdUsuario);
        add(lblPerfil);
        add(cmbPerfil);
        add(lblNombres);
        add(txtNombres);
        add(lblApellidos);
        add(txtApellidos);
        add(lblClave);
        add(txtClave);
        add(lblConfirmacion);
        add(txtConfirmacion);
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
        lblIdusuario.reshape   ( 20, 20, 110, 20);
        txtIdUsuario.reshape   (130, 20, 100, 20);
        lblPerfil.reshape      (300, 20, 120, 20);
        cmbPerfil.reshape      (400, 20, 100, 20);

        lblNombres.reshape     (20,  45, 110, 20);
        txtNombres.reshape     (130, 45, 370, 20);

        lblApellidos.reshape   (20,  70, 110, 20);
        txtApellidos.reshape   (130, 70, 370, 20);

        lblClave.reshape       (20,  95, 110, 20);
        txtClave.reshape       (130, 95, 100, 20);
        lblConfirmacion.reshape(300, 95, 120, 20);
        txtConfirmacion.reshape(400, 95, 100, 20);

        lblMensajes.reshape    (20, 120,400,  20);

        btnPrimero.reshape     (20,  145, 45, 45);
        btnAnterior.reshape    (70,  145, 45, 45);
        btnSiguiente.reshape   (120, 145, 45, 45);
        btnUltimo.reshape      (170, 145, 45, 45);
        btnNuevo.reshape       (220, 145, 45, 45);
        btnModificar.reshape   (270, 145, 45, 45);
        btnGuardar.reshape     (320, 145, 45, 45);
        btnCancelar.reshape    (370, 145, 45, 45);
        btnBorrar.reshape      (420, 145, 45, 45);
        btnBuscar.reshape      (470, 145, 45, 45);

        scrTabla.reshape       (20, 195, 500, 200);

        //Eventos del formulario interno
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

        //adicionamos los eventos de los botones
        btnPrimero.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnPrimeroActionPerformed(e);
            }
        });

        btnAnterior.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnAnteriorActionPerformed(e);
            }
        });

        btnSiguiente.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnSiguienteActionPerformed(e);
            }
        });

        btnUltimo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnUltimoActionPerformed(e);
            }
        });

        btnNuevo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnNuevoActionPerformed(e);
            }
        });

        btnModificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnModificarActionPerformed(e);
            }
        });

        btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnGuardarActionPerformed(e);
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnCancelarActionPerformed(e);
            }
        });

        btnBorrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnBorrarActionPerformed(e);
            }
        });

        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnBuscarActionPerformed(e);
            }
        });


    }

    private void forminternalFrameOpened (InternalFrameEvent e) {
        cargarTabla();
        mostrarRegistro();
        deshabilitarCampos();
    }

    private void cargarTabla() {
        String titulos[] = {"ID Usuario", "Perfil", "Nombres", "Apellidos"};
        String registro[] = new String[4];
        miTabla = new DefaultTableModel(null, titulos);

        for(int i = 0; i < misDatos.getNumeroUsuarios(); i++){
            registro[0] = misDatos.getUsuarios()[i].getIdUsuario();
            registro[1] = perfil(misDatos.getUsuarios()[i].getPerfil());
            registro[2] = misDatos.getUsuarios()[i].getNombres();
            registro[3] = misDatos.getUsuarios()[i].getApellidos();
            miTabla.addRow(registro);
        }

        tblTabla.setModel(miTabla);
    }

    private void mostrarRegistro(){
        txtIdUsuario.setText(misDatos.getUsuarios()[usuAct].getIdUsuario());
        cmbPerfil.setSelectedIndex(misDatos.getUsuarios()[usuAct].getPerfil());
        txtNombres.setText(misDatos.getUsuarios()[usuAct].getNombres());
        txtApellidos.setText(misDatos.getUsuarios()[usuAct].getApellidos());
        txtClave.setText(misDatos.getUsuarios()[usuAct].getClave());
        txtConfirmacion.setText(misDatos.getUsuarios()[usuAct].getClave());
    }

    private void  deshabilitarCampos() {
        btnPrimero.setEnabled(true);
        btnAnterior.setEnabled(true);
        btnSiguiente.setEnabled(true);
        btnUltimo.setEnabled(true);
        btnNuevo.setEnabled(true);
        btnModificar.setEnabled(true);
        btnGuardar.setEnabled(true);
        btnCancelar.setEnabled(true);
        btnBorrar.setEnabled(true);
        btnBuscar.setEnabled(true);

        txtIdUsuario.setEnabled(false);
        cmbPerfil.setEnabled(false);
        txtNombres.setEnabled(false);
        txtApellidos.setEnabled(false);
        txtClave.setEnabled(false);
        txtConfirmacion.setEnabled(false);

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

        cmbPerfil.setEnabled(true);
        txtNombres.setEnabled(true);
        txtApellidos.setEnabled(true);
        txtClave.setEnabled(true);
        txtConfirmacion.setEnabled(true);
    }

    private String perfil(int id){
        switch (id){
            case 0: return "Administrador";
            case 1: return "Empleado";
            default: return "Desconocido";
        }
    }

    private void btnPrimeroActionPerformed(ActionEvent e){
        usuAct = 0;
        mostrarRegistro();
    }

    private void btnAnteriorActionPerformed(ActionEvent e){
        if(usuAct == 0) return;
        usuAct--;
        mostrarRegistro();
    }

    private void btnSiguienteActionPerformed(ActionEvent e) {
        if(usuAct ==misDatos.getNumeroUsuarios() -1) return;
        usuAct++;
        mostrarRegistro();
    }

    private void btnUltimoActionPerformed(ActionEvent e){
        usuAct = misDatos.getNumeroUsuarios() - 1;
        mostrarRegistro();
    }

    private void btnNuevoActionPerformed(ActionEvent e) {
        habilitarCampos();

        //limpiamos campos
        txtIdUsuario.setText("");
        cmbPerfil.setSelectedIndex(-1);
        txtNombres.setText("");
        txtApellidos.setText("");
        txtClave.setText("");
        txtConfirmacion.setText("");

        //Damos foco al ID Usuario
        txtIdUsuario.setEnabled(true);
        txtIdUsuario.requestFocusInWindow();

        esNuevo = true;
    }

    private void btnModificarActionPerformed(ActionEvent e){
        habilitarCampos();
        cmbPerfil.requestFocusInWindow();
        esNuevo = false;
    }

    private void btnGuardarActionPerformed(ActionEvent e){
        //Realizar validaciones
        if(txtIdUsuario.getText().equals("")){
            JOptionPane.showMessageDialog(this, "Debe ingresar un ID de usuario");
            txtIdUsuario.requestFocusInWindow();
            return;
        }

        if(cmbPerfil.getSelectedIndex()== -1){
            JOptionPane.showMessageDialog(this, "Debe seleccionar perfil para el usuario");
            cmbPerfil.requestFocusInWindow();
            return;
        }

        if(txtNombres.getText().equals("")){
            JOptionPane.showMessageDialog(this, "Debe ingresar un nombre(s) de usuario");
            txtNombres.requestFocusInWindow();
            return;
        }

        if(txtApellidos.getText().equals("")){
            JOptionPane.showMessageDialog(this, "Debe ingresar un apellido(s) de usuario");
            txtApellidos.requestFocusInWindow();
            return;
        }

        String clave = String.valueOf(txtClave.getPassword());
        String confirmacion = String.valueOf(txtConfirmacion.getPassword());

        if (clave.equals("")) {
            JOptionPane.showMessageDialog(this, "Debe ingresar una clave de usuario");
            txtClave.requestFocusInWindow();
            return;
        }

        if (confirmacion.equals("")) {
            JOptionPane.showMessageDialog(this, "Debe ingresar una confirmacion de la clave para el usuario");
            txtConfirmacion.requestFocusInWindow();
            return;
        }

        if (!clave.equals(confirmacion)) {
            JOptionPane.showMessageDialog(this, "La clave y la confirmacion no concuerdan");
            txtClave.setText("");
            txtConfirmacion.setText("");
            txtClave.requestFocusInWindow();
            return;
        }

        int pos = misDatos.posicionUsuario((txtIdUsuario.getText()));
        if (esNuevo && pos != -1){
            JOptionPane.showMessageDialog(this, "Usuario ya existe");
            txtIdUsuario.requestFocusInWindow();
            return;
        }

        Usuario miUsuario = new Usuario(
                txtIdUsuario.getText(),
                txtNombres.getText(),
                txtApellidos.getText(),
                clave,
                cmbPerfil.getSelectedIndex()
        );

        String mensaje = "";
        if (esNuevo){
            mensaje = misDatos.nuevoUsuario(miUsuario);
        }else{
            mensaje = misDatos.modificarUsuario(miUsuario, pos);
        }

        JOptionPane.showMessageDialog(this, mensaje);
        cargarTabla();
        deshabilitarCampos();
    }

    private void btnCancelarActionPerformed(ActionEvent e){
        usuAct = 0;
        mostrarRegistro();
        deshabilitarCampos();
    }

    private void btnBorrarActionPerformed(ActionEvent e){
        int rta = JOptionPane.showConfirmDialog(this, "Esta seguro de borrar el registro?");
        if(rta !=  0) return;

        String msg = misDatos.eliminarUsuario(usuAct);
        JOptionPane.showMessageDialog(this, msg);

        usuAct = 0;
        cargarTabla();
        mostrarRegistro();
    }
    private void btnBuscarActionPerformed(ActionEvent e){
        String idUsuario = JOptionPane.showInputDialog(this, "Ingrese el ID usuario que desea buscar");
        if(idUsuario.equals("")) return;

        int pos = misDatos.posicionUsuario(idUsuario);
        if(pos == -1){
            JOptionPane.showMessageDialog(this, "usuario no existe");
            return;
        }

        usuAct = pos;
        mostrarRegistro();

    }
}
