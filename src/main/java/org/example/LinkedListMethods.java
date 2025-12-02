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
    private String formatTime(long nanos) {
        if (nanos < 1_000) return nanos + " ns";
        if (nanos < 1_000_000) return String.format("%.2f µs", nanos / 1_000.0);
        if (nanos < 1_000_000_000) return String.format("%.2f ms", nanos / 1_000_000.0);
        return String.format("%.3f s", nanos / 1_000_000_000.0);
    }

    public String testMethodAdd(int iterations) {
        long startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            int value = leftBound + (int) (Math.random() * (rightBound - leftBound + 1));
            linkedList.add(i, value);
        }
        long duration = System.nanoTime() - startTime;
        linkedList.clear();

        return """
              ╭─────────────────────────────────────────╮
              │  LinkedList → Add by index             │
              ╰─────────────────────────────────────────╯
                 Iterations : %,d
                 Time       : %,d ns (%s)
              """.formatted(iterations, duration, formatTime(duration));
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
        long duration = System.nanoTime() - startTime;
        linkedList.clear();

        return """
              ╭─────────────────────────────────────────╮
              │  LinkedList → Remove by index          │
              ╰─────────────────────────────────────────╯
                 Iterations : %,d
                 Time       : %,d ns (%s)
              """.formatted(iterations, duration, formatTime(duration));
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
        long duration = System.nanoTime() - startTime;
        linkedList.clear();

        return """
              ╭─────────────────────────────────────────╮
              │  LinkedList → Get by index             │
              ╰─────────────────────────────────────────╯
                 Iterations : %,d
                 Time       : %,d ns (%s)
              """.formatted(iterations, duration, formatTime(duration));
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