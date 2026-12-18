package servicos;
import modelo.Produto;

public class EstoqueServico {
    private Estoque estoque;

    public EstoqueServico(Estoque estoque) {
        this.estoque = estoque;
    }

    public void adicionarProduto(Produto produto) {
        this.estoque.getProdutos().add(produto);
    }
}