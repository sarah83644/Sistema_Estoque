package modelo;
import java.util.ArrayList;

public class Estoque {
    private ArrayList<Produto> produtos;
    private ArrayList<Fornecedores> fornecedores;
    private ArrayList<Movimentacoes> historico;
    private int limiteMaximo;
    private int limiteMinimo;

    public Estoque(int limiteMaximo, int limiteMinimo) {
        this.produtos = new ArrayList<Produto>();
        this.fornecedores = new ArrayList<Fornecedores>();
        this.historico = new ArrayList<Movimentacoes>();
        this.limiteMaximo = limiteMaximo;
        this.limiteMinimo = limiteMinimo;
    }

    public ArrayList<Produto> getProdutos() {
        return this.produtos;
    }

    public ArrayList<Fornecedores> getFornecedores() {
        return this.fornecedores;
    }

    public ArrayList<Movimentacoes> getHistorico() {
        return this.historico;
    }

    public int getLimiteMaximo() {
        return this.limiteMaximo;
    }

    public int getLimiteMinimo() {
        return this.limiteMinimo;
    }
}