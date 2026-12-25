package dev.manoj.students;

import java.net.URI;
import java.util.List;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import dev.manoj.students.StudentDirectory.Student;

@RestController
@RequestMapping("/students")
public class StudentController {
    record Registration(@NotBlank @Size(max = 80) String name) {}

    private final StudentDirectory directory;

    public StudentController(StudentDirectory directory) {
        this.directory = directory;
    }

    @PostMapping
    ResponseEntity<Student> create(@Valid @RequestBody Registration request) {
        Student saved = directory.add(request.name());
        return ResponseEntity.created(URI.create("/students/" + saved.id())).body(saved);
    }

    @GetMapping
    List<Student> list() {
        return directory.all();
    }

    @GetMapping("/{id}")
    ResponseEntity<Student> get(@PathVariable long id) {
        return ResponseEntity.of(directory.find(id));
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> delete(@PathVariable long id) {
        return directory.remove(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
