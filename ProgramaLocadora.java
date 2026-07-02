import java.time.LocalDate;

public class ProgramaLocadora {

    public static void main(String[] args) {

        Cliente cliente = new Cliente();
        cliente.setNome("Emily Soares");
        cliente.setCpf("123.456.789-00");
        cliente.setTelefone("99999-9999");
        cliente.setCnh("12345678901");

        Carro carro = new Carro();
        carro.setPlaca("ABC-1234");
        carro.setMarca("Toyota");
        carro.setModelo("Corolla");
        carro.setAno(2024);
        carro.setValorDiaria(250.00);
        carro.setNumeroPortas(4);
        carro.setTipoCombustivel("Flex");

        Aluguel aluguel = new Aluguel();
        aluguel.setVeiculo(carro);
        aluguel.setCliente(cliente);
        aluguel.setDataInicio(LocalDate.now());
        aluguel.setDataFim(aluguel.getDataInicio().plusDays(5));
        aluguel.calcularValorFinal();

        System.out.println("===== LOCADORA DE VEICULOS =====");

        System.out.println("Cliente: " + aluguel.getCliente().getNome());
        System.out.println("CPF: " + aluguel.getCliente().getCpf());
        System.out.println("CNH: " + aluguel.getCliente().getCnh());

        System.out.println();

        System.out.println("Veiculo: " + aluguel.getVeiculo().getMarca() + " " + aluguel.getVeiculo().getModelo());
        System.out.println("Placa: " + aluguel.getVeiculo().getPlaca());

        System.out.println();

        System.out.println("Data de inicio: " + aluguel.getDataInicio());
        System.out.println("Data de fim: " + aluguel.getDataFim());

        System.out.println();

        System.out.println("Valor total: R$ " + aluguel.getValorTotal());
    }
}