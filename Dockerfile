FROM eclipse-temurin:17-jre
#From openjdk:17.0.2

WORKDIR /app

# Copia el jar construido
COPY ./target/Ramos_SupplierOrder-0.0.1-SNAPSHOT.jar ./Ramos_SupplierOrder-0.0.1-SNAPSHOT.jar

# Puerto donde escucha
EXPOSE 8082

ENTRYPOINT ["java", "-jar", "Ramos_SupplierOrder-0.0.1-SNAPSHOT.jar"]
