FROM eclipse-temurin:25
VOLUME /tmp
WORKDIR /app
COPY target/inventory-management-system-0.0.1-SNAPSHOT.jar inventory-management-system.jar
ENTRYPOINT ["java", "-jar", "inventory-management-system.jar"]
