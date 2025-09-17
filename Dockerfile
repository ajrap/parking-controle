# ARQUIVO DOCKER

# Use a imagem base do OpenJDK 17
###### FROM openjdk:17
FROM maven:3.8.4-openjdk-17

# Defina a variável de ambiente APP_NAME
ENV APP_NAME=parking-controle-0.0.1-SNAPSHOT.jar

# Copie o arquivo .jar para a imagem Docker
COPY ./target/${APP_NAME} /app/${APP_NAME}

# Comando para iniciar a aplicação
ENTRYPOINT java -jar /app/${APP_NAME}

# Exponha a porta 8080
EXPOSE 8080
