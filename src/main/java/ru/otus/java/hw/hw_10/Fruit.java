package ru.otus.java.hw.hw_10;

public abstract class Fruit {
    private final double weight;

    protected Fruit(double weight) {
        this.weight = weight;
    }

    public final double getWeight() {
        return weight;
    }
}
