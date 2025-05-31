FROM eclipse-temurin:17-jdk-alpine
VOLUME /tmp
COPY build/libs/api-gateway-web-*.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
