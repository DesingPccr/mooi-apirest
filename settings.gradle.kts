rootProject.name = "mooi-backend"

include(
    ":shared",
    ":microservices:api-gateway-web",
    ":microservices:api-gateway-mobile",
    ":microservices:catalog-service",
    ":microservices:security-service",
    ":microservices:notification-service",
    ":microservices:logger-service",
    ":microservices:business-service",
    ":microservices:file-service",
    ":microservices:promotions-service",
    ":microservices:user-service",
    ":microservices:experiences-service",
    ":microservices:menu-service",
    ":microservices:rewards-service"

)

pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
        maven("https://repo.spring.io/release")
        maven("https://repo.spring.io/milestone")
        maven("https://plugins.gradle.org/m2/")
    }
}

dependencyResolutionManagement {
    repositories {
        mavenCentral()
        google()
        maven("https://repo.spring.io/release")
        maven("https://repo.spring.io/milestone")
        maven("https://plugins.gradle.org/m2/")
    }

    versionCatalogs {
        create("springboot") {
            version("spring", "3.4.2")
            library("actuator", "org.springframework.boot", "spring-boot-starter-actuator").versionRef("spring")
            library("web", "org.springframework.boot", "spring-boot-starter-web").versionRef("spring")
            library("security", "org.springframework.boot", "spring-boot-starter-security").versionRef("spring")
            library("devtools", "org.springframework.boot", "spring-boot-devtools").versionRef("spring")
            library("mail", "org.springframework.boot", "spring-boot-starter-mail").versionRef("spring")
            library("thymeleaf", "org.springframework.boot", "spring-boot-starter-thymeleaf").versionRef("spring")
            library("validation", "org.springframework.boot", "spring-boot-starter-validation").versionRef("spring")
            library("lombok", "org.springframework.boot", "spring-boot-starter-lombok").versionRef("spring")
            library(
                "junit-platform",
                "org.springframework.boot",
                "spring-boot-starter-junit-platform-launcher"
            ).versionRef("spring")

        }

        create("database") {
            version("spring", "3.4.2")
//            library("postgresql", "org.springframework.boot", "spring-boot-starter-postgresql").versionRef("spring")
            library("postgresql", "org.postgresql:postgresql:42.7.3")

            library("dataJpa", "org.springframework.boot", "spring-boot-starter-data-jpa").versionRef("spring")
        }

        create("jjwt") {
            library("api", "io.jsonwebtoken:jjwt-api:0.12.6")
            library("impl", "io.jsonwebtoken:jjwt-impl:0.12.6")
            library("jackson", "io.jsonwebtoken:jjwt-jackson:0.12.6")
        }

        create("fileserver") {
            library("jbcrypt", "org.mindrot:jbcrypt:0.4")
            library("guava", "com.google.guava:guava:32.1.3-jre")
        }

        create("mailer") {
            library("spring-mail", "org.springframework.boot:spring-boot-starter-mail:3.4.2")
            library("thymeleaf", "org.springframework.boot:spring-boot-starter-thymeleaf:3.4.2")
        }

        create("logging") {
            val logstashVersion = "7.4"
            library("logstash-logback", "net.logstash.logback:logstash-logback-encoder:$logstashVersion")
        }
    }
}