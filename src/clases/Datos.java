package clases;

import java.util.Date;

public class Datos {

    private int maxUsu = 50;
    private Usuario misUsuarios[] = new Usuario[maxUsu];
    private int conUsu = 0;

    private int maxCli = 100;
    private Cliente misClientes[] = new Cliente[maxCli];
    private int conCli = 0;


    public Datos(){
        cargarUsuarios();
        cargarClientes();
    }

    public boolean validarUsuario(String usuario, String clave){
        if(usuario.equalsIgnoreCase("zulu") && clave.equals("123"))
            return true;
        else
            return false;
    }

    private void cargarUsuarios() {
        Usuario miUsuario;

        miUsuario = new Usuario("zulu", "Juan","zulunga","123",0);
        misUsuarios [conUsu] = miUsuario;
        conUsu++;

        miUsuario = new Usuario("Ledys", "Ledys","Bedoya","123",1);
        misUsuarios [conUsu] = miUsuario;
        conUsu++;

        miUsuario = new Usuario("pepe", "Pedro","Infante","123",1);
        misUsuarios [conUsu] = miUsuario;
        conUsu++;

    }

    private void cargarClientes() {
        Cliente miCliente;

        miCliente = new Cliente("1010", 0,"Barak","Obama","Calle 45 #34 56", "233 5676", 0, new Date(1974, 12, 3), new Date(2013, 2, 3));
        misClientes [conCli] = miCliente;
        conCli++;

        miCliente = new Cliente("2020", 1,"Carlos","Gardel","Carrera 54 #23 45", "433 5676", 0, new Date(1974, 12, 3), new Date(2013, 2, 3));
        misClientes [conCli] = miCliente;
        conCli++;

        miCliente = new Cliente("3030", 2,"Piedad","Cordoba","Diagonal 74B #59 65", "533 5676", 1, new Date(1974, 12, 3), new Date(2013, 2, 3));
        misClientes [conCli] = miCliente;
        conCli++;

        miCliente = new Cliente("4040", 3,"Jaime","Isaza","Calle 55 #34 56", "633 5676", 2, new Date(1974, 12, 3), new Date(2013, 2, 3));
        misClientes [conCli] = miCliente;
        conCli++;

        miCliente = new Cliente("5050", 4,"Natelie","Portman","Circular 45 #34 56", "733 5676", 3, new Date(1974, 12, 3), new Date(2013, 2, 3));
        misClientes [conCli] = miCliente;
        conCli++;

        miCliente = new Cliente("6060", 5,"Sandra","Bulloc","Transversal 45 #34 56", "833 5676", 0, new Date(1974, 12, 3), new Date(2013, 2, 3));
        misClientes [conCli] = miCliente;
        conCli++;

    }

    public int getNumeroUsuarios(){
        return conUsu;
    }

    public int getNumeroClientes(){
        return conCli;
    }

    public Usuario[] getUsuarios(){
        return misUsuarios;
    }

    public Cliente[] getClientes(){
        return misClientes;
    }

    //Busca la posicion del usuario en el arreglo de usuarios
    //si lo encuentra devuelve la posicion
    //si no lo encuentra devuelve -1
    public  int posicionUsuario(String idUsuario) {
        for(int i = 0; i < conUsu; i++){
            if(misUsuarios[i].getIdUsuario().equals(idUsuario)) return i;
        }
        return -1;
    }

    public  int posicionCliente(String idCliente) {
        for(int i = 0; i < conCli; i++){
            if(misClientes[i].getIdCliente().equals(idCliente)) return i;
        }
        return -1;
    }

    public String nuevoUsuario(Usuario miUsuario){
        if(conUsu == maxUsu){
            return "se ha alcanzado  el numero maximo de usuarios";
        }

        misUsuarios[conUsu] = miUsuario;
        conUsu++;
        return "Usuario agreagado agregado correctamente";
    }

    public String nuevoCliente(Cliente miUCliente){
        if(conCli == maxUsu){
            return "se ha alcanzado  el numero maximo de usuarios";
        }

        misClientes[conCli] = miUCliente;
        conCli++;
        return "Cliente agregado correctamente";
    }

    public String modificarUsuario(Usuario miUsuario, int pos){
        misUsuarios[pos].setIdUsuario(miUsuario.getIdUsuario());
        misUsuarios[pos].setNombres(miUsuario.getNombres());
        misUsuarios[pos].setApellidos(miUsuario.getApellidos());
        misUsuarios[pos].setClave(miUsuario.getClave());
        misUsuarios[pos].setPerfil(miUsuario.getPerfil());
        return "Usuario modificado correctamente";
    }

    public String modificarClientes(Cliente miCliente, int pos){
        misClientes[pos].setIdCliente(miCliente.getIdCliente());
        misClientes[pos].setTipoId(miCliente.getTipoId());
        misClientes[pos].setNombres(miCliente.getNombres());
        misClientes[pos].setApellidos(miCliente.getApellidos());
        misClientes[pos].setDireccion(miCliente.getDireccion());
        misClientes[pos].setTelefono(miCliente.getTelefono());
        misClientes[pos].setCiudad(miCliente.getCiudad());
        misClientes[pos].setFechaNacimiento(miCliente.getFechaNacimiento());
        misClientes[pos].setFechaIngreso(miCliente.getFechaIngreso());
        return "Cliente modificado correctamente";
    }

    public String eliminarUsuario (int pos) {
        for (int i = pos; i < conUsu - 1; i++){
            misUsuarios[i] = misUsuarios[i + 1];
        }
        conUsu--;
        return "Usuario eliminado correctamente";
    }

    public String eliminarCliente (int pos) {
        for (int i = pos; i < conCli - 1; i++) {
            misClientes[i] = misClientes[i + 1];
        }
        conCli--;
        return "Cliente eliminado correctamente";
    }
}
