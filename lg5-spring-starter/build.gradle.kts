dependencies {
    implementation(platform(libs.springboot.dependencies))
    api(libs.springboot.starter)
    api(libs.springboot.json)
    implementation("com.fasterxml.jackson.core:jackson-databind")
}

repositories {
    mavenCentral()
}
