FROM eclipse-temurin:21-jdk-ubi9-minimal
VOLUME /tmp
RUN microdnf clean all
COPY ./service/user/build/libs/*.jar user-service.jar
ENTRYPOINT ["java", "-jar", "/user-service.jar"]