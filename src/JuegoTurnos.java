public class JuegoTurnos {
    private ListaDobleCircular<Jugador> jugadores;
    private NodoDoble<Jugador> actual;

    public JuegoTurnos() {
        jugadores = new ListaDobleCircular<>();
        actual = null;
    }

    public void agregarJugador(String nombre) {
        jugadores.agregar(new Jugador(nombre));
        if (actual == null) {
            actual = jugadores.getPrimero();
        }
    }

    public String jugadorActual() {
        return actual == null ? null : actual.getDato().toString();
    }

    public String siguienteTurno() {
        if (actual == null) {
            return null;
        }
        actual = actual.getSiguienteNodo();
        return actual.getDato().toString();
    }

    public String turnoAnterior() {
        if (actual == null) {
            return null;
        }
        actual = actual.getAnteriorNodo();
        return actual.getDato().toString();
    }

    public String verAnterior() {
        if (actual == null) {
            return null;
        }
        return actual.getAnteriorNodo().getDato().toString();
    }

    public String verSiguiente() {
        if (actual == null) {
            return null;
        }
        return actual.getSiguienteNodo().getDato().toString();
    }

    public boolean expulsarJugador(String nombre) {
        if (jugadores.estaVacia()) {
            return false;
        }

        Jugador objetivo = new Jugador(nombre);
        NodoDoble<Jugador> nodoEliminar = jugadores.buscarNodo(objetivo);

        if (nodoEliminar == null) {
            return false;
        }

        if (jugadores.getTamanio() == 1) {
            jugadores.eliminar(objetivo);
            actual = null;
            return true;
        }

        if (actual == nodoEliminar) {
            actual = actual.getSiguienteNodo();
        }

        return jugadores.eliminar(objetivo);
    }

    public boolean buscarJugador(String nombre) {
        return jugadores.buscar(new Jugador(nombre)) != null;
    }

    public String mostrarJugadores() {
        return jugadores.mostrar();
    }
}
