package com.study.FunctionalInterface.Func;

import java.util.Scanner;
import java.util.function.Function;

public class ExemploFunction {
    public static void main(String[] args) {
        Function<String, Integer> tamanho = s -> s.length();
        Function<Integer, String> maiorQue5 = n -> n > 5 ? "Maior" : "Menor";
        
        System.out.println(tamanho.apply("cinco"));
        System.out.println(maiorQue5.apply(4));
        
        System.out.println(tamanho.andThen(maiorQue5).apply("quatorze"));
        
        System.out.println("\n");
        Scanner entrada = new Scanner(System.in);
        var numero = entrada.nextInt();

        Function<Integer, Integer> somaDez = n -> n + 10;
        Function<Integer, Integer> duplica = n -> n * 2;

        // "compose" executa somaDez primeiro e depois o duplica
        Function<Integer, Integer> duplicaESoma = duplica.compose(somaDez);
        // "andThen" executa duplica e depois somaDez
        Function<Integer, Integer> somaEduplica = duplica.andThen(somaDez);

        System.out.println(duplicaESoma.apply(numero));
        System.out.println(somaEduplica.apply(numero));
    }
}
