package lab.generics;

import java.util.ArrayList;
import java.util.List;

class Collections2 {
    public static void printAll(List<?> list) {
        for (Object item : list) {
            System.out.println(item);
        }
    }

    public static double sum(List<? extends Number> list) {
        double total = 0.0;
        for (Number n : list) {
            total += n.doubleValue();
        }
        return total;
    }

    public static void fillWithNumbers(List<? super Integer> list, int n) {
        for (int i = 1; i <= n; i++) {
            list.add(i);
        }
    }

    public static <T> void copy(List<? super T> dest, List<? extends T> src) {
        for (T item : src) {
            dest.add(item);
        }
    }
}

public class Task6 {
    public static void main(String[] args) {
        List<Integer> ints = new ArrayList<>(List.of(1, 2));
        List<Double> doubles = List.of(1.5, 2.5);
        List<Number> numbers = new ArrayList<>();
        List<Object> objects = new ArrayList<>();

        Collections2.printAll(ints);
        Collections2.printAll(List.of("a", "b"));
        System.out.println(Collections2.sum(ints) + Collections2.sum(doubles));

        Collections2.fillWithNumbers(numbers, 3);
        Collections2.fillWithNumbers(objects, 2);

        Collections2.copy(numbers, doubles);
        Collections2.copy(objects, ints);

        System.out.println(numbers);
        System.out.println(objects);
    }
}