import org.gradle.api.JavaVersion.VERSION_25
import java.lang.Runtime.getRuntime

// Общие плагины для подмодулей.
plugins {
    // Превращает модуль в Spring Boot приложение с указанием версии.
    id("org.springframework.boot")

    // Предоставляет удобный доступ к зависимостям, входящим в текущую выбранную версию Spring Boot.
    id("io.spring.dependency-management")

    // Подключает поддержку Lombok для Java кода.
    id("io.freefair.lombok")

    // Включает компиляцию Java кода и доступ к конфигурации зависимостей "api".
    id("java-library")
}

// В более старших версиях Mockito требуется явно указывать "javaagent" для выполнения тестов, который для начала нужно
// создать.
val mockitoAgent: Configuration = configurations.create("mockitoAgent")

// Общие зависимости для подмодулей.
dependencies {
    val mockito = "org.mockito:mockito-core"
    testImplementation(mockito)

    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // В более старших версиях Mockito требуется явно указывать "javaagent" для выполнения тестов, в том числе и в
    // зависимостях.
    mockitoAgent(mockito) { isTransitive = false }
}

tasks {
    // Выключаем эту задачу по дефолту, потому что основное количество подмодулей не является приложениями.
    bootJar {
        enabled = false
    }

    // Общая конфигурация задачи компиляции для подмодулей.
    compileJava {
        // Запуск компилятора в отдельном процессе.
        options.isFork = true
    }

    // Общая конфигурация задачи тестов для подмодулей.
    test {
        // Новые версии gradle требуют явно указывать платформу для выполнения тестов.
        useJUnitPlatform()

        jvmArgs(
            // В более старших версиях Java возникает предупреждение: "Sharing is only supported for bootloader classes
            // because bootstrap classpath has been appended".
            "-Xshare:off",

            // Чтобы избежать "WARNING: A terminally deprecated method in sun.misc.Unsafe has been called ...".
            "--sun-misc-unsafe-memory-access=allow",

            // В более старших версиях Mockito требуется явно указывать "javaagent" для выполнения тестов.
            "-javaagent:${mockitoAgent.asPath}"
        )

        maxParallelForks = (getRuntime().availableProcessors() / 2).coerceAtLeast(1)

        // Создание новой ВМ после выполнения очередных 100 тестов. Уменьшать значение не рекомендуется. Оно должно быть
        // достаточно большим, потому что создание дополнительных ВМ довольно "трудоёмкое" занятие.
        forkEvery = 100
    }
}

java {
    sourceCompatibility = VERSION_25
    targetCompatibility = VERSION_25
}

// Общая информация о подмодуле.
group = "tech.ruslo"
version = "0.0.1-SNAPSHOT"