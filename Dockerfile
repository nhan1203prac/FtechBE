# Build stage
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# Copy parent pom
COPY pom.xml .
COPY module-common/pom.xml module-common/
COPY module-auth-bom/pom.xml module-auth-bom/
COPY module-auth-res/pom.xml module-auth-res/
COPY module-server/pom.xml module-server/
COPY module-dmdc-bom/pom.xml module-dmdc-bom/
COPY module-dmdc-res/pom.xml module-dmdc-res/
COPY module-qtht-bom/pom.xml module-qtht-bom/
COPY module-qtht-res/pom.xml module-qtht-res/

# Download dependencies (caching)
RUN mvn dependency:go-offline -B

# Copy source code
COPY module-common/src module-common/src
COPY module-auth-bom/src module-auth-bom/src
COPY module-auth-res/src module-auth-res/src
COPY module-dmdc-bom/src module-dmdc-bom/src
COPY module-dmdc-res/src module-dmdc-res/src
COPY module-qtht-bom/src module-qtht-bom/src
COPY module-qtht-res/src module-qtht-res/src
COPY module-server/src module-server/src

# Build package
#RUN mvn package -DskipTests
# Thay vì 'package', hãy dùng 'install'
RUN mvn clean install -DskipTests
# Runtime stage
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/module-server/target/module-server-1.0.0.jar app.jar

ENV SERVER_PORT=8080
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
