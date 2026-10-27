plugins {
    id("conventional-plugin")
}

dependencies {
    api(project(":libs:dto:server-dto"))
    api(project(":libs:dto:member-dto"))

    implementation(project(":libs:yml-expander"))
    implementation(libs.springBootStarterWeb)

    testImplementation(libs.springBootStarterTest)
    testImplementation(libs.wiremockSpringBoot)
    testImplementation(project(":libs:test-utils"))
}