public class ProgramaConta {
    public static void main(String[] args) {

        ContaCorrente cc = new ContaCorrente();
        cc.setNumero(12345);
        cc.setTitular("Maria");
        cc.depositar(1000.0);
        cc.setLimite(500);

        if (cc.sacar(1500)) {
            System.out.println("Saque realizado com sucesso na conta corrente.");
        } else {
            System.out.println("Saldo insuficiente.");
        }

        ContaPoupanca cp = new ContaPoupanca();
        cp.setNumero(54321);
        cp.setTitular("João");
        cp.depositar(2000.0);
        cp.setRendimento(0.05);

        if (cp.sacar(2100)) {
            System.out.println("Saque realizado com sucesso na conta poupança.");
        } else {
            System.out.println("Saldo insuficiente.");
        }

        // Imprimir dados da conta corrente
        System.out.println("\nConta Corrente");
        System.out.println("Número: " + cc.getNumero());
        System.out.println("Titular: " + cc.getTitular());
        System.out.println("Saldo: " + cc.getSaldo());

        // Imprimir dados da conta poupança
        System.out.println("\nConta Poupança");
        System.out.println("Número: " + cp.getNumero());
        System.out.println("Titular: " + cp.getTitular());
        System.out.println("Saldo: " + cp.getSaldo());

        // Diretor
        Diretor diretor = new Diretor();
        diretor.setNome("Carlos");
        diretor.setIdade(45);
        diretor.setCpf("111.111.111-11");
        diretor.setSenha(1234);

        // Gerente
        Gerente gerente = new Gerente();
        gerente.setNome("Ana");
        gerente.setIdade(38);
        gerente.setCpf("222.222.222-22");
        gerente.setSenha(5678);

        // Cliente
        Cliente cliente = new Cliente();
        cliente.setNome("João");
        cliente.setIdade(25);
        cliente.setCpf("333.333.333-33");
        cliente.setSenha(9999);

        // Testes de autenticação
        System.out.println("\n=== Teste de Autenticação ===");
        System.out.println("Diretor autenticado? " + diretor.autenticar(1234));
        System.out.println("Gerente autenticado? " + gerente.autenticar(5678));
        System.out.println("Cliente autenticado? " + cliente.autenticar(9999));
    }
}