plugins {
    id("upfast.java-conventions")
}

dependencies {
    api(project(":upfast-core"))
    implementation("com.fasterxml.jackson.core:jackson-core:2.21.10")
}