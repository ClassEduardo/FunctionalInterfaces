package com.study.FunctionalInterface.Func;

import java.util.function.Supplier;

public class ExemploSupplier {
    public static void main(String[] args) {
        Supplier<Double> randomizador = () -> Math.random();

        System.out.println(randomizador.get());
    }
}
