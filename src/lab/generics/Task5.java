package lab.generics;

import java.util.List;

class Stats {
    public static <T extends Comparable<T>> T max(List<T> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("List must not be empty");
        }
        T best = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            T current = list.get(i);
            if (current.compareTo(best) > 0) {
                best = current;
            }
        }
        return best;
    }

    public static <T extends Comparable<T>> T min(List<T> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("List must not be empty");
        }
        T smallest = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            T current = list.get(i);
            if (current.compareTo(smallest) < 0) {
                smallest = current;
            }
        }
        return smallest;
    }

    public static <T extends Comparable<T>> int countGreater(List<T> list, T x) {
        int count = 0;
        for (T item : list) {
            if (item.compareTo(x) > 0) {
                count++;
            }
        }
        return count;
    }

    public static <T extends Number> double average(List<T> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("List must not be empty");
        }
        double sum = 0.0;
        for (T num : list) {
            sum += num.doubleValue();
        }
        return sum / list.size();
    }
}

class Student implements Comparable<Student> {
    private final String name;
    private final double gpa;

    public Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }

    public String getName() {
        return name;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public int compareTo(Student other) {
        return Double.compare(this.gpa, other.gpa);
    }

    @Override
    public String toString() {
        return name + " (" + gpa + ")";
    }
}

public class Task5 {
    public static void main(String[] args) {
        System.out.println(Stats.max(List.of(4, 9, 1)));
        System.out.println(Stats.min(List.of("pear", "apple", "kiwi")));
        System.out.println(Stats.countGreater(List.of(1, 5, 7, 3), 3));
        System.out.println(Stats.average(List.of(2, 4, 6)));

        List<Student> students = List.of(
                new Student("Aida", 3.6),
                new Student("Timur", 3.9),
                new Student("Nura", 3.4)
        );
        System.out.println("Top student: " + Stats.max(students));
    }
}