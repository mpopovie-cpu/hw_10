package ru.otus.java.hw.hw_10;

import java.util.ArrayList;

public final class Box<T extends Fruit> {
    private static final double EPS = 1e-9;

    private final Class<? extends Fruit> acceptedType;
    private final ArrayList<Fruit> fruits = new ArrayList<>();

    private Box(Class<? extends Fruit> acceptedType) {
        this.acceptedType = acceptedType;
    }

    public static Box<Apple> applesBox() {
        return new Box<>(Apple.class);
    }

    public static Box<Orange> orangesBox() {
        return new Box<>(Orange.class);
    }

    public static Box<Fruit> mixedBox() {
        return new Box<>(null);
    }

    public void add(T fruit) {
        addInternal(fruit);
    }

    public double weight() {
        double total = 0.0;
        for (Fruit fruit : fruits) {
            total += fruit.getWeight();
        }
        return total;
    }

    public boolean compare(Box<? extends Fruit> other) {
        return Math.abs(this.weight() - other.weight()) < EPS;
    }

    public int size() {
        return fruits.size();
    }

    public void transferTo(Box<? super T> target) {
        if (target == this || fruits.isEmpty()) {
            return;
        }

        for (Fruit fruit : fruits) {
            if (!target.accepts(fruit)) {
                throw new IllegalArgumentException(
                        "Нельзя пересыпать фрукт " + fruit.getClass().getSimpleName()
                                + " в коробку для типа " + target.acceptedTypeName()
                );
            }
        }

        for (Fruit fruit : fruits) {
            target.addInternal(fruit);
        }
        fruits.clear();
    }

    @Override
    public String toString() {
        return "Box{type=" + acceptedTypeName() + ", size=" + fruits.size() + ", weight=" + weight() + "}";
    }

    private void addInternal(Fruit fruit) {
        if (!accepts(fruit)) {
            throw new IllegalArgumentException(
                    "Эта коробка принимает только " + acceptedTypeName()
                            + ", но попытались добавить " + fruit.getClass().getSimpleName()
            );
        }
        fruits.add(fruit);
    }

    private boolean accepts(Fruit fruit) {
        return acceptedType == null || acceptedType.isInstance(fruit);
    }

    private String acceptedTypeName() {
        return acceptedType == null ? "Fruit (любые)" : acceptedType.getSimpleName();
    }
}
