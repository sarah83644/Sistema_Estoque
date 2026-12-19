package modelo;

public class Fornecedores {
    private String nome;

    public Fornecedores(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String novoNome) {
        this.nome = novoNome;
    }
}