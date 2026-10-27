plugins {
    id("conventional-plugin")
}

dependencies {
    implementation(libs.springBootStarterWeb)
    implementation(libs.springDocWebMvc)
    implementation(project(":libs:exceptions-core"))
    implementation(project(":starter:technology:security-starter"))
    implementation(project(":starter:technology:websocket-starter"))
    implementation(project(":starter:client:user-service-client-starter"))
    implementation(project(":starter:client:server-service-client-starter"))
    implementation(project(":starter:client:channel-service-client-starter"))

    testImplementation(libs.springBootStarterTest)
}

tasks.bootJar {
    enabled = true
}