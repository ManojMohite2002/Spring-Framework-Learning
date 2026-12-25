[Home](../../README.md) · [Study guide](../../GUIDE.md)

# Authentication and authorization

The manager authenticates with a local password. The role governs allowed actions.

## Worked example

The readOnly test can fetch records but cannot add one.

## Try it

Why supply a CSRF token even for the denied write?

<details><summary>Solution and interview takeaway</summary>

It isolates the role check from the missing-token case.

</details>
