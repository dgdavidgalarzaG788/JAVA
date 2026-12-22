FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY target/mercado-fichajes-1.0-SNAPSHOT.jar app.jar
COPY config.docker.json config.json
COPY datos/ datos/
CMD ["java", "-jar", "app.jar"]
