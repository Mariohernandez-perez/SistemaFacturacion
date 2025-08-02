package clases;

import formularios.frmLogin;

public class Principal {
    public static void main(String[] args) {
        Datos misDatos = new Datos();
        frmLogin miLogin = new frmLogin();
        miLogin.setDatos(misDatos);
        miLogin.setLocationRelativeTo(null);
        miLogin.setVisible(true);
    }
}
