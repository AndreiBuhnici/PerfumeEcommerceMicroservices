# ---------- BUILD STAGE ----------
FROM maven:3.6.3-amazoncorretto-8 AS build

WORKDIR /app

COPY pom.xml .
RUN mvn -B dependency:go-offline

# Copy source and build
COPY src ./src
RUN mvn -B clean package -DskipTests


# ---------- RUNTIME STAGE ----------
FROM amazoncorretto:8-alpine

WORKDIR /app

# Copy only the built jar from build stage
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8091

ENTRYPOINT ["java", "-jar", "app.jar"]
