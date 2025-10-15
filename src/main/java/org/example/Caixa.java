package org.example;

import java.util.ArrayList;
import java.util.List;

class Caixa implements ProdutoComponente {
    private String nomeDaCaixa;
    private List<ProdutoComponente> produtosDentroDaCaixa = new ArrayList<>();

    public Caixa(String nomeDaCaixa) {
        this.nomeDaCaixa = nomeDaCaixa;
    }

    public void adicionar(ProdutoComponente produto) {
        this.produtosDentroDaCaixa.add(produto);
    }

    public void remover(ProdutoComponente produto) {
        this.produtosDentroDaCaixa.remove(produto);
    }

    @Override
    public double getPreco() {
        System.out.println("Calculando preço da caixa: " + this.nomeDaCaixa);
        double precoTotal = 0;
        for (ProdutoComponente produto : produtosDentroDaCaixa) {
            precoTotal += produto.getPreco();
        }
        System.out.println(">> Subtotal da caixa '" + this.nomeDaCaixa + "': R$ " + precoTotal);
        return precoTotal;
    }
}