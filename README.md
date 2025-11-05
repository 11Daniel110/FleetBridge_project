FleetBridge - Microservices skeleton deliverable
-----------------------------------------------
Contenido:
- 4 microservices (ms-personal, ms-flota, ms-rutas, ms-conductor) with minimal Spring Boot code
- 1 JavaFX client (client-javafx) with a login screen contacting ms-personal
- docker-compose.yml exposing 4 postgres instances on ports 5432,5433,5434,5435
- ms-personal contains endpoints /api/auth/login and /api/auth/register
- Instruction: Start postgres instances with `docker compose up -d`, then run each microservice via maven:
  mvn -pl ms-personal spring-boot:run
  mvn -pl ms-flota spring-boot:run
  mvn -pl ms-rutas spring-boot:run
  mvn -pl ms-conductor spring-boot:run
  mvn -pl client-javafx javafx:run

Notes and hints:
- MS_Personal's application.yml currently points to localhost:5432; when running inside docker or different host change the URL to use container names.
- The project is a functional skeleton focusing on correct configuration and initial admin capability (register endpoint available).
