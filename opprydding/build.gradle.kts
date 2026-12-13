plugins {
    id("no.nav.sykepenger.gradle-plugins.deployable")
}

sykepengerDeployable {
    mainClass = "no.nav.helse.sparsom.opprydding.AppKt"
}

dependencies {
    implementation(libs.rapids.and.rivers)
    implementation(libs.search.client)
    implementation(libs.sp.libs.logging)
    implementation(libs.logback.classic)
    implementation(libs.logback.logstash.encoder) {
        exclude("com.fasterxml.jackson.core")
        exclude("com.fasterxml.jackson.dataformat")
    }
    implementation(libs.jackson.module.kotlin) {
        exclude("org.jetbrains.kotlin:kotlin-reflect")
    }
}
