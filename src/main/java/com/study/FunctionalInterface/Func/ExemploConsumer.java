package com.study.FunctionalInterface.Func;

import java.util.function.Consumer;

public class ExemploConsumer {
    public static void main(String[] args) {
        Integer nota = 10;
        
        Consumer<Integer> imprime = n -> System.out.println("Nota " + n); 
    
        imprime.accept(nota);
    }
}
