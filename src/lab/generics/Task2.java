package lab.generics;

import java.util.Objects;

class Pair<K, V> {
    private final K first;
    private final V second;

    public Pair(K first, V second) {
        this.first = first;
        this.second = second;
    }

    public static <A, B> Pair<A, B> of(A a, B b) {
        return new Pair<>(a, b);
    }

    public K getFirst() {
        return first;
    }

    public V getSecond() {
        return second;
    }

    public Pair<V, K> swap() {
        return new Pair<>(second, first);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Pair<?, ?> other)) return false;
        return Objects.equals(first, other.first) && Objects.equals(second, other.second);
    }

    @Override
    public int hashCode() {
        return Objects.hash(first, second);
    }

    @Override
    public String toString() {
        return "(" + first + ", " + second + ")";
    }
}

public class Task2 {
    public static void main(String[] args) {
        Pair<String, Integer> p = new Pair<>("Bishkek", 1_100_000);
        System.out.println(p);
        System.out.println(p.swap());

        var q = Pair.of("x", 3.14);
        System.out.println(q);
    }
}