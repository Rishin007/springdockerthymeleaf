FROM eclipse-temurin:25

LABEL mentainer="rishin@gmail.com"

WORKDIR /app

COPY target/springdockerthymeleaf-0.0.1-SNAPSHOT.jar /app/dockertoday.jar

ENTRYPOINT ["java", "-jar", "dockertoday.jar"]