package edu.psu.se411;

import java.util.Arrays;
import java.util.List;

public class App {

    public static void main(String[] args) {

        String[] names = {"Reema", "Hammad", "Sara"};

        PrintableList<String> stringList = new PrintableList<>(names);

        stringList.printItems();

        Integer[] numbers = {10, 20, 30};

        PrintableList<Integer> integerList = new PrintableList<>(numbers);

        integerList.printItems();

        NumberBox<Integer> integerBox = new NumberBox<>();

        integerBox.setItem(100);

        System.out.println("Integer item: " + integerBox.getItem());
        System.out.println("Integer sum: " + integerBox.sum(10, 20));

        NumberBox<Double> doubleBox = new NumberBox<>();

        doubleBox.setItem(10.5);

        System.out.println("Double item: " + doubleBox.getItem());
        System.out.println("Double sum: " + doubleBox.sum(10.5, 20.5));

        List<String> words = Arrays.asList("Java", "Generics", "SE411");

        System.out.println("String list:");
        printList(words);

        List<Integer> values = Arrays.asList(10, 20, 30);

        System.out.println("Integer list:");
        printList(values);

        System.out.println("Sum of numbers: " + sumNumbers(values));
    }

    public static void printList(List<?> list) {
        for (Object item : list) {
            System.out.println(item);
        }
    }

    public static double sumNumbers(List<? extends Number> list) {
        double sum = 0;

        for (Number number : list) {
            sum += number.doubleValue();
        }

        return sum;
    }
}