package org.example;
import java.util.ArrayList;
import java.util.List;

public class SistemasDeVendas {
    public static void main(String[] args) {
        ProdutoComponente martelo = new Produto("Martelo", 50.00);
        ProdutoComponente telefone = new Produto("Telefone", 1200.00);
        ProdutoComponente fonesDeOuvido = new Produto("Fones de Ouvido", 150.00);
        ProdutoComponente carregador = new Produto("Carregador", 80.00);

        Caixa caixaDeEletronicos = new Caixa("Kit Eletrônicos");
        caixaDeEletronicos.adicionar(telefone);
        caixaDeEletronicos.adicionar(fonesDeOuvido);
        caixaDeEletronicos.adicionar(carregador);

        Caixa pedidoComplexo = new Caixa("Pedido Principal");
        pedidoComplexo.adicionar(martelo);
        pedidoComplexo.adicionar(caixaDeEletronicos);

        System.out.println("-------------------------------------------------");
        System.out.println("Calculando o preço total do Pedido Complexo...");
        double precoFinal = pedidoComplexo.getPreco();
        System.out.println("-------------------------------------------------");


        System.out.println("PREÇO FINAL DO PEDIDO: R$ " + precoFinal);
        }
}