[Home](../../README.md) · [HTTP lesson](../../modules/07-rest-apis/README.md)

# Student registration API

Start the local server from the repository root. Use fictional names. This learning app has no authentication, binds to loopback and loses all records on restart.

```sh
mvn -pl projects/student-api spring-boot:run
```

In a second PowerShell window, follow the address returned by the POST.

```powershell
$base = 'http://127.0.0.1:8080'
$response = Invoke-WebRequest -UseBasicParsing -Method Post -Uri "$base/students" -ContentType 'application/json' -Body '{"name":"Asha"}'
$url = $base + [string]$response.Headers['Location']
Invoke-RestMethod -Uri $url
Invoke-RestMethod -Method Delete -Uri $url
```

| Method | Path | Result |
| --- | --- | --- |
| POST | /students | 201 and Location, or 400 for invalid input |
| GET | /students | 200 and a list in ID order |
| GET | /students/{id} | 200 or 404 |
| DELETE | /students/{id} | 204 or 404 |

Use [requests.http](requests.http) in a compatible REST client or run the [MockMvc tests](src/test/java/dev/manoj/students/StudentApiTest.java) with `mvn -pl projects/student-api test`. Stop the server with Ctrl+C.
