package ru.otus.java.hw.hw_10;

public class Main {
    public static void main(String[] args) {
        Box<Apple> apples = Box.applesBox();
        apples.add(new Apple());
        apples.add(new Apple());
        apples.add(new Apple());

        Box<Orange> oranges = Box.orangesBox();
        oranges.add(new Orange());

        Box<Fruit> mixed = Box.mixedBox();
        mixed.add(new Apple());
        mixed.add(new Orange());

        System.out.println("apples: " + apples);
        System.out.println("oranges: " + oranges);
        System.out.println("mixed: " + mixed);

        System.out.println("apples vs oranges equal weight? " + apples.compare(oranges));
        System.out.println("apples vs mixed equal weight? " + apples.compare(mixed));

        apples.transferTo(mixed);
        System.out.println("after apples -> mixed:");
        System.out.println("apples: " + apples);
        System.out.println("mixed: " + mixed);

        oranges.transferTo(mixed);
        System.out.println("after oranges -> mixed:");
        System.out.println("oranges: " + oranges);
        System.out.println("mixed: " + mixed);
    }
}
