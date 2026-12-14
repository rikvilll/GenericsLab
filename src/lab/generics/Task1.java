package lab.generics;

class Box<T> {
    private T value;

    public Box(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }

    public void set(T value) {
        this.value = value;
    }

    public boolean isEmpty() {
        return value == null;
    }

    @Override
    public String toString() {
        return "Box[" + value + "]";
    }
}

public class Task1 {
    public static void main(String[] args) {
        Box<String> name = new Box<>("Alice");
        Box<Integer> age = new Box<>(20);
        Box<Double> empty = new Box<>(null);

        System.out.println(name);
        System.out.println(age.get() + 1);
        System.out.println(empty.isEmpty());
    }
}