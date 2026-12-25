package dev.manoj.employees;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import static dev.manoj.employees.EmployeeConfig.*;
import static org.junit.jupiter.api.Assertions.*;

class EmployeeConfigTest {
    @Test void substituteDepartmentWithoutSpring() {
        assertEquals("Asha | Finance", new BadgePrinter(new Department("Finance")).print(" Asha "));
    }

    @Test void springSuppliesItsDepartment() {
        try (var context = new AnnotationConfigApplicationContext(EmployeeConfig.class)) {
            var printer = context.getBean(BadgePrinter.class);
            assertSame(context.getBean(Department.class), printer.department());
            assertEquals("Asha | Engineering", printer.print("Asha"));
        }
    }

    @Test void singletonIsScopedToOneContext() {
        try (var a = new AnnotationConfigApplicationContext(EmployeeConfig.class);
             var b = new AnnotationConfigApplicationContext(EmployeeConfig.class)) {
            assertSame(a.getBean(BadgePrinter.class), a.getBean(BadgePrinter.class));
            assertNotSame(a.getBean(BadgePrinter.class), b.getBean(BadgePrinter.class));
        }
    }
}
