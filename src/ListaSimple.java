public class ListaSimple<T> {
    private Nodo<T> primero;
    private Nodo<T> ultimo;
    private int tamanio;

    public boolean estaVacia() {
        return primero == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void agregar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);

        if (estaVacia()) {
            primero = nuevo;
            ultimo = nuevo;
        } else {
            ultimo.setSiguienteNodo(nuevo);
            ultimo = nuevo;
        }
        tamanio++;
    }

    public T eliminarPrimero() {
        if (estaVacia()) {
            return null;
        }

        T dato = primero.getDato();
        primero = primero.getSiguienteNodo();
        tamanio--;

        if (primero == null) {
            ultimo = null;
        }

        return dato;
    }

    public boolean eliminar(T dato) {
        if (estaVacia()) {
            return false;
        }

        if (primero.getDato().equals(dato)) {
            eliminarPrimero();
            return true;
        }

        Nodo<T> anterior = primero;
        Nodo<T> actual = primero.getSiguienteNodo();

        while (actual != null) {
            if (actual.getDato().equals(dato)) {
                anterior.setSiguienteNodo(actual.getSiguienteNodo());
                if (actual == ultimo) {
                    ultimo = anterior;
                }
                tamanio--;
                return true;
            }
            anterior = actual;
            actual = actual.getSiguienteNodo();
        }

        return false;
    }

    public T buscar(T dato) {
        Nodo<T> actual = primero;

        while (actual != null) {
            if (actual.getDato().equals(dato)) {
                return actual.getDato();
            }
            actual = actual.getSiguienteNodo();
        }

        return null;
    }

    public T verPrimero() {
        return estaVacia() ? null : primero.getDato();
    }

    public String mostrar() {
        if (estaVacia()) {
            return "Lista vacía";
        }

        StringBuilder sb = new StringBuilder();
        Nodo<T> actual = primero;

        while (actual != null) {
            sb.append(actual.getDato());
            if (actual.getSiguienteNodo() != null) {
                sb.append(" -> ");
            }
            actual = actual.getSiguienteNodo();
        }

        return sb.toString();
    }
}
