plugins {
    id("conventional-plugin")
}

dependencies {
    api(libs.springBootStarterWebsocket)
    implementation(libs.springBootStarterWeb)
    implementation(libs.jacksonDatabind)

    testImplementation(libs.springBootStarterTest)
}