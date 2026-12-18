package servicos;

import java.util.ArrayList;
import modelo.Categoria.Categorias;

public class CategoriaServico {
    private ArrayList<String> categorias;

    public CategoriaServico() {
        this.categorias = Categorias().getCategorias();
    }

    public void cadastrar(String nome) {
        this.categorias.add(nome);
    }

    public void alterar(String antigoNome, String novoNome) {
        for (int i=0; i < this.categorias.size(); i++) {
            if (this.categorias.get(i).equals(antigoNome)) {
                this.categorias.remove(this.categorias.get(i));
                this.categorias.add(novoNome);
                return;
            }
        }
    }

    public void listar() {
        int id = 1;
        for (int i=0; i < this.categorias.size(); i++) {
            System.out.println(id + " - " + this.categorias.get(i));
            id++;
        }
    }

    public void excluir(String nome) {
        for (int i=0; i < this.categorias.size(); i++) {
            if (this.categorias.get(i).equals(nome)) {
                this.categorias.remove(this.categorias.get(i));
                return;
            }
        }
    }

    public String buscar(String nome) {
        for (String cat : this.categorias) {
            if (cat.equals(nome)) {
                return cat;
            }
        }
        return "Categoria não encontrada.";
    }
}