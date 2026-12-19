package servicos;
import modelo.*;

public class EstoqueServico {
    private Estoque estoque;

    public EstoqueServico(Estoque estoque) {
        this.estoque = estoque;
    }

    public void adicionarProduto(Produto produto) {
        String categoriaBusca = new CategoriaServico().buscar(produto.getCategoria());
        if (categoriaBusca.equals("Categoria não encontrada.")) {
            System.out.println("Categoria não existente.");
            return;
        }
        if (this.estoque.getLimiteAtual() == this.estoque.getLimiteMaximo()) {
            System.out.println("Aviso: Estoque está no seu limite máximo permitido. Impossível adicionar produto!");
            return;
        }
        this.estoque.getProdutos().add(produto);
        this.estoque.setLimiteAtual(this.estoque.getLimiteAtual() + 1);
    }

    public void listarProdutos() {
        int id = 1;
        for (int i=0; i < this.estoque.getProdutos().size(); i++) {
            System.out.println(id + " - " + this.estoque.getProdutos().get(i).getNome() + "\n");
            id++;
        }
    }

    public void listarProdutosSemEstoque() {
        int id = 1;
        for (int i=0; i < this.estoque.getProdutos().size(); i++) {
            if (this.estoque.getProdutos().get(i).getQuantidade() == 0) {
                System.out.println("Produtos sem estoque:\n" + id + " - " + this.estoque.getProdutos().get(i).getNome() + "\n");
                id++;
            }
        }
    }

    // gambiarra pra o front
    public void buscarProduto(String nome) {
        for (int i=0; i < this.estoque.getProdutos().size(); i++) {
            if (this.estoque.getProdutos().get(i).getNome().equals(nome)) {
                System.out.println("Produto encontrado: " + this.estoque.getProdutos().get(i).getNome());
                return;
            }
        }
        System.out.println("Produto não encontrado");
    }

    public Produto buscarProdutoBackend(String nome) {
        for (int i=0; i < this.estoque.getProdutos().size(); i++) {
            if (this.estoque.getProdutos().get(i).getNome().equals(nome)) {
                Produto produto = this.estoque.getProdutos().get(i);
                return produto;
            }
        }
        return null;
    }

    public void alterarProduto(String antigoNome, String novoNome, double novoPreco, String descricaoNova, String categoriaNova, Fornecedores fornecedorNovo, int quantidade) {
        Produto produto = buscarProdutoBackend(antigoNome);
        if (produto == null) {
            System.out.println("Produto não encontrado");
            return;
        }
        produto.setNome(novoNome);
        produto.setDescricao(descricaoNova);
        produto.setPreco(novoPreco);
        produto.setCategoria(categoriaNova);
        produto.setFornecedor(fornecedorNovo);
        produto.setQuantidade(quantidade);
    }

    public void excluirProduto(String nome) {
        Produto produto = buscarProdutoBackend(nome);
        if (produto == null) {
            System.out.println("Produto não encontrado");
            return;
        }
        this.estoque.getProdutos().remove(produto);
    }

    public void registrarEntrada(String nome, int quantidade) {
        Produto produto = buscarProdutoBackend(nome);
        if (produto != null) {
            int qtdAntiga = produto.getQuantidade();
            int quantidadeNova = qtdAntiga + quantidade;
            produto.setQuantidade(quantidadeNova);
            System.out.println("Entrada registrada! Quantidade antiga: " + qtdAntiga + " | " + "Quantidade atual: " + quantidadeNova);
            return;
        }
        System.out.println("Produto não encontrado");
    }

    public void registrarSaida(String nome, int quantidadeSaidas) {
        Produto produto = buscarProdutoBackend(nome);
        if (produto != null) {
            int qtdAntiga = produto.getQuantidade();
            if (quantidadeSaidas > qtdAntiga) {
                System.out.println("Estoque desse produto insuficiente. Não é possível retirar essa quantidade");
                return;
            }
            int quantidadeNova = qtdAntiga - quantidadeSaidas;
            produto.setQuantidade(quantidadeNova);
            System.out.println("Entrada registrada! Quantidade antiga: " + qtdAntiga + " | " + "Quantidade atual: " + quantidadeNova);
            return;
        }
        System.out.println("Produto não encontrado");
    }

    public void adicionarFornecedor(Fornecedores fornecedor) {
        this.estoque.getFornecedores().add(fornecedor);
    }

    public void adicionarMovimentacao(Movimentacoes movimentacao) {
        this.estoque.getHistorico().add(movimentacao);
    }

    public void consultarMovimentacao(String nome) {
        Produto produto = buscarProdutoBackend(nome);
        if (produto == null) {
            System.out.println("Produto não encontrado");
            return;
        }
        for (int i=0; i < this.estoque.getHistorico().size(); i++) {
            Movimentacoes mov = this.estoque.getHistorico().get(i);
            String nomeProduto = mov.getProduto().getNome();
            if (nomeProduto.equals(produto.getNome())) {
                System.out.println("Produto: " + mov.getProduto().getNome() + "\nTipo: " + mov.getTipo() + "\nQuantidade: " + mov.getQuantidade() + "\nData: " + mov.getData() + "\n");
            }
        }
    }

    // penso que o sistema vai chamar isso sempre que o estoque estiver abaixo do limite mínimo. põe dentro do while True no front e fodasse
    public void dispararAviso() {
        if (this.estoque.getLimiteAtual() < this.estoque.getLimiteMinimo()) {
            System.out.println("Aviso: Estoque abaixo do limite mínimo permitido. Se você tiver acabado de iniciar esse estoque, ignore o aviso. Senão, fique atento.");
        }
        if (this.estoque.getLimiteAtual() == this.estoque.getLimiteMaximo()) {
            System.out.println("Aviso: Estoque está no limite máximo permitido.");
        }
    }
}