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

    public String testMethodAdd(int iterations) {
        long startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            int value = leftBound + (int) (Math.random() * (rightBound - leftBound + 1));
            arrayList.add(i, value);
        }
        long endTime = System.nanoTime();
        arrayList.clear();

        return """
                --------------------------------------------
                ArrayList - ADD by index
                Iterations: %d
                Time: %d ns
                --------------------------------------------
                """.formatted(iterations, (endTime - startTime));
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
        long endTime = System.nanoTime();
        arrayList.clear();

        return """
                --------------------------------------------
                ArrayList - REMOVE by index
                Iterations: %d
                Time: %d ns
                --------------------------------------------
                """.formatted(iterations, (endTime - startTime));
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
        long endTime = System.nanoTime();
        arrayList.clear();

        return """
                --------------------------------------------
                ArrayList - GET by index
                Iterations: %d
                Time: %d ns
                --------------------------------------------
                """.formatted(iterations, (endTime - startTime));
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