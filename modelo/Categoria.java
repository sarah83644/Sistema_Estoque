package modelo;

import java.util.ArrayList;

public class Categorias {
    private ArrayList<String> categorias = new ArrayList<String>(nome);

    public Categorias() {
        this.categorias.add("Alimentos");
        this.categorias.add("Bebidas");
        this.categorias.add("Limpeza");
    }

    public ArrayList<String> getCategorias() {
        return this.categorias;
    }
}