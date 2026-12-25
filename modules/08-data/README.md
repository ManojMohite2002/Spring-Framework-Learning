[Home](../../README.md) · [Study guide](../../GUIDE.md)

# Spring Data JPA

The repository derives the filter from its method name.

## Worked example

Request /employees?name=ash&size=1 followed by page=1 with the same filters.

## Try it

Why sort by ID after name?

<details><summary>Solution and interview takeaway</summary>

A stable tie-breaker keeps identical names ordered between requests against unchanged data.

</details>
