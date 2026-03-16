FROM eclipse-temurin:21-jdk

COPY target/*jar-with-dependencies.jar app.jar

ENTRYPOINT ["java","-jar","/app.jar"]