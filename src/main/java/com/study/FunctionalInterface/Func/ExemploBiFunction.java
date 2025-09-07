package com.study.FunctionalInterface.Func;

import java.util.function.BiFunction;

public class ExemploBiFunction {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("Eduardo");

        // Recebe um obj e um double e retorna uma string
        BiFunction<Aluno, Double, String> adicionaNota = (a, b) -> {
            a.setNota(b);
            return "Aluno " + a.nome + " recebeu a nota " + a.nota;
        };

        System.out.println(adicionaNota.apply(aluno, 8.5));
    }
}
