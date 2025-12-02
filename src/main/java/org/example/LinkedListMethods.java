package org.example;

import java.util.LinkedList;
import java.util.Objects;

public class LinkedListMethods {

    private final LinkedList<Integer> linkedList;
    private final int leftBound;
    private final int rightBound;

    public LinkedListMethods(LinkedList<Integer> linkedList, Integer leftBound, Integer rightBound) {
        this.linkedList = linkedList;
        this.leftBound = Objects.requireNonNullElse(leftBound, 0);
        this.rightBound = Objects.requireNonNullElse(rightBound, 1000);
    }

    public String testMethodAdd(int iterations) {
        long startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            int value = leftBound + (int) (Math.random() * (rightBound - leftBound + 1));
            linkedList.add(i, value);
        }
        long endTime = System.nanoTime();
        linkedList.clear();

        return """
                --------------------------------------------
                LinkedList - ADD by index
                Iterations: %d
                Time: %d ns
                --------------------------------------------
                """.formatted(iterations, (endTime - startTime));
    }

    public String testMethodDelete(int iterations) {
        for (int i = 0; i < iterations; i++) {
            int value = leftBound + (int) (Math.random() * (rightBound - leftBound + 1));
            linkedList.add(value);
        }

        long startTime = System.nanoTime();
        for (int i = iterations - 1; i >= 0; i--) {
            linkedList.remove(i);
        }
        long endTime = System.nanoTime();
        linkedList.clear();

        return """
                --------------------------------------------
                LinkedList - REMOVE by index
                Iterations: %d
                Time: %d ns
                --------------------------------------------
                """.formatted(iterations, (endTime - startTime));
    }

    public String testMethodGet(int iterations) {
        for (int i = 0; i < iterations; i++) {
            int value = leftBound + (int) (Math.random() * (rightBound - leftBound + 1));
            linkedList.add(value);
        }

        long startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            linkedList.get(i);
        }
        long endTime = System.nanoTime();
        linkedList.clear();

        return """
                --------------------------------------------
                LinkedList - GET by index
                Iterations: %d
                Time: %d ns
                --------------------------------------------
                """.formatted(iterations, (endTime - startTime));
    }

    public int getRightBound() {
        return rightBound;
    }

    public int getLeftBound() {
        return leftBound;
    }

    public LinkedList<Integer> getLinkedList() {
        return linkedList;
    }
}