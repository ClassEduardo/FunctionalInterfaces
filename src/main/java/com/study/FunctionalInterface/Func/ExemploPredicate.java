package com.study.FunctionalInterface.Func;

import java.util.function.Predicate;

public class ExemploPredicate {
    public static void main(String[] args) {
        Predicate<Integer> maiorQue10 = n -> n >= 10;
        Predicate<Integer> ePar = n -> n % 2 == 0;
        Predicate<Integer> igualA10 = Predicate.isEqual(10);
        
        System.out.println(maiorQue10.test(9));
        System.out.println(maiorQue10.and(ePar).test(12));
        System.out.println(maiorQue10.and(ePar).negate().test(12));
        System.out.println(maiorQue10.or(ePar).test(8));
        System.out.println(igualA10.test(10));
    }
}
