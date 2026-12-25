[Learning guide](../../GUIDE.md)

# Employee directory

Start with JDK 17 and Maven. Use a unique local practice password. In PowerShell 7 run the following from the repository root.

```powershell
$env:STAFF_PASSWORD = Read-Host 'Temporary lab password' -MaskInput
mvn -pl projects/employee-api spring-boot:run
```

Open [Swagger UI](http://127.0.0.1:8081/swagger-ui/index.html) with username manager and the temporary password. Use GET /csrf and retain its session for write requests. The following example uses Bash with the environment variable already set, curl and jq.

```bash
base=http://127.0.0.1:8081
jar=$(mktemp)
trap 'rm -f "$jar"' EXIT
token=$(curl -fsS -c "$jar" -u "manager:$STAFF_PASSWORD" "$base/csrf" | jq -r .token)
curl -b "$jar" -u "manager:$STAFF_PASSWORD" -H "X-CSRF-TOKEN: $token" \
  -H 'Content-Type: application/json' -d '{"name":"Asha","department":"Ops"}' "$base/employees"
curl -u "manager:$STAFF_PASSWORD" "$base/employees?name=ash&department=ops&page=0&size=5&descending=true"
```

Use GET, PUT and DELETE on /employees/{id}. PUT replaces the name and department together. GET /departments lists distinct assigned departments. Departments are labels, so an unused label disappears. The READER role is demonstrated by tests. Only manager is provisioned locally.

```mermaid
flowchart LR
  A[Local HTTP] --> B[Spring Security]
  B --> C[Controller and validation]
  C --> D[Directory repository]
  D --> E[(H2)]
```

Data persists under the application working directory in data/staff.mv.db. Use fictional records. Stop with Ctrl+C. Remove the password from the session after use. This is a local teaching app with HTTP Basic over loopback. Do not expose it to a network.
