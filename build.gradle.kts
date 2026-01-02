plugins {
    id("java")
    id("application")
}

group = "lo.ja2pyc.galmurium"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

val osName = System.getProperty("os.name").lowercase()
val platform = when {
    osName.contains("win") -> "win"
    osName.contains("mac") -> "mac"
    else -> "linux"
}

val javafxVersion = "21"

dependencies {
    // JUnit
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // JavaFX
    implementation("org.openjfx:javafx-controls:$javafxVersion:$platform")
    implementation("org.openjfx:javafx-fxml:$javafxVersion:$platform")
    implementation("org.openjfx:javafx-graphics:$javafxVersion:$platform")
    // implementation("org.openjfx:javafx-controls:21")
    // implementation("org.openjfx:javafx-fxml:21")

    // SQLite JDBC 드라이버
    implementation("org.xerial:sqlite-jdbc:3.45.1.0")
}

application {
    mainClass.set("app.Main")

    applicationDefaultJvmArgs = listOf(
        "--add-modules", "javafx.controls,javafx.fxml"
    )
}

tasks.test {
    useJUnitPlatform()
}