public class ListaDoble<T> {
    private NodoDoble<T> primero;
    private NodoDoble<T> ultimo;
    private int tamanio;

    public boolean estaVacia() {
        return primero == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void agregar(T dato) {
        NodoDoble<T> nuevo = new NodoDoble<>(dato);

        if (estaVacia()) {
            primero = nuevo;
            ultimo = nuevo;
        } else {
            ultimo.setSiguienteNodo(nuevo);
            nuevo.setAnteriorNodo(ultimo);
            ultimo = nuevo;
        }
        tamanio++;
    }

    public T eliminarUltimo() {
        if (estaVacia()) {
            return null;
        }

        T dato = ultimo.getDato();

        if (primero == ultimo) {
            primero = null;
            ultimo = null;
        } else {
            ultimo = ultimo.getAnteriorNodo();
            ultimo.setSiguienteNodo(null);
        }

        tamanio--;
        return dato;
    }

    public boolean eliminar(T dato) {
        if (estaVacia()) {
            return false;
        }

        NodoDoble<T> actual = primero;

        while (actual != null) {
            if (actual.getDato().equals(dato)) {
                NodoDoble<T> anterior = actual.getAnteriorNodo();
                NodoDoble<T> siguiente = actual.getSiguienteNodo();

                if (anterior == null) {
                    primero = siguiente;
                } else {
                    anterior.setSiguienteNodo(siguiente);
                }

                if (siguiente == null) {
                    ultimo = anterior;
                } else {
                    siguiente.setAnteriorNodo(anterior);
                }

                tamanio--;
                return true;
            }
            actual = actual.getSiguienteNodo();
        }

        return false;
    }

    public T buscar(T dato) {
        NodoDoble<T> actual = primero;

        while (actual != null) {
            if (actual.getDato().equals(dato)) {
                return actual.getDato();
            }
            actual = actual.getSiguienteNodo();
        }

        return null;
    }

    public T obtener(int indice) {
        if (indice < 0 || indice >= tamanio) {
            return null;
        }

        NodoDoble<T> actual = primero;
        int contador = 0;

        while (contador < indice) {
            actual = actual.getSiguienteNodo();
            contador++;
        }

        return actual.getDato();
    }

    public String mostrar() {
        if (estaVacia()) {
            return "Lista vacía";
        }

        StringBuilder sb = new StringBuilder();
        NodoDoble<T> actual = primero;

        while (actual != null) {
            sb.append(actual.getDato());
            if (actual.getSiguienteNodo() != null) {
                sb.append(" <-> ");
            }
            actual = actual.getSiguienteNodo();
        }

        return sb.toString();
    }
}
