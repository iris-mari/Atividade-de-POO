package br.edu.ifpi.Principal;

import br.edu.ifpi.DAO.ClienteDAO;
import br.edu.ifpi.DAO.DatabaseConfig;
import br.edu.ifpi.Model.Cliente;
import java.sql.SQLException;

public class Teste {
    public static void main(String[] args) {
        // 1. Inicializa o banco de dados MySQL e a tabela cliente
        DatabaseConfig.initDatabase();

        ClienteDAO clienteDAO = new ClienteDAO();

        // 2. Cria um novo objeto Cliente (que herda de Pessoa)
        Cliente novoCliente = new Cliente();
        novoCliente.setNome("Maria Silva");
        novoCliente.setCpf("123.456.789-00");
        novoCliente.setTelefone("(86) 99999-8888");
        novoCliente.setCnh("12345678900");

        // 3. Salva o novo cliente no banco de dados MySQL
        try {
            clienteDAO.salvar(novoCliente);
            System.out.println("Cliente " + novoCliente.getNome() + " salvo com sucesso no MySQL!");
        } catch (SQLException e) {
            System.out.println("Aviso/Erro ao salvar cliente: " + e.getMessage());
        }

        // 4. Pesquisa o cliente no banco pelo CPF
        String cpfPesquisa = "123.456.789-00";
        try {
            Cliente clienteEncontrado = clienteDAO.buscarPorCpf(cpfPesquisa);
            if (clienteEncontrado != null) {
                System.out.println("\nCliente Encontrado no Banco por CPF:");
                System.out.println("Nome:     " + clienteEncontrado.getNome());
                System.out.println("CPF:      " + clienteEncontrado.getCpf());
                System.out.println("Telefone: " + clienteEncontrado.getTelefone());
                System.out.println("CNH:      " + clienteEncontrado.getCnh());
            } else {
                System.out.println("Nenhum cliente encontrado com o CPF: " + cpfPesquisa);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao pesquisar por CPF: " + e.getMessage());
        }

    }
}

