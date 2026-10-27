plugins {
    id("conventional-plugin")
}

dependencies {
    // Чтобы в других модулях сразу была доступна аннотация "JsonFormat" для указания формата дат.
    api(libs.jacksonDatabind)
}