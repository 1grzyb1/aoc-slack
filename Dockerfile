FROM eclipse-temurin:25-jre-alpine@sha256:69c2a26e9894016e274c880fa542956d005b3755f84db765145185e87405bd89
WORKDIR /app
COPY build/libs/aoc-slack.jar app.jar
USER 65534
ENTRYPOINT ["java","-jar","/app/app.jar"]
