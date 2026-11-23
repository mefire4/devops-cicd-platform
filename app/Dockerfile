FROM eclipse-temurin:21-jre
WORKDIR /app
RUN useradd --system --uid 1001 appuser
COPY target/demo-cicd-1.0.0.jar app.jar
USER appuser
EXPOSE 8080
CMD ["java", "-jar", "app.jar"]
