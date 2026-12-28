plugins {
    id("upfast.java-conventions")
}

dependencies {
    api("com.fasterxml.jackson.core:jackson-annotations:2.21")
    implementation("com.fasterxml.jackson.core:jackson-databind:2.21.10")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310:2.21.10")
}