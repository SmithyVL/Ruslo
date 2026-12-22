plugins {
    id("conventional-plugin")
}

dependencies {
    runtimeOnly(libs.databasePostgres)

    implementation(libs.springBootStarterWeb)
    implementation(libs.springBootStarterDataJpa)
    implementation(libs.springDocWebMvc)
    implementation(project(":libs:exceptions-core"))
    implementation(project(":libs:database-core"))
    implementation(project(":libs:dto:channel-dto"))
    implementation(project(":libs:dto:message-dto"))

    testImplementation(libs.springBootStarterTest)
    testImplementation(libs.springBootStarterDataJpaTest)
    testRuntimeOnly(libs.h2)
}

tasks.bootJar {
    enabled = true
}