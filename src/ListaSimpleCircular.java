public class ListaSimpleCircular<T> {
    private Nodo<T> primero;
    private Nodo<T> ultimo;
    private int tamanio;

    public boolean estaVacia() {
        return primero == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    public Nodo<T> getPrimero() {
        return primero;
    }

    public void agregar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);

        if (estaVacia()) {
            primero = nuevo;
            ultimo = nuevo;
            nuevo.setSiguienteNodo(nuevo);
        } else {
            nuevo.setSiguienteNodo(primero);
            ultimo.setSiguienteNodo(nuevo);
            ultimo = nuevo;
        }
        tamanio++;
    }

    public Nodo<T> buscarNodo(T dato) {
        if (estaVacia()) {
            return null;
        }

        Nodo<T> actual = primero;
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
        Nodo<T> nodo = buscarNodo(dato);
        return nodo == null ? null : nodo.getDato();
    }

    public boolean eliminar(T dato) {
        if (estaVacia()) {
            return false;
        }

        Nodo<T> actual = primero;
        Nodo<T> anterior = ultimo;
        int contador = 0;

        while (contador < tamanio) {
            if (actual.getDato().equals(dato)) {
                if (tamanio == 1) {
                    primero = null;
                    ultimo = null;
                } else {
                    anterior.setSiguienteNodo(actual.getSiguienteNodo());
                    if (actual == primero) {
                        primero = actual.getSiguienteNodo();
                    }
                    if (actual == ultimo) {
                        ultimo = anterior;
                    }
                }
                tamanio--;
                return true;
            }
            anterior = actual;
            actual = actual.getSiguienteNodo();
            contador++;
        }

        return false;
    }

    public String mostrar() {
        if (estaVacia()) {
            return "Lista vacía";
        }

        StringBuilder sb = new StringBuilder();
        Nodo<T> actual = primero;
        int contador = 0;

        while (contador < tamanio) {
            sb.append(actual.getDato());
            if (contador < tamanio - 1) {
                sb.append(" -> ");
            }
            actual = actual.getSiguienteNodo();
            contador++;
        }

        sb.append(" -> (vuelve al inicio)");
        return sb.toString();
    }
}
