# Flexin' API image. Builds with `docker build` or `podman build` from src/api.
# Base images are fully qualified because Podman refuses short names by default.

# Build stage: package the jar. Tests already run in CI, so they're skipped here.
FROM docker.io/library/eclipse-temurin:21-jdk AS build
WORKDIR /build

# Fetch dependencies in their own layer so code changes don't re-download them.
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
RUN sh mvnw -B dependency:go-offline

COPY src/ src/
RUN sh mvnw -B package -DskipTests \
    && cp target/api-*.jar app.jar

# Run stage: JRE only, as a non-root user.
FROM docker.io/library/eclipse-temurin:21-jre
RUN useradd --system --no-create-home --shell /usr/sbin/nologin flexin
WORKDIR /app
COPY --from=build /build/app.jar app.jar
USER flexin

# The image is for deployment, so default to prod (needs DB_URL, DB_USER, DB_PASSWORD).
ENV SPRING_PROFILES_ACTIVE=prod
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
