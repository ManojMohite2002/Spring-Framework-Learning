[Spring Learning](../../README.md) / 01 · [Open lab](../../projects/employee-core/README.md)

# What does Spring create?

## Find the department

Open EmployeeConfig. Each @Bean method describes an object the container can create. The context calls department() and registers its result under the method name. Asking for the Department type works because there is one matching bean.

[Read EmployeeConfig.java](../../projects/employee-core/src/main/java/dev/manoj/employees/EmployeeConfig.java) and run the lab from the repository root.

```sh
mvn -pl projects/employee-core test
```

### Predict the result

Change Engineering to Operations and run the employee tests. Which assertion fails?

<details>
<summary>Check your reasoning</summary>

The Spring-backed badge changes. The Finance test constructs its own department and still passes.

</details>

---

[All lessons](../../README.md) · [Next →](../02-spring-core/README.md)
