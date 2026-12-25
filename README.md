![Spring Framework · From a single bean to a tested REST API](assets/banners/spring.svg)

<div align="center">

[![Checks](https://github.com/ManojMohite2002/Spring-Framework-Learning/actions/workflows/spring.yml/badge.svg)](https://github.com/ManojMohite2002/Spring-Framework-Learning/actions/workflows/spring.yml) &nbsp; **Spring Boot / Maven** &nbsp; · &nbsp; [**Explore the expanded guide →**](GUIDE.md)

</div>

<div align="center">

**Java 17** &nbsp; / &nbsp; **Maven** &nbsp; / &nbsp; **17 topics** &nbsp; / &nbsp; **3 labs** &nbsp; / &nbsp; **16 tests**

[Roadmap](ROADMAP.md) · [Exercises](exercises/README.md) · [Annotation guide](resources/README.md) · [Add a lesson](CONTRIBUTING.md)

</div>

## Start with a question

**Who creates the objects?** Start with the [employee badge lab](projects/employee-core/README.md). Compare an object you construct yourself with one assembled by Spring.

**What happens when a request arrives?** Open the [student API](projects/student-api/README.md), create a record and follow its address through the API.

From the repository root with JDK 17 and Maven 3.9, run all labs with one command. The first build downloads dependencies.

```sh
mvn test
```

Expect three employee tests and nine student tests plus four employee API tests. No database or credentials are needed.

## Learning path

[Employee management with H2, JPA, access roles and Swagger](projects/employee-api/README.md) · [All topics](ROADMAP.md)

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

These labs revisit my Spring Core and Spring Boot exercises with new examples and tests. Continue from [Java Learning](https://github.com/ManojMohite2002/Java-Learning) if you need a refresher on objects or collections.

## Learning library

[Java Learning](https://github.com/ManojMohite2002/Java-Learning) · [Web Development Learning](https://github.com/ManojMohite2002/Web-Development-Learning) · [JavaScript Mini Projects](https://github.com/ManojMohite2002/JavaScript-Mini-Projects) · [SQL Learning](https://github.com/ManojMohite2002/SQL-Learning) · [Computer Science Fundamentals](https://github.com/ManojMohite2002/Computer-Science-Fundamentals)

[Manoj Mohite](https://github.com/ManojMohite2002) · [NetSuite field notes](https://github.com/ManojMohite2002/NetSuite-Learning)

### Credits and reuse

This collection contains AI-assisted teaching examples and exercises revisiting earlier personal projects. It uses fictional scenarios. The [MIT License](LICENSE-CODE.txt) applies to original source code, tests and scripts only. Standalone lessons, prose, datasets and artwork are excluded. Dependencies retain their own licenses.
