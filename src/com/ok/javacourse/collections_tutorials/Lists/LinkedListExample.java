package com.ok.javacourse.collections_tutorials.Lists;

import java.util.Arrays;
import java.util.LinkedList;

public class LinkedListExample {
    public static void main(String[] args) {
        LinkedList<Integer> linkedList = new LinkedList<>();

        linkedList.add(1);
        linkedList.add(2);
        linkedList.add(3);
        linkedList.add(4);
        linkedList.add(5);
        linkedList.add(4,13);
        linkedList.removeFirst();
        linkedList.removeLast();

        linkedList.addLast(1);
        linkedList.addFirst(9);

        boolean isRemoved = linkedList.removeFirstOccurrence(9);

        linkedList.removeIf(x -> x % 2 == 0);

        System.out.println(isRemoved);


        System.out.println(linkedList);

        LinkedList<String> animals = new LinkedList<>(Arrays.asList("Dog", "Elephant", "Cat"));
        LinkedList<String> toRemoveAnimals = new LinkedList<>(Arrays.asList("Cat","Lion"));

        animals.removeAll(toRemoveAnimals);

        System.out.println(animals);
    }
}
