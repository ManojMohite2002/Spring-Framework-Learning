[Spring Learning](../../README.md) / 06 · [Open lab](../../projects/student-api/README.md)

# Application startup

## Locate the component scan

StudentApplication sits above the controller and service in the package hierarchy. @SpringBootApplication starts component scanning from that package. The server binds to the loopback address configured in application.properties.

[Read StudentApplication.java](../../projects/student-api/src/main/java/dev/manoj/students/StudentApplication.java) and run the lab from the repository root.

```sh
mvn -pl projects/student-api test
```

### Predict the result

Move StudentDirectory into an unrelated package in a scratch branch and update imports. What happens?

<details>
<summary>Check your reasoning</summary>

Compilation can succeed, but the application context cannot supply the controller dependency unless scanning includes the new package.

</details>

---

[← Previous](../05-spring-mvc/README.md) · [All lessons](../../README.md) · [Next →](../07-rest-apis/README.md)
