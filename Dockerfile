# Build the WAR inside a container so the host needs no JDK or Maven.
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /workspace
COPY pom.xml .
COPY src ./src
RUN mvn -B -DskipTests package

# Payara 6 provides Jakarta EE 10 APIs, including JSF, EJB and JPA.
FROM payara/server-full:6.2025.2-jdk17
COPY --from=build /workspace/target/panne-management.war /opt/payara/deployments/panne-management.war
COPY --from=build /workspace/target/payara-lib/mysql-connector-j.jar /opt/payara/appserver/glassfish/domains/domain1/lib/mysql-connector-j.jar
COPY docker/payara/post-boot-commands.asadmin /opt/payara/config/post-boot-commands.asadmin
