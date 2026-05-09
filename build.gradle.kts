plugins {
    id("java")
    id("org.jetbrains.intellij") version "1.17.3"
}

group = "com.legon"
version = "0.0.1"

repositories {
    mavenCentral()
}

dependencies {
    // OpenCC4J - Java版 OpenCC 简繁转换库
    implementation("com.github.houbb:opencc4j:1.8.1")

    // 测试依赖
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.0")
}

intellij {
    version.set("2024.1.4")
    type.set("IC") // IntelliJ IDEA Community Edition
    plugins.set(listOf())
}

tasks {
    compileJava {
        options.encoding = "UTF-8"
    }

    compileTestJava {
        options.encoding = "UTF-8"
    }

    // 将运行时依赖复制到插件的 lib 目录
//    prepareSandbox {
//        from(configurations.runtimeClasspath) {
//            into("${pluginName.get()}/lib")
//        }
//    }

    patchPluginXml {
        sinceBuild.set("232")
        untilBuild.set("251.*")
        // 版本号会自动从 project.version 同步到 plugin.xml
        version.set(project.version.toString())
    }

    signPlugin {
        certificateChain.set(System.getenv("CERTIFICATE_CHAIN"))
        privateKey.set(System.getenv("PRIVATE_KEY"))
        password.set(System.getenv("PRIVATE_KEY_PASSWORD"))
    }

    publishPlugin {
        token.set(System.getenv("PUBLISH_TOKEN"))
    }

    test {
        useJUnitPlatform()
    }
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}
