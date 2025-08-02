package com.github.playernguyen.foundation.plugin.spigot

import org.gradle.api.Plugin
import org.gradle.api.Project

class SpigotExtensionPlugin implements Plugin<Project> {

    @Override
    void apply(Project project) {
        def ext = project.extensions.create "spigot", SpigotExtensionPluginExtension

        project.pluginManager.apply 'java-library'

        project.afterEvaluate {
            println "[Spigot] Using Spigot version: ${ext.version}"

            project.repositories {
                maven { url = "https://hub.spigotmc.org/nexus/content/repositories/snapshots/" }
            }

            project.dependencies {
                implementation "org.spigotmc:spigot-api:${ext.version}-R0.1-SNAPSHOT"

                implementation "org.spongepowered:configurate-core:${ext.configurateVersion}"
                for (final def type in ext.configurateTypes) {
                    implementation "org.spongepowered:configurate-${type}:${ext.configurateVersion}"
                }
            }
        }
    }

}
