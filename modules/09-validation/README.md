[Spring Learning](../../README.md) / 09 · [Open lab](../../projects/student-api/README.md)

# Input validation

## Distinguish missing and oversized values

@Valid activates validation of the registration record. @NotBlank rejects a missing name and whitespace. @Size limits the raw name to 80 characters. The directory strips surrounding whitespace after validation.

[Read StudentController.java](../../projects/student-api/src/main/java/dev/manoj/students/StudentController.java) and run the lab from the repository root.

```sh
mvn -pl projects/student-api test
```

### Predict the result

Compare a valid 80-character name and the same name followed by one space.

<details>
<summary>Check your reasoning</summary>

The first is accepted. The second has length 81 before trimming and returns 400.

</details>

---

[← Previous](../07-rest-apis/README.md) · [All lessons](../../README.md) · [Next →](../15-testing/README.md)
