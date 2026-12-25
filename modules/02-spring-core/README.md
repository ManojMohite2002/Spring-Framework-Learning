[Spring Learning](../../README.md) / 02 · [Open lab](../../projects/employee-core/README.md)

# Constructor injection and scope

## Follow a dependency

The printer method declares a Department parameter. Spring supplies it, and the record constructor stores it. The printer can also be created directly in a test. Two lookups in one context return the same printer by default.

[Read EmployeeConfigTest.java](../../projects/employee-core/src/test/java/dev/manoj/employees/EmployeeConfigTest.java) and run the lab from the repository root.

```sh
mvn -pl projects/employee-core test
```

### Predict the result

Compare the two contexts in singletonIsScopedToOneContext. Why use assertNotSame rather than assertNotEquals?

<details>
<summary>Check your reasoning</summary>

Records compare their contents. Two printers can be equal but still be distinct objects.

</details>

---

[← Previous](../01-spring-introduction/README.md) · [All lessons](../../README.md) · [Next →](../05-spring-mvc/README.md)
