[Home](../../README.md) · [Study guide](../../GUIDE.md)

# Microservice boundaries

Treat a service boundary as a data ownership decision.

## Worked example

Imagine adding payroll. Publish an employee ID and revision when a department changes.

## Try it

How should a consumer handle a duplicate revision?

<details><summary>Solution and interview takeaway</summary>

Record the most recent processed revision per employee and apply changes idempotently. This is a design exercise.

</details>
