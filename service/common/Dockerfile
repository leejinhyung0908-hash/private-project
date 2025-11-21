FROM eclipse-temurin:21-jdk-ubi9-minimal
VOLUME /tmp
RUN microdnf clean all
COPY ./service/common/build/libs/*.jar common-service.jar
ENTRYPOINT ["java", "-jar", "/common-service.jar"]