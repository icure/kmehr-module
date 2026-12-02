plugins {
	id("com.icure.kotlin-library-conventions")

	alias(coreLibs.plugins.ksp)

	`maven-publish`
}

val gitVersion: String? = providers.gradleProperty("gitVersion").orNull

group = "org.taktik.icure"
version = gitVersion ?: "0.0.1-SNAPSHOT"

dependencies {
	ksp(group = "io.icure", name = "kmap", version = coreLibs.versions.kmap.orNull)

	implementation(project(":kraken-common:core"))
	implementation(project(":kraken-common:domain"))
	implementation(project(":kraken-common:dto"))
	implementation(project(":kraken-common:logic"))
	implementation(project(":kraken-common:mapper"))
	implementation(project(":kraken-common:utils"))

	implementation(files("../libs/ehvalidator-service-core-2.1.1.jar"))

	implementation(coreLibs.bundles.krouchLibs)
	implementation(coreLibs.springdocKotlin)
	implementation(coreLibs.springdocWebflux)
	implementation(coreLibs.kotlinxCoroutinesCore)
	implementation(coreLibs.kotlinxCoroutinesReactive)
	implementation(coreLibs.kotlinxCoroutinesReactor)

	implementation(coreLibs.springBootWebflux)
	implementation(coreLibs.springBootSecurity)

	implementation(kmehrLibs.commonsCodec)

	implementation(kmehrLibs.jaxbApi)
	implementation(kmehrLibs.jaxbRuntime)

	implementation(kmehrLibs.kotlinSerialization)
	implementation(kmehrLibs.kotlinSerializationJvm)
	implementation(kmehrLibs.kotlinSerializationCore)
	implementation(kmehrLibs.kotlinSerializationCoreJvm)
	implementation(kmehrLibs.kotlinSerializationBom)
	implementation(kmehrLibs.kotlinSerializationProtobuf)

	implementation(coreLibs.commonsIO)

	implementation(kmehrLibs.mustacheJava)

	implementation(coreLibs.kotlinxCollectionsImmutableJvm)

	implementation(coreLibs.taktikCommons)

	implementation(coreLibs.guava)

	implementation(coreLibs.kmapKsp)

	implementation(coreLibs.websocketCommons)

	testImplementation(coreLibs.bundles.kotestLibs)
	testImplementation(coreLibs.jupiter)
	testImplementation(coreLibs.mockk)
	testImplementation(coreLibs.kotlinxCoroutinesCore)
}

configurations.testRuntimeClasspath {
	resolutionStrategy {
		force("org.bouncycastle:bcprov-jdk18on:1.81.1")
		force("net.bytebuddy:byte-buddy-agent:1.14.6")
	}
}

publishing {
	publications {
		create<MavenPublication>("maven") {
			from(components["java"])
		}
	}
	repositories {
		maven {
			name = "gar"
			url = uri("https://europe-west1-maven.pkg.dev/taktik-icure/maven-icure")
			credentials {
				username = providers.gradleProperty("garUsername").orNull ?: "oauth2accesstoken"
				password = providers.gradleProperty("garPassword").orNull
			}
		}
	}
}
