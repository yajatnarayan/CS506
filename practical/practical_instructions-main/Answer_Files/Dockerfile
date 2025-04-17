# Use an OpenJDK base image
FROM openjdk:17-jdk-slim

# Set the working directory in the container
WORKDIR /app

# Copy your Java source file into the container
COPY Main.java /app/Main.java

# Add MySQL JDBC driver
ADD https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.3.0/mysql-connector-j-8.3.0.jar /app/mysql-connector-java.jar

# Download and add the org.json library
ADD https://repo1.maven.org/maven2/org/json/json/20240303/json-20240303.jar /app/json.jar

# Compile the .java file
RUN javac -cp .:/app/mysql-connector-java.jar:/app/json.jar Main.java

# Run the compiled Java application
ENTRYPOINT ["java", "-cp", ".:/app/mysql-connector-java.jar:/app/json.jar", "Main"]
