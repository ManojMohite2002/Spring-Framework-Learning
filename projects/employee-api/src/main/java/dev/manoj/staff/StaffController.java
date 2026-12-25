package dev.manoj.staff;

import java.util.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.LoggerFactory;

@RestController
class StaffController {
    record Details(@NotBlank @Size(max=80) String name, @NotBlank @Size(max=50) String department) {}
    private final Directory db;
    StaffController(Directory db) { this.db = db; }

    @GetMapping("/csrf")
    Map<String,String> token(CsrfToken csrf) {
        return Map.of("token",csrf.getToken(),"header",csrf.getHeaderName());
    }

    @GetMapping("/employees")
    List<Employee> list(@RequestParam(defaultValue="") String name,
                        @RequestParam(defaultValue="") String department,
                        @RequestParam(defaultValue="0") @Min(0) int page,
                        @RequestParam(defaultValue="10") @Min(1) @Max(50) int size,
                        @RequestParam(defaultValue="false") boolean descending) {
        var order = Sort.by(descending ? Sort.Direction.DESC : Sort.Direction.ASC, "name","id");
        return db.findByNameContainingIgnoreCaseAndDepartmentContainingIgnoreCase(
            name,department,PageRequest.of(page,size,order)).getContent();
    }

    @GetMapping("/departments")
    List<String> departments() {
        return db.findAll().stream().map(e -> e.department).distinct().sorted().toList();
    }

    @GetMapping("/employees/{id}")
    Employee one(@PathVariable long id) {
        return db.findById(id).orElseThrow();
    }

    @PostMapping("/employees")
    @ResponseStatus(HttpStatus.CREATED)
    Employee create(@Valid @RequestBody Details d) {
        Employee e = db.save(new Employee(d.name().strip(), d.department().strip()));
        LoggerFactory.getLogger(StaffController.class).info("Created employee id={}", e.id);
        return e;
    }

    @PutMapping("/employees/{id}")
    @Transactional
    public Employee edit(@PathVariable long id, @Valid @RequestBody Details d) {
        Employee e = one(id);
        e.name = d.name().strip();
        e.department = d.department().strip();
        return e;
    }

    @DeleteMapping("/employees/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void remove(@PathVariable long id) { db.delete(one(id)); }
}

@RestControllerAdvice
class StaffErrors {
    @ExceptionHandler(NoSuchElementException.class)
    ProblemDetail missing() {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND,"Unknown employee");
    }
}
