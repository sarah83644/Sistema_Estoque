package modelo;
import modelo.enums.TipoEnum;
import java.time.LocalDateTime;

public class Movimentacoes {
    private int id;
    private Produto produto;
    private TipoEnum tipo;
    private int quantidade;
    private LocalDateTime data;

    public Movimentacoes(Produto produto, TipoEnum tipo, int quantidade) {
        this.produto = produto;
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.data = LocalDateTime.now();
    }

    public Produto getProduto() {
        return this.produto;
    }

    public TipoEnum getTipo() {
        return this.tipo;
    }

    public int getQuantidade() {
        return this.quantidade;
    }

    public LocalDateTime getData() {
        return this.data;
    }
}