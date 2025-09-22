FROM openjdk:24-jdk-bullseye
WORKDIR /app
COPY build/libs/finsight-sboot-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar", "--spring.profiles.active=prod"]

# docker build . -t finsight-sboot:0.0.1
# docker run -d --name finsight-sboot-app -p 8080:8080 --network finance-network finsight-sboot:0.0.1