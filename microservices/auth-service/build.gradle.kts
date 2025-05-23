plugins {
    id("org.springframework.boot") version "3.4.2"
    id("io.spring.dependency-management") version "1.1.7"
    java
}

group = "com.mooi.service"
version = "0.0.1-SNAPSHOT"

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":shared"))

    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-security")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    runtimeOnly("org.postgresql:postgresql")
    // Lombok
    compileOnly("org.projectlombok:lombok:1.18.34")
    annotationProcessor("org.projectlombok:lombok:1.18.34") //org.projectlombok:lombok:1.18.34
    // JWT
    implementation("io.jsonwebtoken:jjwt-api:0.11.5")
    runtimeOnly("io.jsonwebtoken:jjwt-impl:0.11.5")
    runtimeOnly("io.jsonwebtoken:jjwt-jackson:0.11.5")
}

//plugins {
//    java
//    id("org.springframework.boot") version "3.4.2"
//    id("io.spring.dependency-management") version "1.1.7"
//}
//
//group = "com.mooi.service"
//version = "0.0.1-SNAPSHOT"
//
//java {
//    sourceCompatibility = JavaVersion.VERSION_17
//    targetCompatibility = JavaVersion.VERSION_17
//}
//
//configurations {
//    compileOnly {
//        extendsFrom(configurations.annotationProcessor.get())
//    }
//}
//
//repositories {
//    mavenCentral()
//}
//
//dependencies {
////     implementation(project(":shared")) // si usas otro módulo
//
//    implementation("org.springframework.boot:spring-boot-starter-web")
//    implementation("org.springframework.boot:spring-boot-starter-security")
//    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
//    implementation("io.jsonwebtoken:jjwt-api:0.11.5")
//
//    // Security
////    implementation("io.jsonwebtoken:jjwt-api:0.12.6")
////    runtimeOnly("io.jsonwebtoken:jjwt-impl:0.12.6")
////    runtimeOnly("io.jsonwebtoken:jjwt-jackson:0.12.6")
//    implementation("io.jsonwebtoken:jjwt-api:0.11.5")
//    runtimeOnly("io.jsonwebtoken:jjwt-impl:0.11.5")
//    runtimeOnly("io.jsonwebtoken:jjwt-jackson:0.11.5")
//
//
//    implementation(database.postgresql)
//
//    // Lombok
//    compileOnly("org.projectlombok:lombok:1.18.34")
//    annotationProcessor("org.projectlombok:lombok:1.18.34") //org.projectlombok:lombok:1.18.34
//
//    testImplementation("org.springframework.boot:spring-boot-starter-test")
//}
