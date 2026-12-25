[Home](../../README.md) · [Study guide](../../GUIDE.md)

# Hibernate and JPA

An entity maps Java fields to table columns. JPA defines the model and Hibernate implements it here.

## Worked example

Inspect Employee.java. The no-argument constructor allows hydration. A generated ID distinguishes two employees named Asha.

## Try it

When does an edited name reach H2?

<details><summary>Solution and interview takeaway</summary>

A managed entity inside the update transaction is flushed when the transaction completes.

</details>
