[Home](../../README.md) · [Core lesson](../../modules/02-spring-core/README.md)

# Employee badge lab

A badge prints the employee and department together. Who chooses the department?

| Construction | Result |
| --- | --- |
| Direct constructor with Finance | Asha &#124; Finance |
| Spring configuration with Engineering | Asha &#124; Engineering |

Read [EmployeeConfig](src/main/java/dev/manoj/employees/EmployeeConfig.java) and compare both paths in [EmployeeConfigTest](src/test/java/dev/manoj/employees/EmployeeConfigTest.java).

Run from the repository root with JDK 17 and Maven 3.9.

```sh
mvn -pl projects/employee-core test
```

The three tests cover direct construction, injection and singleton identity. This module runs through tests and does not start a server.
