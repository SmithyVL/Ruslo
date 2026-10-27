plugins {
    id("conventional-plugin")
}

dependencies {
    api(libs.springBootStarter)
    api(libs.springBootStarterWeb)
    implementation(libs.wiremockSpringBoot)
}
