import org.gradle.api.DefaultTask
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.InputDirectory
import org.gradle.api.tasks.OutputDirectory
import org.gradle.api.tasks.TaskAction
import java.io.File
import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.livetelly.tv"
    compileSdk = 35

    defaultConfig {
        applicationId = (project.findProperty("applicationId") as? String) ?: "com.livetelly.tv"
        minSdk = 23
        targetSdk = 35
        versionCode = 13
        versionName = "1.7.0"
        buildConfigField("String", "AUTHOR", "\"qaqmin\"")
        buildConfigField("String", "REPO_URL", "\"https://github.com/qaqmin/livetelly\"")
        buildConfigField("String", "MIRROR_URL", "\"https://codeberg.org/min09577/livetelly\"")
        buildConfigField("String", "SIGN_MAINTAINER", "\"qaqmin\"")
        buildConfigField("String", "SIGN_REPO", "\"https://github.com/qaqmin/livetelly\"")
        buildConfigField("String", "SIGN_PROFILE", "\"https://github.com/qaqmin\"")

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    val releaseProps = Properties().apply {
        val propsPath = (project.findProperty("releasePropsFile") as? String)
            ?: System.getenv("LIVETELLY_KEYSTORE_PROPS")
        if (!propsPath.isNullOrBlank()) {
            val propsFile = file(propsPath)
            if (propsFile.isFile) {
                propsFile.inputStream().use { load(it) }
            }
        }
    }
    val propsDir = ((project.findProperty("releasePropsFile") as? String)
        ?: System.getenv("LIVETELLY_KEYSTORE_PROPS"))
        ?.let { file(it).parentFile }
    val releaseKeystorePath: String? = (project.findProperty("releaseStoreFile") as? String)
        ?: System.getenv("LIVETELLY_KEYSTORE_FILE")
        ?: releaseProps.getProperty("keystore.file")
    val releaseKeystoreFile = releaseKeystorePath?.let { raw ->
        val f = file(raw)
        if (f.isFile) f else propsDir?.let { File(it, raw) }?.takeIf { it.isFile }
    }
    val releaseStorePassword = (project.findProperty("releaseStorePassword") as? String)
        ?: System.getenv("LIVETELLY_KEYSTORE_PASSWORD")
        ?: releaseProps.getProperty("keystore.password")
    val releaseKeyAlias = (project.findProperty("releaseKeyAlias") as? String)
        ?: System.getenv("LIVETELLY_KEY_ALIAS")
        ?: releaseProps.getProperty("keystore.key.alias")
    val releaseKeyPassword = (project.findProperty("releaseKeyPassword") as? String)
        ?: System.getenv("LIVETELLY_KEY_PASSWORD")
        ?: releaseProps.getProperty("keystore.key.password")
    val hasReleaseSigning = releaseKeystoreFile != null &&
        !releaseStorePassword.isNullOrBlank() &&
        !releaseKeyAlias.isNullOrBlank() &&
        !releaseKeyPassword.isNullOrBlank()

    signingConfigs {
        if (hasReleaseSigning) {
            create("release") {
                storeFile = releaseKeystoreFile
                storePassword = releaseStorePassword
                keyAlias = releaseKeyAlias
                keyPassword = releaseKeyPassword
                enableV1Signing = true
                enableV2Signing = true
            }
        }
    }

    buildTypes {
        debug {
            ndk {
                abiFilters += listOf("arm64-v8a", "armeabi-v7a", "x86", "x86_64")
            }
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            if (hasReleaseSigning) {
                signingConfig = signingConfigs.getByName("release")
            }
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            ndk {
                abiFilters += listOf("arm64-v8a", "armeabi-v7a")
            }
        }
    }

    packaging {
        resources {
            excludes += setOf(
                "META-INF/DEPENDENCIES",
                "META-INF/LICENSE*",
                "META-INF/NOTICE*",
                "META-INF/*.kotlin_module",
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        viewBinding = true
        buildConfig = true
    }
}

abstract class RenameApkTask : DefaultTask() {
    @get:InputDirectory
    abstract val apkDirectory: DirectoryProperty

    @get:OutputDirectory
    abstract val renamedApkDirectory: DirectoryProperty

    @get:Input
    abstract val appName: Property<String>

    @get:Input
    abstract val buildType: Property<String>

    @get:Input
    abstract val versionName: Property<String>

    @TaskAction
    fun rename() {
        val sourceApks = apkDirectory.get().asFileTree
            .matching { include("**/*.apk") }
            .files
            .sortedBy { it.name }
        if (sourceApks.isEmpty()) error("No APK outputs found")
        val outputDir = renamedApkDirectory.get().asFile.apply { mkdirs() }
        outputDir.listFiles()?.forEach { if (it.isFile && it.extension.equals("apk", true)) it.delete() }
        sourceApks.forEachIndexed { index, apk ->
            val suffix = if (sourceApks.size == 1) "" else "-${index + 1}"
            val out = File(outputDir, "${appName.get()}-v${versionName.get()}-${buildType.get()}$suffix.apk")
            apk.copyTo(out, overwrite = true)
        }
    }
}

androidComponents {
    onVariants(selector().all()) { variant ->
        val cap = variant.name.replaceFirstChar { it.titlecase() }
        val renameTask = tasks.register("rename${cap}Apk", RenameApkTask::class) {
            apkDirectory.set(variant.artifacts.get(com.android.build.api.artifact.SingleArtifact.APK))
            renamedApkDirectory.set(layout.buildDirectory.dir("outputs/renamed_apk/${variant.name}"))
            appName.set("LiveTelly")
            buildType.set(variant.buildType)
            versionName.set(variant.outputs.single().versionName)
        }
        tasks.register("assemble${cap}Renamed") {
            group = "build"
            dependsOn("assemble${cap}")
            dependsOn(renameTask)
        }
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.appcompat:appcompat:1.7.1")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.activity:activity-ktx:1.9.3")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation("androidx.recyclerview:recyclerview:1.4.0")
    implementation("androidx.leanback:leanback:1.0.0")

    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.google.code.gson:gson:2.10.1")
    implementation("com.google.zxing:core:3.5.3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.2")

    implementation("androidx.media3:media3-exoplayer:1.9.3")
    implementation("androidx.media3:media3-ui:1.9.3")
    implementation("androidx.media3:media3-common:1.9.3")
    implementation("androidx.media3:media3-datasource:1.9.3")
    implementation("androidx.media3:media3-datasource-okhttp:1.9.3")
    implementation("androidx.media3:media3-exoplayer-hls:1.9.3")

    testImplementation("junit:junit:4.13.2")
    testImplementation("org.json:json:20240303")
}
