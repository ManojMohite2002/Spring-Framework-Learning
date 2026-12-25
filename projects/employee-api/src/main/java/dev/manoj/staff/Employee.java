package dev.manoj.staff;

import jakarta.persistence.*;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;

@Entity
class Employee {
    @Id @GeneratedValue public Long id;
    public String name;
    public String department;
    protected Employee() {}
    Employee(String name, String department) {
        this.name = name;
        this.department = department;
    }
}

interface Directory extends JpaRepository<Employee,Long> {
    Page<Employee> findByNameContainingIgnoreCaseAndDepartmentContainingIgnoreCase(
        String name, String department, Pageable page);
}
