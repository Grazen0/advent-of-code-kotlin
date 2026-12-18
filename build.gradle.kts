plugins {
    kotlin("jvm") version "2.4.21"
}

group = "xyz.grazen"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
}

kotlin {
    jvmToolchain(25)
}

tasks.test {
    useJUnitPlatform()
}

val daysByYear: Map<Int, List<String>> = mapOf(
    2018 to listOf(
        "Day01P1",
        "Day01P2",
        "Day02P1",
        "Day02P2",
        "Day03P1",
        "Day03P2",
        "Day04P1",
        "Day04P2",
        "Day05P1",
        "Day05P2",
        "Day06P1",
        "Day06P2",
        "Day07P1",
        "Day07P2",
        "Day08P1",
        "Day08P2",
        "Day09P1",
        "Day09P2",
        "Day10P1",
        "Day10P2",
        "Day11P1",
        "Day11P2",
        "Day12P1",
        "Day12P2",
        "Day13P1",
        "Day13P2",
        "Day14P1",
        "Day14P2",
        "Day15P1",
        "Day15P2",
        "Day16P1",
        "Day16P2",
    ),
    2019 to listOf(
        "Day01P1",
        "Day01P2",
        "Day02P1",
        "Day02P2",
    ),
    2026 to listOf(
        "Day01P1",
        "Day01P2",
        "Day02P1",
        "Day02P2",
        "Day03P1",
        "Day03P2",
        "Day04P1",
        "Day04P2",
        "Day05P1",
        "Day05P2",
        "Day06P1",
        "Day06P2",
        "Day07P1",
        "Day07P2",
        "Day08P1",
        "Day08P2",
        "Day09P1",
        "Day09P2",
        "Day10P1",
        "Day10P2",
        "Day11P1",
        "Day11P2",
        "Day12P1",
    ),
)

for ((year, days) in daysByYear) {
    for (day in days) {
        tasks.register<JavaExec>("run${year}${day}") {
            group = "application"
            classpath = sourceSets["main"].runtimeClasspath
            mainClass.set("xyz.grazen.year${year}.${day}Kt")
            standardInput = System.`in`
        }
    }
}

tasks.withType<JavaExec>().configureEach {
    jvmArgs("-ea")
}
