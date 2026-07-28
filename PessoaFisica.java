public class PessoaFisica extends Pessoa {
    private String cpf;
    private char sexo;

    public PessoaFisica(String nome, String dataNasc, String cpf, char sexo) {
        super(nome, dataNasc);
        this.cpf = cpf;
        this.sexo = sexo;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }
}

