[Home](../../README.md) · [Study guide](../../GUIDE.md)

# Exception handling

Map a missing resource to an HTTP problem detail.

## Worked example

GET /employees/9999 on a fresh database returns 404. A malformed request body returns 400.

## Try it

Why distinguish them?

<details><summary>Solution and interview takeaway</summary>

The first needs a different record ID. The second needs a corrected request.

</details>
