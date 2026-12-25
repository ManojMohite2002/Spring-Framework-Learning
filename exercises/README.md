[Home](../README.md)

# Practice

1. **Injection** · Give two printers different departments without starting Spring. Compare the printed names.
2. **HTTP** · Create a record, delete it twice and predict the two status codes.
3. **Validation** · Add a test for a name of exactly 80 characters. Verify that an 81-character name fails.

<details>
<summary>Hints and expected results</summary>

Pass separate Department records to the BadgePrinter constructor. The first delete returns 204 and the second returns 404. For the length boundary use String.repeat and assert 201 for 80 and 400 for 81. Delete the created record after the test to avoid sharing state.

</details>
