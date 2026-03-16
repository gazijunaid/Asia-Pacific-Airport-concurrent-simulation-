<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
                             http://maven.apache.org/xsd/maven-4.0.0.xsd">

    <modelVersion>4.0.0</modelVersion>

    <groupId>com.asiapacificairport</groupId>
    <artifactId>AsiaPacificAirport</artifactId>
    <version>1.0</version>
    <packaging>jar</packaging>

    <name>AsiaPacificAirport</name>
    <description>CT074-3-2 Concurrent Programming - Asia Pacific Airport Simulation</description>

    <properties>
        <maven.compiler.source>11</maven.compiler.source>
        <maven.compiler.target>11</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
        <exec.mainClass>asiapacificairport.AirportSimulation</exec.mainClass>
    </properties>

    <build>
        <plugins>
            <!-- Compiler plugin -->
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-compiler-plugin</artifactId>
                <version>3.11.0</version>
                <configuration>
                    <source>11</source>
                    <target>11</target>
                </configuration>
            </plugin>

            <!-- Makes a runnable JAR with manifest Main-Class -->
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-jar-plugin</artifactId>
                <version>3.3.0</version>
                <configuration>
                    <archive>
                        <manifest>
                            <mainClass>asiapacificairport.AirportSimulation</mainClass>
                        </manifest>
                    </archive>
                    <finalName>AsiaPacificAirport</finalName>
                </configuration>
            </plugin>

            <!-- exec:java lets you run directly from NetBeans Run button -->
            <plugin>
                <groupId>org.codehaus.mojo</groupId>
                <artifactId>exec-maven-plugin</artifactId>
                <version>3.1.0</version>
                <configuration>
                    <mainClass>asiapacificairport.AirportSimulation</mainClass>
                </configuration>
            </plugin>
        </plugins>
    </build>

</project>
