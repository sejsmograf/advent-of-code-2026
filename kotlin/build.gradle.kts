plugins {
	application
	kotlin("jvm") version "2.5.0"
}

sourceSets.main {
	kotlin.srcDirs("src")
}



application {
	mainClass = "MainKt"
}
