# syntax=docker/dockerfile:1
FROM eclipse-temurin:21.0.1_12-jdk-alpine AS builder
ARG repoUsername
ARG repoPassword
ENV ORG_GRADLE_PROJECT_repoUsername=$repoUsername
ENV ORG_GRADLE_PROJECT_repoPassword=$repoPassword

WORKDIR /build
COPY . ./
RUN apk --no-cache add bash # for git-version plugin

RUN export ORG_GRADLE_PROJECT_gitVersion="$(cat git.version)" && ./gradlew -x test :standalone:build
# The GAR access token is mounted as a BuildKit secret so it never ends up in an image layer
RUN --mount=type=secret,id=gar_token \
    export ORG_GRADLE_PROJECT_gitVersion="$(cat git.version)" && \
    export ORG_GRADLE_PROJECT_garPassword="$(cat /run/secrets/gar_token)" && \
    ./gradlew -x test :sam:publishAllPublicationsToGarRepository :kmehr:publishAllPublicationsToGarRepository

RUN rm standalone/build/libs/*-plain.jar

FROM scratch
COPY --from=builder /build/standalone/build/libs/*.jar /build/
