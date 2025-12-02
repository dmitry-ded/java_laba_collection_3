package org.example;

import java.util.ArrayList;
import java.util.Objects;

public class ArrayListMethods {

    private final ArrayList<Integer> arrayList;
    private final int leftBound;
    private final int rightBound;

    public ArrayListMethods(ArrayList<Integer> arrayList, int leftBound, int rightBound) {
        this.arrayList = arrayList;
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
            arrayList.add(i, value);
        }
        long duration = System.nanoTime() - startTime;
        arrayList.clear();

        return """
              ╭─────────────────────────────────────────╮
              │  ArrayList → Add by index              │
              ╰─────────────────────────────────────────╯
                 Iterations : %,d
                 Time       : %,d ns (%s)
              """.formatted(iterations, duration, formatTime(duration));
    }

    public String testMethodDelete(int iterations) {
        for (int i = 0; i < iterations; i++) {
            int value = leftBound + (int) (Math.random() * (rightBound - leftBound + 1));
            arrayList.add(value);
        }

        long startTime = System.nanoTime();
        for (int i = iterations - 1; i >= 0; i--) {
            arrayList.remove(i);
        }
        long duration = System.nanoTime() - startTime;
        arrayList.clear();

        return """
              ╭─────────────────────────────────────────╮
              │  ArrayList → Remove by index           │
              ╰─────────────────────────────────────────╯
                 Iterations : %,d
                 Time       : %,d ns (%s)
              """.formatted(iterations, duration, formatTime(duration));
    }

    public String testMethodGet(int iterations) {
        for (int i = 0; i < iterations; i++) {
            int value = leftBound + (int) (Math.random() * (rightBound - leftBound + 1));
            arrayList.add(value);
        }

        long startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            arrayList.get(i);
        }
        long duration = System.nanoTime() - startTime;
        arrayList.clear();

        return """
              ╭─────────────────────────────────────────╮
              │  ArrayList → Get by index              │
              ╰─────────────────────────────────────────╯
                 Iterations : %,d
                 Time       : %,d ns (%s)
              """.formatted(iterations, duration, formatTime(duration));
    }

    public ArrayList<Integer> getArrayList() {
        return arrayList;
    }

    public int getRightBound() {
        return rightBound;
    }

    public int getLeftBound() {
        return leftBound;
    }
}