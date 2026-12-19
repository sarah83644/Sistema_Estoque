package modelo;
import java.util.ArrayList;

public class Estoque {
    private ArrayList<Produto> produtos;
    private ArrayList<Fornecedores> fornecedores;
    private ArrayList<Movimentacoes> historico;
    private int limiteMaximo;
    private int limiteMinimo;
    private int limiteAtual;

    public Estoque(int limiteMaximo, int limiteMinimo) {
        this.produtos = new ArrayList<Produto>();
        this.fornecedores = new ArrayList<Fornecedores>();
        this.historico = new ArrayList<Movimentacoes>();
        this.limiteMaximo = limiteMaximo;
        this.limiteMinimo = limiteMinimo;
        this.limiteAtual = 0;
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

    public int getLimiteAtual() {
        return this.limiteAtual;
    }

    public void setProdutos(ArrayList<Produto> produtos) {
        this.produtos = produtos;
    }

    public void setFornecedores(ArrayList<Fornecedores> fornecedores) {
        this.fornecedores = fornecedores;
    }

    public void setHistorico(ArrayList<Movimentacoes> historico) {
        this.historico = historico;
    }

    public void setLimiteMaximo(int limiteMaximo) {
        this.limiteMaximo = limiteMaximo;
    }

    public void setLimiteMinimo(int limiteMinimo) {
        this.limiteMinimo = limiteMinimo;
    }

    public void setLimiteAtual(int limiteAtual) {
        this.limiteAtual = limiteAtual;
    }
}