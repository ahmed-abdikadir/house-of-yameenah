FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /workspace
COPY pom.xml .
COPY src ./src
RUN mvn -B -DskipTests package

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /workspace/target/house-of-yameenah-0.0.1-SNAPSHOT.jar /app/app.jar
ENV PORT=10000
EXPOSE 10000
ENTRYPOINT ["sh", "-c", "exec java -XX:+UseSerialGC -XX:MaxRAMPercentage=60 -XX:InitialRAMPercentage=20 -XX:MaxMetaspaceSize=160m -Xss512k -Dserver.port=${PORT:-10000} -jar /app/app.jar"]
