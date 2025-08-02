package formularios;

import clases.Datos;
import clases.DesktopConFondo;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class frmPrincipal extends JFrame {

    //objetos
    private JMenuBar mnbFacturacion;
    private JMenu mnuArchivo;
    private JMenu mnuMovimientos;
    private JMenu mnuAyuda;
    private JMenuItem mnuArchivoClientes;
    private JMenuItem mnuArchivoProductos;
    private JMenuItem mnuArchivoUsuarios;
    private JMenuItem mnuArchivoCambioClave;
    private JMenuItem mnuArchivoCambioUsuario;
    private JSeparator mnuArchivoSeparador1;
    private JSeparator mnuArchivoSeparador2;
    private JMenuItem mnuArchivoSalir;
    private JMenuItem mnuMovimientosNuevaFactura;
    private JMenuItem mnuMovimientosReporteFacturas;
    private JMenuItem mnuAyudaAcercaDe;
    private JMenuItem mnuAyudaAyuda;
    private JDesktopPane dpnEscritorio;

    //Atributos
    private Datos misDatos;

    //Metodos
    public void setDatos (Datos datos) {
        misDatos = datos;
    }

    //Constructor
    public frmPrincipal() {
        //Propiedades del for,mulario
        setTitle("Sistema de Facturacion");
        setResizable(false);
        setSize(700,500);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Creamos los iconos
        Icon icoArchivo = new ImageIcon(getClass().getResource("/images/Archivo.png"));
        Icon icoMovimientos = new ImageIcon(getClass().getResource("/images/Movimientos.png"));
        Icon icoAyuda = new ImageIcon(getClass().getResource("/images/Ayuda.png"));
        Icon icoClientes = new ImageIcon(getClass().getResource("/images/Cliente.png"));
        Icon icoProductos = new ImageIcon(getClass().getResource("/images/Productos.png"));
        Icon icoCambioClave = new ImageIcon(getClass().getResource("/images/CambioClave.png"));
        Icon icoCambioUsuario = new ImageIcon(getClass().getResource("/images/CambiarUsuario.png"));
        Icon icoSalir = new ImageIcon(getClass().getResource("/images/Salir.png"));
        Icon icoNuevaFactura = new ImageIcon(getClass().getResource("/images/Factura.png"));
        Icon icoReporteFacturas = new ImageIcon(getClass().getResource("/images/Reporte.png"));
        Icon icoAcercaDe = new ImageIcon(getClass().getResource("/images/AcercaDE.png"));
        Icon icoAyudaAyuda = new ImageIcon(getClass().getResource("/images/Ayuda2.png"));
        Icon icoUsuarios = new ImageIcon(getClass().getResource("/images/Usuarios.png"));

        //Creacion de objetos
        mnbFacturacion = new JMenuBar();
        mnuArchivo = new JMenu("Archivo");
        mnuMovimientos = new JMenu("Movimientos");
        mnuAyuda = new JMenu("Ayuda");
        mnuArchivoClientes = new JMenuItem("Clientes", icoClientes);
        mnuArchivoProductos = new JMenuItem("Productos", icoProductos);
        mnuArchivoUsuarios = new JMenuItem("Usuarios", icoUsuarios);
        mnuArchivoSeparador1 = new JSeparator();
        mnuArchivoCambioClave = new JMenuItem("Cambio de clave", icoCambioClave);
        mnuArchivoCambioUsuario = new JMenuItem("Cambio de usuario", icoCambioUsuario);
        mnuArchivoSeparador2 = new JSeparator();
        mnuArchivoSalir = new JMenuItem("Salir", icoSalir);
        mnuMovimientosNuevaFactura =new JMenuItem("Nueva Factura", icoNuevaFactura);
        mnuMovimientosReporteFacturas = new JMenuItem("Reporte facturas", icoReporteFacturas);
        mnuAyudaAcercaDe = new JMenuItem("Acerca de", icoAcercaDe);
        mnuAyudaAyuda = new JMenuItem("ayuda", icoAyudaAyuda);
        dpnEscritorio = new DesktopConFondo();

        //imgen al desktop
        ((DesktopConFondo)dpnEscritorio).setImagen("/images/Fondo.jpg");

        //Asignacion de iconos
        mnuArchivo.setIcon(icoArchivo);
        mnuMovimientos.setIcon(icoMovimientos);
        mnuAyuda.setIcon(icoAyuda);
        mnuArchivoClientes.setIcon(icoClientes);
        mnuArchivoProductos.setIcon(icoProductos);
        mnuArchivoCambioClave.setIcon(icoCambioClave);
        mnuArchivoUsuarios.setIcon(icoUsuarios);
        mnuArchivoSalir.setIcon(icoSalir);
        mnuMovimientosNuevaFactura.setIcon(icoNuevaFactura);
        mnuMovimientosReporteFacturas.setIcon(icoReporteFacturas);
        mnuAyudaAcercaDe.setIcon(icoAcercaDe);
        mnuAyudaAyuda.setIcon(icoAyudaAyuda);

        //Armado de menus
        mnuArchivo.add(mnuArchivoClientes);
        mnuArchivo.add(mnuArchivoProductos);
        mnuArchivo.add(mnuArchivoClientes);
        mnuArchivo.add(mnuArchivoUsuarios);
        mnuArchivo.add(mnuArchivoSeparador1);
        mnuArchivo.add(mnuArchivoCambioClave);
        mnuArchivo.add(mnuArchivoCambioUsuario);
        mnuArchivo.add(mnuArchivoSeparador2);
        mnuArchivo.add(mnuArchivoSalir);
        mnbFacturacion.add(mnuArchivo);

        mnuMovimientos.add(mnuMovimientosNuevaFactura);
        mnuMovimientos.add(mnuMovimientosReporteFacturas);
        mnbFacturacion.add(mnuMovimientos);

        mnuAyuda.add(mnuAyudaAcercaDe);
        mnuAyuda.add(mnuAyudaAyuda);
        mnbFacturacion.add(mnuAyuda);

        //Mas propiedades del formulario
        setJMenuBar(mnbFacturacion);
        setContentPane(dpnEscritorio);

        //Eventos de los menus
        mnuArchivoClientes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mnuArchivoClientesActionPerformed (e);
            }
        });

        mnuArchivoProductos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mnuArchivoProductosActionPerformed (e);
            }
        });

        mnuArchivoUsuarios.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mnuArchivoUsuariosActionPerformed (e);
            }
        });

        mnuArchivoCambioClave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mnuArchivoCambioClaveActionPerformed (e);
            }
        });

        mnuArchivoCambioUsuario.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mnuArchivoCambioUsuarioActionPerformed (e);
            }
        });

        mnuArchivoSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mnuArchivoSalirActionPerformed (e);
            }
        });

        mnuMovimientosNuevaFactura.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mnuMovimientosNuevaFacturaActionPerformed (e);
            }
        });

        mnuMovimientosReporteFacturas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mnuMovimientosReporteFacturasActionPerformed (e);
            }
        });

        mnuAyudaAcercaDe.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mnuAyudaAcercaDeActionPerformed (e);
            }
        });

        mnuAyudaAyuda.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mnuAyudaAyudaActionPerformed (e);
            }
        });
    }

    private void mnuArchivoClientesActionPerformed (ActionEvent e) {
        frmClientes misClientes = new frmClientes();
        dpnEscritorio.add(misClientes);
        misClientes.setDatos(misDatos);
        misClientes.show();
    }

    private void mnuArchivoProductosActionPerformed (ActionEvent e) {
        frmProductos misProductos = new frmProductos();
        dpnEscritorio.add(misProductos);
        misProductos.show();
    }

    private void mnuArchivoUsuariosActionPerformed(ActionEvent e) {
        frmUsuarios misUsuarios = new frmUsuarios();
        dpnEscritorio.add(misUsuarios);
        misUsuarios.setDatos(misDatos);
        misUsuarios.show();
    }

    private void mnuArchivoCambioClaveActionPerformed (ActionEvent e) {

    }

    private void mnuArchivoCambioUsuarioActionPerformed (ActionEvent e) {

    }

    private void mnuArchivoSalirActionPerformed (ActionEvent e) {
        //Termina la aplicacion
        System.exit(0);
    }

    private void mnuMovimientosNuevaFacturaActionPerformed (ActionEvent e) {

    }

    private void mnuMovimientosReporteFacturasActionPerformed (ActionEvent e) {

    }

    private void mnuAyudaAcercaDeActionPerformed (ActionEvent e) {

    }

    private void mnuAyudaAyudaActionPerformed (ActionEvent e) {

    }


}
