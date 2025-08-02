package com.github.playernguyen.foundation.plugin.autoplug

import org.gradle.api.Plugin
import org.gradle.api.initialization.Settings

class AutoPlugPlugin implements Plugin<Settings> {

    @Override
    void apply(Settings settings) {
        def extension = settings.extensions.create("autoPlug", AutoPlugPluginExtension)

        settings.gradle.settingsEvaluated {
            def roots = extension.inclusion ?: []
            def rootDir = settings.rootDir

            println "[AutoPlug] Including roots: $roots"

            roots.each { parentName ->
                def parentDir = new File(rootDir, parentName)
                if (!parentDir.exists() || !parentDir.directory) return

                settings.include(":$parentName")
                parentDir.eachDir { subDir ->
                    def subPath = ":$parentName:${subDir.name}"
                    println("[AutoPlug] [:${parentName}] Including ${subPath}")
                    settings.include(subPath)
                }
            }
        }
    }
}