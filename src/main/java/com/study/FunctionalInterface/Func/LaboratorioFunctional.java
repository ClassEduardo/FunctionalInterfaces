package com.study.FunctionalInterface.Func;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

class Produto {
    String nome;
    double preco;

    Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public String toString() {
        return nome + " -> R$" + preco;
    }

    String getPreco() {
        return String.format("R$%.2f", preco);
    }
}

public class LaboratorioFunctional {
    public static void main(String[] args) {
        List<Produto> produtos = Arrays.asList(
                new Produto("Notebook", 5499.99),
                new Produto("Mouse", 299.99),
                new Produto("teclado", 556.99),
                new Produto("WebCam", 179.89),
                new Produto("Headset", 625.99));

        Predicate<Produto> caro = p -> p.preco > 400;

        Function<Produto, String> formatar = p -> " Produto: " + p.nome + " custa R$" + p.preco;

        Consumer<String> imprimir = p -> System.out.println("   " + p);

        Supplier<Produto> criarGratis = () -> new Produto("Brinde", 0.0);

        UnaryOperator<Double> aplicarDesconto = p -> p * 0.9;

        BiFunction<Produto, Double, String> aplicarDescontoExtra = (produto, desconto) -> {
            produto.preco = produto.preco - desconto;
            return produto.getPreco();
        };

        BinaryOperator<Produto> maisCaro = (p1, p2) -> p1.preco >= p2.preco ? p1 : p2;

        System.out.println("----Produtos caros----");
        produtos.stream()
                .filter(caro)
                .map(formatar)
                .forEach(imprimir);

        System.out.println("\n");

        System.out.println("----Produto gerado pelo supplier----");
        System.out.println("    " + criarGratis.get());

        System.out.println("\n");

        System.out.println("----Aplicar desconto com UnaryOperator----");
        Produto produtoDesconto = produtos.get(0);
        System.out.println("    Antes " + produtoDesconto.preco);
        Double novoValor = aplicarDesconto.apply(produtoDesconto.preco);
        produtoDesconto.preco = novoValor;
        System.out.printf("    Desconto aplicado, R$%.2f", produtoDesconto.preco);

        System.out.println("\n");
        
        System.out.println("----Calcular desconto extra com BiFunction----");
        System.out.println("    Preco final com desconto extra: " + aplicarDescontoExtra.apply(produtoDesconto, 2.0));
        
        System.out.println("\n");

        System.out.println("----Produto mais caro com BinaryOperator");
        Produto max = produtos.stream().reduce(maisCaro).get();
        System.out.println("    Mais caro " + max);
    }
}
