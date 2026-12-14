package lab.generics;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

class Factory<T> {
    private final Supplier<T> supplier;

    public Factory(Supplier<T> supplier) {
        this.supplier = supplier;
    }

    T create() {
        return supplier.get();
    }
}

class Counter<T> {
    private T last;

    public void setLast(T last) {
        this.last = last;
    }

    public T getLast() {
        return last;
    }
}

public class Task8 {
    static void addNumber(List<? super Integer> list) {
        list.add(1);
    }

    static boolean hasOnlyStrings(List<?> list) {
        for (Object item : list) {
            if (!(item instanceof String)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);

        List<String> objs = new ArrayList<>();
        objs.add("hello");

        addNumber(numbers);
        System.out.println("numbers: " + numbers);

        Factory<StringBuilder> sbFactory = new Factory<>(StringBuilder::new);
        System.out.println("created: " + sbFactory.create().append("ok"));

        Counter<String> counter = new Counter<>();
        counter.setLast("last-item");
        System.out.println("last: " + counter.getLast());

        List<String> strings = new ArrayList<>();
        strings.add("one");
        strings.add("two");
        for (String s : strings) {
            System.out.println(s.length());
        }

        System.out.println("only strings: " + hasOnlyStrings(strings));
    }
}