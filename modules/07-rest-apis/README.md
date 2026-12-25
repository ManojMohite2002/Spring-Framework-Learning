[Spring Learning](../../README.md) / 07 · [Open lab](../../projects/student-api/README.md)

# HTTP resource lifecycle

## Follow the Location header

Creating a student returns 201 with a relative Location. Read that path to retrieve the record. Deleting it returns 204 without a body. A second delete returns 404 while the final state stays the same.

[Read StudentApiTest.java](../../projects/student-api/src/test/java/dev/manoj/students/StudentApiTest.java) and run the lab from the repository root.

```sh
mvn -pl projects/student-api test
```

### Predict the result

Why does the test follow the header instead of assuming the first ID is 1?

<details>
<summary>Check your reasoning</summary>

Generated IDs depend on prior requests. The Location value identifies the actual record.

</details>

---

[← Previous](../06-spring-boot/README.md) · [All lessons](../../README.md) · [Next →](../09-validation/README.md)
