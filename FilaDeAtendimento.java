import java.util.LinkedList;

public class FilaDeAtendimento {
    private LinkedList<Paciente> fila;

    public FilaDeAtendimento() {
        fila = new LinkedList<>();
    }

    public void adicionarPaciente(Paciente p) {
        fila.addLast(p);
    }

    public Paciente atenderPaciente() {
        if (!estaVazia()) {
            return fila.removeFirst();
        }
        return null; // Retorna null se a fila estiver vazia
    }

    public boolean estaVazia() {
        return fila.isEmpty();
    }

    public void mostrarFila() {
        for (Paciente paciente : fila) {
            System.out.println(paciente.exibirInfo());
        }
    }
}