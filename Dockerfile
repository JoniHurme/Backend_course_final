FROM maven:3.9-eclipse-temurin AS build

LABEL authors="jonih"
LABEL description="Backend course final"

WORKDIR /app
COPY pom.xml ./

RUN mvn dependency:go-offline -B

COPY src ./src
RUN mvn package -DskipTest

FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

RUN addgroup -S backend && adduser -S backend -G backend

COPY --from=build /app/target/loppu-0.0.1-SNAPSHOT.jar app.jar

RUN chown backend:backend app.jar

RUN touch anturit.db
RUN chown backend:backend anturit.db
#Not a fan of 777 for this but it seems to be the only way for now..
RUN chmod 777 ./

USER backend

EXPOSE 8080


ENTRYPOINT ["java", "-jar", "app.jar"]