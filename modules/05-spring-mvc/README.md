[Spring Learning](../../README.md) / 05 · [Open lab](../../projects/student-api/README.md)

# Request mapping

## Trace GET /students/7

The class mapping supplies /students. The method mapping adds /{id}. Spring converts the path segment to long before get runs. A valid but unknown number reaches the directory and produces 404.

[Read StudentController.java](../../projects/student-api/src/main/java/dev/manoj/students/StudentController.java) and run the lab from the repository root.

```sh
mvn -pl projects/student-api test
```

### Predict the result

Compare /students/abc and /students/999 on an empty directory.

<details>
<summary>Check your reasoning</summary>

abc fails conversion with 400. The numeric request passes conversion and returns 404.

</details>

---

[← Previous](../02-spring-core/README.md) · [All lessons](../../README.md) · [Next →](../06-spring-boot/README.md)
