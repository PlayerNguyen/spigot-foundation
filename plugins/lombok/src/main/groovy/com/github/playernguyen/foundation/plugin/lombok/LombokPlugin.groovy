package com.github.playernguyen.foundation.plugin.lombok

import org.gradle.api.Plugin
import org.gradle.api.Project

class LombokPlugin implements Plugin<Project> {


    @Override
    void apply(Project project) {
        def ext = project.extensions.create("lombok", LombokExtension)

        project.afterEvaluate {
            def version = ext.version
            println "[Lombok] Using Lombok version: ${version}"

            project.dependencies {
                compileOnly "org.projectlombok:lombok:${version}"
                annotationProcessor "org.projectlombok:lombok:${version}"

                testCompileOnly "org.projectlombok:lombok:${version}"
                testAnnotationProcessor "org.projectlombok:lombok:${version}"
            }
        }
    }
}
