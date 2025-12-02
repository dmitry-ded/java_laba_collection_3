package org.example;

import java.util.ArrayList;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {

        var linkedList = new LinkedList<Integer>();
        var timeTestLinked = new LinkedListMethods(linkedList, 0, 10000);  // Теперь правильно!
        System.out.println(timeTestLinked.testMethodAdd(1000));
        System.out.println(timeTestLinked.testMethodGet(1000));
        System.out.println(timeTestLinked.testMethodDelete(1000));

        var arrayList = new ArrayList<Integer>();
        var timeTestArray = new ArrayListMethods(arrayList, 0, 10000);     // Теперь правильно!
        System.out.println(timeTestArray.testMethodAdd(1000));
        System.out.println(timeTestArray.testMethodGet(1000));
        System.out.println(timeTestArray.testMethodDelete(1000));
    }
}