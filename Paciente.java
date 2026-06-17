public class Paciente {

    private String nome;
    private int idade;
    private String endereco;
    private String telefone;
    private String regiao;
    private String escolaridade;

    public Paciente(String nome,
                    int idade,
                    String endereco,
                    String telefone,
                    String regiao,
                    String escolaridade) {

        this.nome = nome;
        this.idade = idade;
        this.endereco = endereco;
        this.telefone = telefone;
        this.regiao = regiao;
        this.escolaridade = escolaridade;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getRegiao() {
        return regiao;
    }

    public String getEscolaridade() {
        return escolaridade;
    }
}
