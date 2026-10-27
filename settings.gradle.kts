rootProject.name = "Ruslo"

dependencyResolutionManagement {
    @Suppress("UnstableApiUsage")
    repositories {
        mavenLocal()
        mavenCentral()
    }
}

include("libs")
include("starter")
include("starter:client")
include("starter:client:channel-service-client-starter")
include("starter:client:server-service-client-starter")
include("starter:client:user-service-client-starter")
include("starter:technology")
include("starter:technology:security-starter")
include("starter:technology:websocket-starter")
include("libs:dto")
include("libs:dto:channel-dto")
include("libs:dto:member-dto")
include("libs:dto:message-dto")
include("libs:dto:role-dto")
include("libs:dto:server-dto")
include("libs:dto:user-dto")
include("libs:database-core")
include("libs:date-format")
include("libs:exceptions-core")
include("libs:test-utils")
include("libs:yml-expander")
include("microservice")
include("microservice:channel-service")
include("microservice:gateway-service")
include("microservice:server-service")
include("microservice:user-service")