FROM eclipse-temurin:23-jdk
WORKDIR ./app
EXPOSE 8100
ADD ./target/app.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]