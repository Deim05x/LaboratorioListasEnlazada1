import java.util.Scanner;

public class App {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        SistemaTurnosPanaderia panaderia = new SistemaTurnosPanaderia();
        HistorialNavegacion historial = new HistorialNavegacion();
        ListaReproduccionContinua lista = new ListaReproduccionContinua();
        JuegoTurnos juego = new JuegoTurnos();

        boolean salir = false;

        while (!salir) {
            mostrarMenuPrincipal();
            int opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    ejecutarMenuPanaderia(panaderia);
                    break;
                case 2:
                    ejecutarMenuHistorial(historial);
                    break;
                case 3:
                    ejecutarMenuMusica(lista);
                    break;
                case 4:
                    ejecutarMenuJuego(juego);
                    break;
                case 0:
                    salir = true;
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opcion invalida. Intente de nuevo.");
                    break;
            }
        }

        SCANNER.close();
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("\n=== MENU PRINCIPAL ===");
        System.out.println("1. Sistema de turnos de panaderia");
        System.out.println("2. Historial de navegacion");
        System.out.println("3. Lista de reproduccion continua");
        System.out.println("4. Juego por turnos");
        System.out.println("0. Salir");
    }

    private static void ejecutarMenuPanaderia(SistemaTurnosPanaderia panaderia) {
        boolean volver = false;

        while (!volver) {
            System.out.println("\n=== PANADERIA ===");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Atender cliente");
            System.out.println("3. Ver siguiente cliente");
            System.out.println("4. Buscar turno");
            System.out.println("5. Mostrar turnos");
            System.out.println("0. Volver");

            int opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    String nombre = leerTexto("Nombre del cliente: ");
                    panaderia.registrarCliente(nombre);
                    System.out.println("Cliente registrado correctamente.");
                    break;
                case 2:
                    ClienteTurno atendido = panaderia.atenderCliente();
                    System.out.println(atendido == null ? "No hay clientes en espera." : "Cliente atendido: " + atendido);
                    break;
                case 3:
                    ClienteTurno siguiente = panaderia.verSiguienteCliente();
                    System.out.println(siguiente == null ? "No hay clientes en espera." : "Siguiente cliente: " + siguiente);
                    break;
                case 4:
                    int turno = leerEntero("Numero de turno: ");
                    ClienteTurno encontrado = panaderia.buscarTurno(turno);
                    System.out.println(encontrado == null ? "Turno no encontrado." : "Turno encontrado: " + encontrado);
                    break;
                case 5:
                    System.out.println("Turnos actuales: " + panaderia.mostrarTurnos());
                    break;
                case 0:
                    volver = true;
                    break;
                default:
                    System.out.println("Opcion invalida. Intente de nuevo.");
                    break;
            }
        }
    }

    private static void ejecutarMenuHistorial(HistorialNavegacion historial) {
        boolean volver = false;

        while (!volver) {
            System.out.println("\n=== HISTORIAL DE NAVEGACION ===");
            System.out.println("1. Visitar pagina");
            System.out.println("2. Retroceder");
            System.out.println("3. Avanzar");
            System.out.println("4. Mostrar pagina actual");
            System.out.println("5. Buscar pagina");
            System.out.println("6. Mostrar historial");
            System.out.println("0. Volver");

            int opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    String url = leerTexto("URL de la pagina: ");
                    historial.visitarPagina(url);
                    System.out.println("Pagina registrada en el historial.");
                    break;
                case 2:
                    String paginaAnterior = historial.retroceder();
                    System.out.println(paginaAnterior == null ? "No es posible retroceder." : "Pagina actual: " + paginaAnterior);
                    break;
                case 3:
                    String paginaSiguiente = historial.avanzar();
                    System.out.println(paginaSiguiente == null ? "No es posible avanzar." : "Pagina actual: " + paginaSiguiente);
                    break;
                case 4:
                    String actual = historial.mostrarPaginaActual();
                    System.out.println(actual == null ? "No hay pagina actual." : "Pagina actual: " + actual);
                    break;
                case 5:
                    String paginaBuscada = leerTexto("URL a buscar: ");
                    System.out.println(historial.buscarPagina(paginaBuscada) ? "La pagina existe en el historial." : "La pagina no existe en el historial.");
                    break;
                case 6:
                    System.out.println("Historial: " + historial.mostrarHistorial());
                    break;
                case 0:
                    volver = true;
                    break;
                default:
                    System.out.println("Opcion invalida. Intente de nuevo.");
                    break;
            }
        }
    }

    private static void ejecutarMenuMusica(ListaReproduccionContinua lista) {
        boolean volver = false;

        while (!volver) {
            System.out.println("\n=== LISTA DE REPRODUCCION ===");
            System.out.println("1. Agregar cancion");
            System.out.println("2. Mostrar cancion actual");
            System.out.println("3. Reproducir siguiente cancion");
            System.out.println("4. Eliminar cancion");
            System.out.println("5. Buscar cancion");
            System.out.println("6. Mostrar lista");
            System.out.println("0. Volver");

            int opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    String cancion = leerTexto("Nombre de la cancion: ");
                    lista.agregarCancion(cancion);
                    System.out.println("Cancion agregada correctamente.");
                    break;
                case 2:
                    String actual = lista.mostrarCancionActual();
                    System.out.println(actual == null ? "No hay canciones en la lista." : "Cancion actual: " + actual);
                    break;
                case 3:
                    String siguiente = lista.siguienteCancion();
                    System.out.println(siguiente == null ? "No hay canciones en la lista." : "Reproduciendo: " + siguiente);
                    break;
                case 4:
                    String eliminar = leerTexto("Nombre de la cancion a eliminar: ");
                    System.out.println(lista.eliminarCancion(eliminar) ? "Cancion eliminada." : "La cancion no existe.");
                    break;
                case 5:
                    String buscar = leerTexto("Nombre de la cancion a buscar: ");
                    System.out.println(lista.buscarCancion(buscar) ? "La cancion existe en la lista." : "La cancion no existe en la lista.");
                    break;
                case 6:
                    System.out.println("Lista actual: " + lista.mostrarLista());
                    break;
                case 0:
                    volver = true;
                    break;
                default:
                    System.out.println("Opcion invalida. Intente de nuevo.");
                    break;
            }
        }
    }

    private static void ejecutarMenuJuego(JuegoTurnos juego) {
        boolean volver = false;

        while (!volver) {
            System.out.println("\n=== JUEGO POR TURNOS ===");
            System.out.println("1. Agregar jugador");
            System.out.println("2. Ver jugador actual");
            System.out.println("3. Pasar al siguiente turno");
            System.out.println("4. Volver al turno anterior");
            System.out.println("5. Ver siguiente jugador");
            System.out.println("6. Ver jugador anterior");
            System.out.println("7. Expulsar jugador");
            System.out.println("8. Buscar jugador");
            System.out.println("9. Mostrar jugadores");
            System.out.println("0. Volver");

            int opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    String jugador = leerTexto("Nombre del jugador: ");
                    juego.agregarJugador(jugador);
                    System.out.println("Jugador agregado correctamente.");
                    break;
                case 2:
                    String actual = juego.jugadorActual();
                    System.out.println(actual == null ? "No hay jugadores registrados." : "Jugador actual: " + actual);
                    break;
                case 3:
                    String siguiente = juego.siguienteTurno();
                    System.out.println(siguiente == null ? "No hay jugadores registrados." : "Turno actual: " + siguiente);
                    break;
                case 4:
                    String anterior = juego.turnoAnterior();
                    System.out.println(anterior == null ? "No hay jugadores registrados." : "Turno actual: " + anterior);
                    break;
                case 5:
                    String verSiguiente = juego.verSiguiente();
                    System.out.println(verSiguiente == null ? "No hay jugadores registrados." : "Siguiente jugador: " + verSiguiente);
                    break;
                case 6:
                    String verAnterior = juego.verAnterior();
                    System.out.println(verAnterior == null ? "No hay jugadores registrados." : "Jugador anterior: " + verAnterior);
                    break;
                case 7:
                    String expulsado = leerTexto("Nombre del jugador a expulsar: ");
                    System.out.println(juego.expulsarJugador(expulsado) ? "Jugador expulsado." : "El jugador no existe.");
                    break;
                case 8:
                    String buscado = leerTexto("Nombre del jugador a buscar: ");
                    System.out.println(juego.buscarJugador(buscado) ? "El jugador existe en la partida." : "El jugador no existe en la partida.");
                    break;
                case 9:
                    System.out.println("Jugadores: " + juego.mostrarJugadores());
                    break;
                case 0:
                    volver = true;
                    break;
                default:
                    System.out.println("Opcion invalida. Intente de nuevo.");
                    break;
            }
        }
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = SCANNER.nextLine().trim();

            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero valido.");
            }
        }
    }

    private static String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = SCANNER.nextLine().trim();

            if (!entrada.isEmpty()) {
                return entrada;
            }

            System.out.println("La entrada no puede estar vacia.");
        }
    }
}
