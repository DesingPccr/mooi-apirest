plugins {
    id("java")
    id("io.spring.dependency-management") version "1.1.7"
}

allprojects {
    group = "com.mooi.service"
    version = "0.0.1-SNAPSHOT"
}

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion.set ( JavaLanguageVersion.of( 21 ))
    }
}

subprojects {
    apply(plugin = "java")

    repositories {
        mavenCentral()
    }

    tasks.withType<Jar> {
        archiveBaseName.set(project.name)
    }
}

//dependencies {
//    testImplementation(platform("org.junit:junit-bom:5.10.0"))
//    testImplementation("org.junit.jupiter:junit-jupiter")
//}
//
//tasks.test {
//    useJUnitPlatform()
//}