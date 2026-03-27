public class ClienteTurno {
    private int numeroTurno;
    private String nombre;

    public ClienteTurno(int numeroTurno, String nombre) {
        this.numeroTurno = numeroTurno;
        this.nombre = nombre;
    }

    public int getNumeroTurno() {
        return numeroTurno;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return "T" + numeroTurno + "-" + nombre;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof ClienteTurno)) return false;
        ClienteTurno otro = (ClienteTurno) obj;
        return this.numeroTurno == otro.numeroTurno;
    }
}
