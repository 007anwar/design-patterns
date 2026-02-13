plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("junit:junit:4.12")
    implementation("org.json:json:20240303")
    implementation("commons-codec:commons-codec:1.12")
    implementation("com.fasterxml.jackson.core:jackson-databind:2.9.8")
    implementation("org.jsoup:jsoup:1.11.3")
    implementation("org.apache.httpcomponents:httpclient:4.5.8")
}

tasks.test {
    useJUnitPlatform()
}