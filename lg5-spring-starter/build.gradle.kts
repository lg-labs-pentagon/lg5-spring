dependencies {
    implementation(platform(libs.springboot.dependencies))
    api(libs.springboot.starter)
    api(libs.springboot.json)
    implementation("com.fasterxml.jackson.core:jackson-databind")
    testImplementation(libs.springboot.starter.test)
    testRuntimeOnly(libs.jupiter.launcher)
}

repositories {
    mavenCentral()
}

tasks.test {
    useJUnitPlatform()
}
