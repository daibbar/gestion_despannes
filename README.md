# Gestion des pannes du parc informatique

Application web JSF, EJB et JPA avec MySQL, entièrement construite et exécutée dans des conteneurs.

## Prérequis

- Docker Engine or Docker Desktop with Docker Compose.
- No host JDK, Maven, application server, or MySQL installation is used.

## Démarrer

1. Copy `.env.example` to `.env` and adjust the local development values if needed.
2. From this directory, run `docker compose up --build`.
3. Open [http://localhost:8080/panne-management/](http://localhost:8080/panne-management/).

The first build downloads container images and Maven dependencies. The MySQL data is stored in the named `mysql_data` volume and survives container recreation.

To stop the stack, use `docker compose down`. This preserves the database volume. Removing application data is a separate destructive action: `docker compose down --volumes`.

## Architecture

- `src/main/webapp`: Facelets/JSF pages and static resources.
- `src/main/java/ma/ensakh/pannes/web`: JSF backing beans.
- `src/main/java/ma/ensakh/pannes/service`: stateless EJB services.
- `src/main/java/ma/ensakh/pannes/model`: JPA entities and panne enums.
- `src/main/resources/META-INF/persistence.xml`: JTA persistence unit and entity discovery.
- `docker/payara`: Payara startup configuration for the MySQL JDBC resource.
- `compose.yaml`: application and database services.

Payara 6 runs Jakarta EE 10 on Java 17. The WAR is built by Maven in the Docker build stage; the MySQL JDBC driver is installed in the Payara server image.
