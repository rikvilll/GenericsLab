package lab.generics;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;

interface Repository<T, ID> {
    void save(T item);
    Optional<T> findById(ID id);
    List<T> findAll();
    boolean delete(ID id);
    List<T> filter(Predicate<? super T> condition);
}

interface Identifiable<ID> {
    ID getId();
}

class InMemoryRepository<T extends Identifiable<ID>, ID> implements Repository<T, ID> {
    private final Map<ID, T> storage = new HashMap<>();

    @Override
    public void save(T item) {
        storage.put(item.getId(), item);
    }

    @Override
    public Optional<T> findById(ID id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public boolean delete(ID id) {
        return storage.remove(id) != null;
    }

    @Override
    public List<T> filter(Predicate<? super T> condition) {
        List<T> result = new ArrayList<>();
        for (T item : storage.values()) {
            if (condition.test(item)) {
                result.add(item);
            }
        }
        return result;
    }
}

class RepoStudent implements Identifiable<Integer> {
    private final int id;
    private final String name;
    private final double gpa;

    public RepoStudent(int id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    @Override
    public Integer getId() {
        return id;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', gpa=" + gpa + "}";
    }
}

class Course implements Identifiable<String> {
    private final String id;
    private final String title;

    public Course(String id, String title) {
        this.id = id;
        this.title = title;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Course{id='" + id + "', title='" + title + "'}";
    }
}

public class Task7 {
    public static void main(String[] args) {
        InMemoryRepository<RepoStudent, Integer> studentRepo = new InMemoryRepository<>();
        studentRepo.save(new RepoStudent(1, "Ali", 3.8));
        studentRepo.save(new RepoStudent(2, "Dana", 2.9));
        studentRepo.save(new RepoStudent(3, "Max", 3.5));

        System.out.println("Find id 2: " + studentRepo.findById(2));
        studentRepo.delete(2);
        System.out.println("All students after delete: " + studentRepo.findAll());

        List<RepoStudent> honorStudents = studentRepo.filter(s -> s.getGpa() > 3.0);
        System.out.println("GPA > 3.0: " + honorStudents);

        InMemoryRepository<Course, String> courseRepo = new InMemoryRepository<>();
        courseRepo.save(new Course("MAD-1", "Mobile Dev"));
        courseRepo.save(new Course("DB-2", "Databases"));
        courseRepo.save(new Course("WEB-3", "Web Dev"));
        System.out.println("Find MAD-1: " + courseRepo.findById("MAD-1"));
        courseRepo.delete("DB-2");
        System.out.println("Courses: " + courseRepo.findAll());
    }
}