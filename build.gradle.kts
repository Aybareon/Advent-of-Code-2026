plugins {
    kotlin("jvm") version "2.2.21"
}

group = "com.jsousa.personal.adventofcode2026"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(23)
}

tasks.test {
    useJUnitPlatform()
}

tasks.register("newDay") {
    group = "aoc"
    doLast {
        val day = (project.findProperty("day") as String?)
            ?: error("Usage: ./gradlew newDay -Pday=5")

        val srcDir = file("src/main/kotlin")
        val resDir = file("src/main/resources/day$day")

        resDir.mkdirs()
        File(resDir, "example.txt").createNewFile()
        File(resDir, "input.txt").createNewFile()

        val ktFile = File(srcDir, "Day$day.kt")
        if (!ktFile.exists()) {
            ktFile.writeText(
                """
                class Day$day : Day() {

                    override fun init(resourcesFile: String) {
                        TODO()
                    }

                    override fun exercise1(): Long {
                        TODO()
                    }

                    override fun exercise2(): Long {
                        TODO()
                    }
                }
                """.trimIndent() + "\n"
            )
        }
    }
}