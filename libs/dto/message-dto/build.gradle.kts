plugins {
    id("conventional-plugin")
}

dependencies {
    implementation(project(":libs:date-format"))
    implementation(libs.jacksonAnnotation)
}