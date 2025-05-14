plugins {
    java
    id("io.spring.dependency-management") version "1.1.7"
}

group = "com.mooi.shared"
version = "0.0.1-SNAPSHOT"

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-validation:3.2.5") // agrega versión aquí
    implementation("com.fasterxml.jackson.core:jackson-databind:2.15.2")
    implementation("com.google.guava:guava:32.1.3-jre")
    implementation("commons-io:commons-io:2.11.0")

    implementation("io.jsonwebtoken:jjwt-api:0.12.6")
    runtimeOnly("io.jsonwebtoken:jjwt-impl:0.12.6")
    runtimeOnly("io.jsonwebtoken:jjwt-jackson:0.12.6")


}