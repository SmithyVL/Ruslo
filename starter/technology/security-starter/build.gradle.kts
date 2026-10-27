plugins {
    id("conventional-plugin")
}

dependencies {
    api(libs.springBootStarterSecurity)

    runtimeOnly(libs.jwtJackson)

    implementation(project(":libs:yml-expander"))
    implementation(libs.springBootStarterWeb)
    implementation(libs.jwtApi)
    implementation(libs.jwtImpl)

    testImplementation(libs.springBootStarterTest)
}