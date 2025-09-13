import java.util.LinkedList;
import java.util.Scanner;
import java.util.Stack;

public class GerenciadorClinica {
    private static FilaDeAtendimento filaDeAtendimento = new FilaDeAtendimento();
    private static PilhaHistoricoAtendimentos historicoAtendimentos = new PilhaHistoricoAtendimentos();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;

        do {
            exibirMenu();
            opcao = lerOpcao();

            if (opcao == 1) {
                adicionarPaciente();
            } else if (opcao == 2) {
                atenderPaciente();
            } else if (opcao == 3) {
                filaDeAtendimento.mostrarFila();
            } else if (opcao == 4) {
                historicoAtendimentos.mostrarHistorico();
            } else if (opcao != 5) {
                System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 5);

        System.out.println("Saindo do sistema. Até logo!");
    }

    private static void exibirMenu() {
        System.out.println("===================================================");
        System.out.println("1. Adicionar novo paciente à fila");
        System.out.println("2. Atender próximo paciente");
        System.out.println("3. Exibir fila de atendimento");
        System.out.println("4. Exibir histórico de atendimentos");
        System.out.println("5. Sair");
        System.out.println("===================================================");
    }

    private static int lerOpcao() {
        while (!scanner.hasNextInt()) {
            System.out.println("Entrada inválida. Por favor, insira um número.");
            scanner.next(); // descarta a entrada inválida
        }
        return scanner.nextInt();
    }

    private static void adicionarPaciente() {
        scanner.nextLine(); // Limpa o buffer
        System.out.print("Digite o nome do paciente: ");
        String nome = scanner.nextLine();
        
        System.out.print("Digite a idade do paciente: ");
        int idade = lerIdade();

        System.out.print("Digite o sintoma do paciente: ");
        String sintoma = scanner.nextLine();

        Paciente paciente = new Paciente(nome, idade, sintoma);
        filaDeAtendimento.adicionarPaciente(paciente);
        System.out.println("Paciente adicionado à fila.");
    }

    private static int lerIdade() {
        int idade;
        while (true) {
            if (scanner.hasNextInt()) {
                idade = scanner.nextInt();
                if (idade > 0) {
                    return idade;
                } else {
                    System.out.println("Idade deve ser um número positivo. Tente novamente.");
                }
            } else {
                System.out.println("Entrada inválida. Por favor, insira um número.");
                scanner.next(); // descarta a entrada inválida
            }
        }
    }

    private static void atenderPaciente() {
        if (!filaDeAtendimento.estaVazia()) {
            Paciente pacienteAtendido = filaDeAtendimento.atenderPaciente();
            historicoAtendimentos.adicionarAoHistorico(pacienteAtendido);
            System.out.println("Paciente atendido: " + pacienteAtendido.exibirInfo());
        } else {
            System.out.println("Não há pacientes na fila.");
        }
    }
}