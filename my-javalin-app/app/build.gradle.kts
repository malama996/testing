
plugins {
    java
    application
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("io.javalin:javalin:5.6.3")
    
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}



application {

    mainClass.set("org.example.App")
}

