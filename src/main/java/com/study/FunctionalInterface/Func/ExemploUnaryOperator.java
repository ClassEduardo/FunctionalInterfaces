package com.study.FunctionalInterface.Func;

import java.util.Scanner;
import java.util.function.UnaryOperator;

public class ExemploUnaryOperator {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        UnaryOperator<Integer> quadrado = n -> n * n;
        UnaryOperator<Integer> somaCinco = n -> n + 5;

        var numero = entrada.nextInt();
        System.out.println("\n");

        System.out.println(quadrado.apply(numero) + " UnaryOperator");
        System.out.println(quadrado.andThen(somaCinco).apply(numero) + " andThen");
        System.out.println(quadrado.compose(somaCinco).apply(numero) + " compose");
    }
}
