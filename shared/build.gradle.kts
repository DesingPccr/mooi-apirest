plugins {
    `java-library`
//    id("org.springframework.boot") version "3.4.2"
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
//    implementation("org.springframework.boot:spring-boot-starter-web: 3.4.2")
//    implementation("org.springframework.boot:spring-boot-starter-web")
//    implementation("org.springframework.boot:spring-boot-starter")
////    implementation("org.postgresql:postgresql:42.7.3")
    implementation("org.springframework.boot:spring-boot-starter-web:3.4.2")

//    implementation("org.springframework.boot:spring-boot-starter-actuator")

    implementation(("jakarta.persistence:jakarta.persistence-api:3.1.0"))

//    implementation("org.springframework.boot:spring-boot-starter-data-jpa:3.2.5")
//
//    implementation("org.springframework.boot:spring-boot-starter-security:3.2.5")
//
//
//
//    implementation("org.springframework.boot:spring-boot-starter-validation:3.2.5")
//    implementation("com.fasterxml.jackson.core:jackson-databind:2.15.2")
//    implementation("com.google.guava:guava:32.1.3-jre")
//    implementation("commons-io:commons-io:2.11.0")

//    implementation("io.jsonwebtoken:jjwt-api:0.11.5")
//    runtimeOnly("io.jsonwebtoken:jjwt-impl:0.11.5")
//    runtimeOnly("io.jsonwebtoken:jjwt-jackson:0.11.5")

//    implementation("io.jsonwebtoken:jjwt-api:0.12.6")
//    runtimeOnly("io.jsonwebtoken:jjwt-impl:0.12.6")
//    runtimeOnly("io.jsonwebtoken:jjwt-jackson:0.12.6")

    // Lombok
    compileOnly("org.projectlombok:lombok:1.18.34")
    annotationProcessor("org.projectlombok:lombok:1.18.34")
//    implementation(springboot.security)
////    implementation(database.dataJpa)
//    implementation(jjwt.api)
//    implementation(jjwt.impl)
//    implementation(jjwt.jackson)
}

//dependencyManagement {
//    imports {
//        mavenBom("org.springframework.cloud:spring-cloud-dependencies:2024.0.0")
//    }
//}

//tasks.named<org.springframework.boot.gradle.tasks.bundling.BootJar>("bootJar") {
//    enabled = false
//}
//
//tasks.named<Jar>("jar") {
//    enabled = true
//}

//dependencies {
//    implementation("org.springframework.boot:spring-boot-starter")
//    testImplementation("org.springframework.boot:spring-boot-starter-test")
//    implementation("org.springframework.boot:spring-boot-starter-validation:3.2.5") // agrega versión aquí
//    implementation("com.fasterxml.jackson.core:jackson-databind:2.15.2")
//    implementation("com.google.guava:guava:32.1.3-jre")
//    implementation("commons-io:commons-io:2.11.0")
//
//    implementation("io.jsonwebtoken:jjwt-api:0.12.6")
//    runtimeOnly("io.jsonwebtoken:jjwt-impl:0.12.6")
//    runtimeOnly("io.jsonwebtoken:jjwt-jackson:0.12.6")
//
////    implementation(database.dataJpa)
////    implementation(database.postgresql)
//    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
//    implementation("org.postgresql:postgresql")
//
////    library("postgresql", "org.postgresql:postgresql:42.7.3")
////
////    library("dataJpa", "org.springframework.boot", "spring-boot-starter-data-jpa").versionRef("spring")
//
//
//}