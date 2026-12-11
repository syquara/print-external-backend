FROM eclipse-temurin:21-jre

WORKDIR /app

COPY target/print-external-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/app.jar"]