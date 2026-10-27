plugins {
    id("conventional-plugin")
}

dependencies {
    api(project(":libs:dto:channel-dto"))
    api(project(":libs:dto:message-dto"))

    implementation(project(":libs:yml-expander"))
    implementation(libs.springBootStarterWeb)

    testImplementation(libs.springBootStarterTest)
    testImplementation(libs.wiremockSpringBoot)
    testImplementation(project(":libs:test-utils"))
}