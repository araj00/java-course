package com.ok.javacourse.predicate;

import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        Predicate<Integer> greaterThan10 = x -> x > 10;
        System.out.println(greaterThan10.test(11));

        Predicate<String> startsWithA = x -> x.toLowerCase().charAt(0) == 'a';
        System.out.println(startsWithA.negate().test("aman"));

        Predicate<Object> predicate = Predicate.isEqual("hello");
        System.out.println(predicate.test("Hello"));
    }
}
