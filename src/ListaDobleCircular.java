public class ListaDobleCircular<T> {
    private NodoDoble<T> primero;
    private NodoDoble<T> ultimo;
    private int tamanio;

    public boolean estaVacia() {
        return primero == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    public NodoDoble<T> getPrimero() {
        return primero;
    }

    public void agregar(T dato) {
        NodoDoble<T> nuevo = new NodoDoble<>(dato);

        if (estaVacia()) {
            primero = nuevo;
            ultimo = nuevo;
            nuevo.setSiguienteNodo(nuevo);
            nuevo.setAnteriorNodo(nuevo);
        } else {
            nuevo.setAnteriorNodo(ultimo);
            nuevo.setSiguienteNodo(primero);
            ultimo.setSiguienteNodo(nuevo);
            primero.setAnteriorNodo(nuevo);
            ultimo = nuevo;
        }
        tamanio++;
    }

    public NodoDoble<T> buscarNodo(T dato) {
        if (estaVacia()) {
            return null;
        }

        NodoDoble<T> actual = primero;
        int contador = 0;

        while (contador < tamanio) {
            if (actual.getDato().equals(dato)) {
                return actual;
            }
            actual = actual.getSiguienteNodo();
            contador++;
        }

        return null;
    }

    public T buscar(T dato) {
        NodoDoble<T> nodo = buscarNodo(dato);
        return nodo == null ? null : nodo.getDato();
    }

    public boolean eliminar(T dato) {
        NodoDoble<T> actual = buscarNodo(dato);

        if (actual == null) {
            return false;
        }

        if (tamanio == 1) {
            primero = null;
            ultimo = null;
        } else {
            NodoDoble<T> anterior = actual.getAnteriorNodo();
            NodoDoble<T> siguiente = actual.getSiguienteNodo();

            anterior.setSiguienteNodo(siguiente);
            siguiente.setAnteriorNodo(anterior);

            if (actual == primero) {
                primero = siguiente;
            }
            if (actual == ultimo) {
                ultimo = anterior;
            }
        }

        tamanio--;
        return true;
    }

    public String mostrar() {
        if (estaVacia()) {
            return "Lista vacía";
        }

        StringBuilder sb = new StringBuilder();
        NodoDoble<T> actual = primero;
        int contador = 0;

        while (contador < tamanio) {
            sb.append(actual.getDato());
            if (contador < tamanio - 1) {
                sb.append(" <-> ");
            }
            actual = actual.getSiguienteNodo();
            contador++;
        }

        sb.append(" <-> (ciclo)");
        return sb.toString();
    }
}
