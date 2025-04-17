# Use an OpenJDK base image
??????? openjdk:17-jdk-slim

# Set the working directory in the container
??????? /app

# Place your Java source file into the container
??????? Main.java /app/Main.java

# Download MySQL JDBC driver
??????? https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.3.0/mysql-connector-j-8.3.0.jar /app/mysql-connector-java.jar

# Download and add the org.json library
??????? https://repo1.maven.org/maven2/org/json/json/20240303/json-20240303.jar /app/json.jar

# Compile the .java file
??????? javac -cp .:/app/mysql-connector-java.jar:/app/json.jar Main.java

# Run the compiled Java application when the container starts
??????? ["java", "-cp", ".:/app/mysql-connector-java.jar:/app/json.jar", "Main"]
