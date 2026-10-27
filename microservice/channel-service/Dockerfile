ARG BASE_IMAGE=eclipse-temurin:25
ARG FINAL_IMAGE=eclipse-temurin:25-jre
ARG WORK_DIR=/app
ARG JAR_NAME=app.jar
ARG EXPOSE_PORT=8080
ARG AUTHOR=Smithy

FROM ${BASE_IMAGE} AS builder
WORKDIR ${WORK_DIR}
COPY gradlew* settings.gradle.kts build.gradle.kts gradle/ ./
COPY libs/ ./libs/
COPY microservice/ ./microservice/
COPY starter/ ./starter/
COPY .gigacode/ AGENTS.md ./
RUN ./gradlew :microservice:channel-service:bootJar -x test

FROM ${FINAL_IMAGE}
LABEL org.opencontainers.image.authors="${AUTHOR}"
WORKDIR ${WORK_DIR}
COPY --from=builder ${WORK_DIR}/microservice/channel-service/build/libs/*.jar ${JAR_NAME}
EXPOSE ${EXPOSE_PORT}
ENTRYPOINT ["java", "-jar", "${JAR_NAME}"]