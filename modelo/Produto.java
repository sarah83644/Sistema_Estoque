package modelo;

public class Produto {
    private int id;
    private String nome;
    private String descricao;
    private double preco;
    private Categoria categoria;
    private Fornecedores fornecedor;

    public Produto(String nome, String descricao, double preco, Categoria categoria, Fornecedores fornecedor) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.categoria = categoria;
        this.fornecedor = fornecedor;
    }

    public int getId() {
        return this.id;
    }

    public String getNome() {
        return this.nome;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public Categoria getCategoria() {
        return this.categoria;
    }

    public void setNome(String novoNome) {
        this.nome = novoNome;
    }

    public void setDescricao(String novaDescricao) {
        this.descricao = novaDescricao;
    }
}