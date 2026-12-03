plugins {
	application
	kotlin("jvm") version "2.5.0"
	id("org.jmailen.kotlinter") version "5.7.0"
}

sourceSets.main {
	kotlin.srcDirs("src")
}



application {
	mainClass = "MainKt"
}
