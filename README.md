# Sample Spring Boot Hello World

## Build locally

From the project root:

```bash
mvn clean package
```

## Run locally

```bash
mvn spring-boot:run
# or
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

Then open http://localhost:8080/ to see the greeting.

## Build with Docker

From the project root, start Podman and point Docker CLI at the Podman socket if needed:

```bash
podman machine start
export DOCKER_HOST="unix://$(podman machine inspect --format '{{.ConnectionInfo.PodmanSocket.Path}}')"
docker build -t sample-springboot-java:latest .
```

## Run with Docker

```bash
docker run -p 8080:8080 sample-springboot-java:latest
```

Then open http://localhost:8080/ to see the greeting.

## MySQL setup

Create the database and table:

```bash
chmod +x scripts/init-mysql.sh
./scripts/init-mysql.sh
```

## Sample REST APIs

### Get a user record

```bash
curl http://localhost:8080/api/userrecords/1
```

### Create a user record

```bash
curl -X POST http://localhost:8080/api/userrecords \
  -H "Content-Type: application/json" \
  -d '{"first_name":"Jane","last_name":"Doe","email":"jane@example.com","age":30}'
```
