package com.study.FunctionalInterface.Func;

import java.util.Comparator;
import java.util.function.BinaryOperator;

public class ExemploBinaryOperator {
    public static void main(String[] args) {
        BinaryOperator<Integer> areaRetangulo = (a, b) -> a * b;
        System.out.println(areaRetangulo.apply(5, 6));

        BinaryOperator<Integer> menor = BinaryOperator.minBy(Comparator.naturalOrder());
        System.out.println(menor.apply(10, 20)); 

        BinaryOperator<Integer> maior = BinaryOperator.maxBy(Comparator.naturalOrder());
        System.out.println(maior.apply(10, 20)); 
    }
}
