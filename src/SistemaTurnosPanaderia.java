public class SistemaTurnosPanaderia {
    private ListaSimple<ClienteTurno> turnos;
    private int consecutivo;

    public SistemaTurnosPanaderia() {
        turnos = new ListaSimple<>();
        consecutivo = 1;
    }

    public void registrarCliente(String nombre) {
        ClienteTurno cliente = new ClienteTurno(consecutivo, nombre);
        turnos.agregar(cliente);
        consecutivo++;
    }

    public ClienteTurno atenderCliente() {
        return turnos.eliminarPrimero();
    }

    public ClienteTurno verSiguienteCliente() {
        return turnos.verPrimero();
    }

    public String mostrarTurnos() {
        return turnos.mostrar();
    }

    public ClienteTurno buscarTurno(int numero) {
        return turnos.buscar(new ClienteTurno(numero, ""));
    }
}
