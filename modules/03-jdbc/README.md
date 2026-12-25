[Home](../../README.md) · [Study guide](../../GUIDE.md)

# JDBC

Bind query parameters rather than embedding names in SQL.

## Worked example

`jdbcTemplate.queryForList("select name from employee where department = ?", "Ops")` returns matching rows in a configured Spring JDBC application.

## Try it

What should a missing department return?

<details><summary>Solution and interview takeaway</summary>

An empty collection. A single-result API may instead raise an exception.

</details>
