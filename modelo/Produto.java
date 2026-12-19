package modelo;
import servicos.CategoriaServico;

public class Produto {
    private int id;
    private String nome;
    private String descricao;
    private double preco;
    private String categoria;
    private Fornecedores fornecedor;
    private int quantidade;

    public Produto(String nome, String descricao, double preco, String categoria, Fornecedores fornecedor) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.categoria = categoria;
        this.fornecedor = fornecedor;
        this.quantidade = 1;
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

    public String getCategoria() {
        return this.categoria;
    }

    public int getQuantidade() {
        return this.quantidade;
    }

    public void setNome(String novoNome) {
        this.nome = novoNome;
    }

    public void setDescricao(String novaDescricao) {
        this.descricao = novaDescricao;
    }

    public void setPreco(double novoPreco) {
        this.preco = novoPreco;
    }

    public void setCategoria(String novaCategoria) {
        CategoriaServico servico = new CategoriaServico();
        if (servico.buscar(novaCategoria).equals("Categoria não encontrada.")){
            servico.cadastrar(novaCategoria);
            this.categoria = novaCategoria;
            return;
        }
        this.categoria = novaCategoria;
    }

    public void setFornecedor(Fornecedores novoFornecedor) {
        this.fornecedor = novoFornecedor;
    }

    public void setQuantidade(int quantidadeNova) {
        this.quantidade = quantidadeNova;
    }
}