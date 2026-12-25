[Spring Learning](../../README.md) / 15 · [Open lab](../../projects/student-api/README.md)

# MockMvc and service tests

## Pick the smallest useful test

Use a plain StudentDirectory when checking snapshot behavior. Use MockMvc when the behavior includes request conversion, response headers or status codes. MockMvc exercises Spring MVC without opening a network port.

[Read StudentApiTest.java](../../projects/student-api/src/test/java/dev/manoj/students/StudentApiTest.java) and run the lab from the repository root.

```sh
mvn -pl projects/student-api test
```

### Predict the result

Which test catches a missing Location header?

<details>
<summary>Check your reasoning</summary>

createReadDelete checks the header and follows it. A directory test cannot observe HTTP headers.

</details>

---

[← Previous](../09-validation/README.md) · [All lessons](../../README.md) · [Practice](../../exercises/README.md)
