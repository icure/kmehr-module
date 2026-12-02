plugins {
	id("com.icure.kotlin-library-conventions")

	alias(coreLibs.plugins.ksp)
	`maven-publish`
}

val gitVersion: String? = providers.gradleProperty("gitVersion").orNull

group = "org.taktik.icure"
version = gitVersion ?: "0.0.1-SNAPSHOT"

dependencies {

	val projectPrefix = when(rootProject.name) {
		"kmehr-importer" -> ":kmehr-module"
		else -> ""
	}

	implementation(project("$projectPrefix:kraken-common:core"))
	implementation(project("$projectPrefix:kraken-common:dao"))
	implementation(project("$projectPrefix:kraken-common:domain"))
	implementation(project("$projectPrefix:kraken-common:logic"))
	implementation(project("$projectPrefix:kraken-common:mapper"))
	implementation(project("$projectPrefix:kraken-common:dto"))
	implementation(project("$projectPrefix:kraken-common:utils"))

	implementation(coreLibs.bundles.swaggerLibs)
	implementation(coreLibs.bundles.krouchLibs)
	implementation(coreLibs.bundles.kotlinxCoroutinesLibs)
	implementation(coreLibs.caffeine)

	implementation(coreLibs.kotlinxCollectionsImmutableJvm)

	implementation(kmehrLibs.kotlinSerialization)
	implementation(kmehrLibs.kotlinSerializationJvm)
	implementation(kmehrLibs.kotlinSerializationCore)
	implementation(kmehrLibs.kotlinSerializationCoreJvm)
	implementation(kmehrLibs.kotlinSerializationBom)
	implementation(kmehrLibs.kotlinSerializationProtobuf)

	implementation(coreLibs.springBootWebflux)
	implementation(coreLibs.springBootSecurity)

	implementation(coreLibs.kmapKsp)

	ksp(group = "io.icure", name = "kmap", version = coreLibs.versions.kmap.orNull)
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
