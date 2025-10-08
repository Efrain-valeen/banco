import java.util.LinkedList;
import java.util.Queue;

public class ColaTurnos {
    private Queue<Turno> turnos;

    public ColaTurnos() {
        turnos = new LinkedList<>();
    }

    public void agregarTurno(Turno t) {
        turnos.add(t);
    }

    public Turno atenderTurno() {
        return turnos.poll();
    }

    public String mostrarTurnos() {
        if (turnos.isEmpty()) return "No hay turnos en espera.";
        StringBuilder sb = new StringBuilder();
        for (Turno t : turnos) {
            sb.append(t).append("\n");
        }
        return sb.toString();
    }

    public boolean estaVacia() {
        return turnos.isEmpty();
    }
}