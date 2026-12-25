![Spring Framework · From a single bean to a tested REST API](assets/banners/spring.svg)

<div align="center">

**Java 17** &nbsp; / &nbsp; **Maven** &nbsp; / &nbsp; **7 lessons** &nbsp; / &nbsp; **2 labs** &nbsp; / &nbsp; **12 tests**

[Roadmap](ROADMAP.md) · [Exercises](exercises/README.md) · [Annotation guide](resources/README.md) · [Add a lesson](CONTRIBUTING.md)

</div>

## Start with a question

**Who creates the objects?** Start with the [employee badge lab](projects/employee-core/README.md). Compare an object you construct yourself with one assembled by Spring.

**What happens when a request arrives?** Open the [student API](projects/student-api/README.md), create a record and follow its address through the API.

From the repository root with JDK 17 and Maven 3.9, run both labs with one command. The first build downloads dependencies.

```sh
mvn test
```

Expect three employee tests and nine student tests. No database or credentials are needed.

## Learning path

| Module | Lesson | Investigation |
| :-- | :-- | :-- |
| 01 | [What does Spring create?](modules/01-spring-introduction/README.md) | Find the department |
| 02 | [Constructor injection and scope](modules/02-spring-core/README.md) | Follow a dependency |
| 05 | [Request mapping](modules/05-spring-mvc/README.md) | Trace GET /students/7 |
| 06 | [Application startup](modules/06-spring-boot/README.md) | Locate the component scan |
| 07 | [HTTP resource lifecycle](modules/07-rest-apis/README.md) | Follow the Location header |
| 09 | [Input validation](modules/09-validation/README.md) | Distinguish missing and oversized values |
| 15 | [MockMvc and service tests](modules/15-testing/README.md) | Pick the smallest useful test |

## How a registration travels through Spring

```mermaid
flowchart LR
 A[POST /students] --> B{Valid request?}
 B -->|No| C[400 Bad Request]
 B -->|Yes| D[StudentController]
 D --> E[StudentDirectory]
 E --> F[201 Created + Location]
```

These labs revisit my [Spring Core](https://github.com/ManojMohite2002/Spring-Core) and [Spring Boot](https://github.com/ManojMohite2002/Spring-Boot) exercises with new examples and tests. Continue from [Java Learning](https://github.com/ManojMohite2002/Java-Learning) if you need a refresher on objects or collections.
