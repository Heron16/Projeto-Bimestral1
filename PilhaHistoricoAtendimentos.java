import java.util.Stack;

public class PilhaHistoricoAtendimentos {
    private Stack<Paciente> historico;

    public PilhaHistoricoAtendimentos() {
        historico = new Stack<>();
    }

    public void adicionarAoHistorico(Paciente p) {
        historico.push(p);
    }

    public Paciente verUltimoAtendido() {
        if (!historico.isEmpty()) {
            return historico.peek();
        }
        return null; // Retorna null se a pilha estiver vazia
    }

    public void mostrarHistorico() {
        System.out.println("Histórico de Atendimentos:");
        for (int i = historico.size() - 1; i >= 0; i--) {
            System.out.println(historico.get(i).exibirInfo());
        }
    }
}