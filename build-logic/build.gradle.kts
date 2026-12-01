plugins {
  `kotlin-dsl`
}

repositories {
  mavenCentral()
  gradlePluginPortal()
  google()
  maven("https://s01.oss.sonatype.org")
  maven("https://oss.sonatype.org/content/repositories/snapshots/")
  maven("https://s01.oss.sonatype.org/content/repositories/snapshots/")
}

dependencies {
  implementation("com.diffplug.spotless:spotless-plugin-gradle:8.6.0")
  implementation("com.vanniktech:gradle-maven-publish-plugin:0.33.0")
  implementation("io.github.stringdotjar.jlint:jlint-gradle:1.0.0")
  implementation("com.android.tools.build:gradle:8.11.0")
  // Needed by DownloadVlcNativesTask to extract .deb, .7z, and tar archives in-process.
  implementation("org.apache.commons:commons-compress:1.27.1")
  implementation("org.tukaani:xz:1.10")
}

kotlin {
  jvmToolchain(25)
}
