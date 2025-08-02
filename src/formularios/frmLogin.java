package formularios;

import clases.Datos;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class frmLogin extends JFrame {
    //Objetos del formulario
    private JLabel lblUsuario;
    private JLabel lblClave;
    private JLabel lblImagen;
    private JTextField txtUsuario;
    private JPasswordField txtClave;
    private JButton btnAceptar;
    private JButton btnCancelar;

    //Atributos
    private Datos misDatos;

    //Metodos
    public void setDatos (Datos datos) {
        misDatos = datos;
    }

    //Constructor
    public frmLogin(){
        //Propiedades del for,mulario
        setTitle("Ingresi al sistema");
        setResizable(false);
        setSize(390,180);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Creamos los iconos
        Icon icoAceptar = new ImageIcon(getClass().getResource("/images/Aceptar2.png"));
        Icon icoCancelar = new ImageIcon(getClass().getResource("/images/Cancelar.png"));
        Icon icoImagen = new ImageIcon(getClass().getResource("/images/Ingreso2.png"));


        //Creamos objetos del formulario
        lblUsuario = new JLabel("Usuario:");
        txtUsuario = new JTextField(10);
        lblClave   = new JLabel("Clave:");
        txtClave   = new JPasswordField(10);
        btnAceptar = new JButton("Aceptar", icoAceptar);
        btnCancelar = new JButton("Cancelar", icoCancelar);
        lblImagen = new JLabel(icoImagen);

        //Definimos propiedades de los objetos
        btnAceptar.setHorizontalTextPosition(SwingConstants.HORIZONTAL);
        btnAceptar.setVerticalTextPosition(SwingConstants.BOTTOM);
        btnAceptar.setToolTipText("Ingreo al sistema");

        btnCancelar.setHorizontalTextPosition(SwingConstants.HORIZONTAL);
        btnCancelar.setVerticalTextPosition(SwingConstants.BOTTOM);
        btnCancelar.setToolTipText("Cancela la operacion y cierra la aplicacion");

        //Adcionamos objetos al formulario
        add(lblUsuario);
        add(txtUsuario);
        add(lblClave);
        add(txtClave);
        add(btnAceptar);
        add(btnCancelar);
        add(lblImagen);

        //Ubicamos objetos en el formulario
        lblUsuario.reshape   (20,20,100,20);
        txtUsuario.reshape   (120, 20, 100, 20);
        lblImagen.reshape    (250, 20, 128, 128);


        lblClave.reshape     (20,45,100,20);
        txtClave.reshape     (120,45,100,20);

        btnAceptar.reshape   (20,75,90,60);
        btnCancelar.reshape  (130,75,90,60);

        //Adicionamos eventos de los botones
        btnAceptar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnAceptarActionPerformed(e);
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnCancelarActionPerformed(e);
            }
        });
    }

    private void btnAceptarActionPerformed(ActionEvent e) {
        Datos misDatos = new Datos();
        if(!misDatos.validarUsuario(txtUsuario.getText(),new String(txtClave.getPassword()))){
            JOptionPane.showMessageDialog(null, "usuario o contrase;a no valida");
            txtUsuario.setText("");
            txtClave.setText("");
            txtUsuario.requestFocusInWindow();
            return;
        }

        frmPrincipal miPrincipal = new frmPrincipal();
        setVisible(false);
        miPrincipal.setDatos(misDatos);
        miPrincipal.setExtendedState(JFrame.MAXIMIZED_BOTH);
        miPrincipal.setVisible(true);
    }

    private void btnCancelarActionPerformed(ActionEvent e) {
        //Terminar las aplicaciones
        System.exit(0);

    }
}
