public class HistorialNavegacion {
    private ListaDoble<String> historial;
    private int indiceActual;

    public HistorialNavegacion() {
        historial = new ListaDoble<>();
        indiceActual = -1;
    }

    public void visitarPagina(String url) {
        while (historial.getTamanio() - 1 > indiceActual) {
            historial.eliminarUltimo();
        }

        historial.agregar(url);
        indiceActual = historial.getTamanio() - 1;
    }

    public String retroceder() {
        if (indiceActual > 0) {
            indiceActual--;
            return historial.obtener(indiceActual);
        }
        return null;
    }

    public String avanzar() {
        if (indiceActual < historial.getTamanio() - 1) {
            indiceActual++;
            return historial.obtener(indiceActual);
        }
        return null;
    }

    public String mostrarPaginaActual() {
        if (indiceActual == -1) {
            return null;
        }
        return historial.obtener(indiceActual);
    }

    public String mostrarHistorial() {
        if (historial.estaVacia()) {
            return "Historial vacío";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < historial.getTamanio(); i++) {
            if (i == indiceActual) {
                sb.append("[").append(historial.obtener(i)).append("]");
            } else {
                sb.append(historial.obtener(i));
            }

            if (i < historial.getTamanio() - 1) {
                sb.append(" <-> ");
            }
        }
        return sb.toString();
    }

    public boolean buscarPagina(String url) {
        return historial.buscar(url) != null;
    }
}
