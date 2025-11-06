plugins {
    id("java")
    id("application")
}

group = "org.ada"
version = "1.0.0"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

repositories {
    mavenCentral()
}

dependencies {
    // JUnit 5 (Jupiter)
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.0")

    // Assertions e utilitários
    testImplementation("org.assertj:assertj-core:3.26.3")
}

tasks.test {
    useJUnitPlatform()
    testLogging {
        events("passed", "skipped", "failed")
    }
}

application {
    // Classe principal apenas se quiser rodar diretamente (não é obrigatório)
    mainClass.set("org.ada.AlgoritmoService")
}
