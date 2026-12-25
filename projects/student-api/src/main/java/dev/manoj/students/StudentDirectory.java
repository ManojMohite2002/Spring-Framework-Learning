package dev.manoj.students;

import java.util.*;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;

@Service
public class StudentDirectory {
    public record Student(long id, String name) {}

    private final AtomicLong sequence = new AtomicLong();
    private final Map<Long, Student> students = new ConcurrentSkipListMap<>();

    public Student add(String name) {
        if (name == null || name.isBlank() || name.length() > 80) {
            throw new IllegalArgumentException("Expected a name of 1 to 80 characters");
        }
        Student student = new Student(sequence.incrementAndGet(), name.strip());
        students.put(student.id(), student);
        return student;
    }

    public Optional<Student> find(long id) {
        return Optional.ofNullable(students.get(id));
    }

    public List<Student> all() {
        return List.copyOf(students.values());
    }

    public boolean remove(long id) {
        return students.remove(id) != null;
    }
}
