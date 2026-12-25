package dev.manoj.employees;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class EmployeeConfig {
    public record Department(String name) {}

    public record BadgePrinter(Department department) {
        public String print(String employee) {
            return employee.strip() + " | " + department.name();
        }
    }

    @Bean
    Department department() {
        return new Department("Engineering");
    }

    @Bean
    BadgePrinter printer(Department department) {
        return new BadgePrinter(department);
    }
}
