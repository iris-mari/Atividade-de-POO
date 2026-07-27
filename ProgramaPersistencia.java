import java.util.Scanner;

public class ProgramaPersistencia {

    public static void main(String[] args) {

        // Inicializa o banco de dados e a tabela
        ConexaoBanco.criarBancoETabela();

        ClienteDAO clienteDAO = new ClienteDAO();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println();
            System.out.println("===== SISTEMA DE CLIENTES =====");
            System.out.println("1 - Cadastrar Cliente");
            System.out.println("2 - Pesquisar Cliente por CPF");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1:
                    cadastrarCliente(scanner, clienteDAO);
                    break;
                case 2:
                    pesquisarCliente(scanner, clienteDAO);
                    break;
                case 0:
                    System.out.println("Encerrando o sistema. Ate logo!");
                    break;
                default:
                    System.out.println("Opcao invalida. Tente novamente.");
            }

        } while (opcao != 0);

        scanner.close();
    }

    private static void cadastrarCliente(Scanner scanner, ClienteDAO clienteDAO) {
        Cliente cliente = new Cliente();

        System.out.println();
        System.out.println("----- Cadastro de Cliente -----");

        System.out.print("Nome: ");
        cliente.setNome(scanner.nextLine());

        System.out.print("CPF: ");
        cliente.setCpf(scanner.nextLine());

        System.out.print("Telefone: ");
        cliente.setTelefone(scanner.nextLine());

        System.out.print("CNH: ");
        cliente.setCnh(scanner.nextLine());

        clienteDAO.salvar(cliente);
    }

    private static void pesquisarCliente(Scanner scanner, ClienteDAO clienteDAO) {
        System.out.println();
        System.out.println("----- Pesquisa por CPF -----");

        System.out.print("Digite o CPF: ");
        String cpf = scanner.nextLine();

        Cliente cliente = clienteDAO.pesquisarPorCpf(cpf);

        if (cliente != null) {
            System.out.println();
            System.out.println("===== Cliente Encontrado =====");
            System.out.println("Nome: " + cliente.getNome());
            System.out.println("CPF: " + cliente.getCpf());
            System.out.println("Telefone: " + cliente.getTelefone());
            System.out.println("CNH: " + cliente.getCnh());
        } else {
            System.out.println("Nenhum cliente encontrado com o CPF: " + cpf);
        }
    }
}
