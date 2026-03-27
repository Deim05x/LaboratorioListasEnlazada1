public class ListaReproduccionContinua {
    private ListaSimpleCircular<Cancion> canciones;
    private Nodo<Cancion> actual;

    public ListaReproduccionContinua() {
        canciones = new ListaSimpleCircular<>();
        actual = null;
    }

    public void agregarCancion(String nombre) {
        canciones.agregar(new Cancion(nombre));
        if (actual == null) {
            actual = canciones.getPrimero();
        }
    }

    public String mostrarCancionActual() {
        return actual == null ? null : actual.getDato().toString();
    }

    public String siguienteCancion() {
        if (actual == null) {
            return null;
        }
        actual = actual.getSiguienteNodo();
        return actual.getDato().toString();
    }

    public boolean eliminarCancion(String nombre) {
        if (canciones.estaVacia()) {
            return false;
        }

        Cancion objetivo = new Cancion(nombre);
        Nodo<Cancion> nodoEliminar = canciones.buscarNodo(objetivo);

        if (nodoEliminar == null) {
            return false;
        }

        if (canciones.getTamanio() == 1) {
            canciones.eliminar(objetivo);
            actual = null;
            return true;
        }

        if (actual == nodoEliminar) {
            actual = actual.getSiguienteNodo();
        }

        return canciones.eliminar(objetivo);
    }

    public boolean buscarCancion(String nombre) {
        return canciones.buscar(new Cancion(nombre)) != null;
    }

    public String mostrarLista() {
        return canciones.mostrar();
    }
}
