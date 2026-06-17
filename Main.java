import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Paciente> pacientes = new ArrayList<>();

        ArrayList<Aplicacao> aplicacoes = new ArrayList<>();

        int opcao;

        do {

            System.out.println("\n===== SISTEMA DE VACINAÇÃO =====");
            System.out.println("1 - Cadastrar paciente");
            System.out.println("2 - Listar pacientes salvos recentemente");
            System.out.println("3 - Salvar pacientes no banco");
            System.out.println("4 - Consultar pacientes do banco");
            System.out.println("5 - Registrar aplicação de vacina");
            System.out.println("6 - Consultar aplicações");
            System.out.println("0 - Sair");

            System.out.print("\nEscolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:

                    System.out.println("\n=== CADASTRO DE PACIENTE ===");

                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Idade: ");
                    int idade = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Endereço: ");
                    String endereco = sc.nextLine();

                    System.out.print("Telefone: ");
                    String telefone = sc.nextLine();

                    System.out.print("Região: ");
                    String regiao = sc.nextLine();

                    System.out.print("Escolaridade: ");
                    String escolaridade = sc.nextLine();

                    Paciente paciente = new Paciente(
                            nome,
                            idade,
                            endereco,
                            telefone,
                            regiao,
                            escolaridade
                    );

                    pacientes.add(paciente);

                    System.out.println("\nPaciente adicionado na lista!");

                    break;

                case 2:

                    System.out.println("\n=== PACIENTES NA MEMÓRIA ===");

                    if (pacientes.isEmpty()) {

                        System.out.println("Nenhum paciente cadastrado.");

                    } else {

                        for (Paciente p : pacientes) {

                            System.out.println("----------------------");
                            System.out.println("Nome: " + p.getNome());
                            System.out.println("Idade: " + p.getIdade());
                            System.out.println("Endereço: " + p.getEndereco());
                            System.out.println("Telefone: " + p.getTelefone());
                            System.out.println("Região: " + p.getRegiao());
                            System.out.println("Escolaridade: " + p.getEscolaridade());
                        }
                    }

                    break;

                case 3:

                    if (pacientes.isEmpty()) {

                        System.out.println("\nNão há pacientes para salvar.");

                    } else {

                        for (Paciente p : pacientes) {

                            PacienteDAO.inserir(p);
                        }

                        System.out.println(
                                "\nPacientes salvos no banco com sucesso!"
                        );

                        pacientes.clear();
                    }

                    break;

                case 4:

                    PacienteDAO.listar();

                    break;

                case 5:

                    System.out.println("\n=== REGISTRAR VACINA ===");

                    System.out.print("ID do paciente: ");
                    int idPaciente = sc.nextInt();

                    System.out.println("\nVacinas disponíveis:");
                    System.out.println("Id: 1 - COVID-19 (Pfizer)");
                    System.out.println("Id: 2 - Influenza (Butantan)");

                    System.out.print("\nEscolha o ID da vacina: ");
                    int idVacina = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Data da aplicação (AAAA-MM-DD): ");
                    String dataAplicacao = sc.nextLine();

                    System.out.print("Dose: ");
                    int dose = sc.nextInt();

                    Aplicacao aplicacao = new Aplicacao(
                            idPaciente,
                            idVacina,
                            dataAplicacao,
                            dose
                    );

                    AplicacaoDAO.inserir(aplicacao);

                    break;

                case 6:

                    AplicacaoDAO.listar();

                    break;

                case 0:

                    System.out.println("\nEncerrando sistema...");
                    break;

                default:

                    System.out.println("\nOpção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}