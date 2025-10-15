package org.example;
import java.util.ArrayList;
import java.util.List;

class Produto implements ProdutoComponente {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public double getPreco() {
        System.out.println("Calculando preço do produto: " + this.nome + " - R$ " + this.preco);
        return this.preco;
    }
}