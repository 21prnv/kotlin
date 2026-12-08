/*
 * Copyright 2010-2026 JetBrains s.r.o. and Kotlin Programming Language contributors.
 * Use of this source code is governed by the Apache 2.0 license that can be found in the license/LICENSE.txt file.
 */

@file:OptIn(InternalKotlinGradlePluginApi::class)
@file:Suppress("DEPRECATION") // 'apiVersion' and 'languageVersion' still have the deprecated Gradle 'KotlinVersion' type

package org.jetbrains.kotlin.gradle.dsl

import org.gradle.api.provider.Property
import org.gradle.api.provider.Provider
import org.jetbrains.kotlin.buildtools.api.arguments.enums.KotlinVersion
import org.jetbrains.kotlin.gradle.InternalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.KotlinVersion as GradleKotlinVersion

/**
 * Lets the `apiVersion` and `languageVersion` compiler options accept the Build Tools API [KotlinVersion]
 * inside a `compilerOptions {}` block without additional imports.
 */
// It's in this module because the functions must be JVM default methods, and 'kotlin-gradle-plugin-api' is compiled without them.
// Abstract methods would break other implementations of the compiler options and Gradle's 'objects.newInstance()'.
interface KotlinVersionSetters {
    /**
     * Sets the property to the given [version].
     */
    fun Property<GradleKotlinVersion>.set(version: KotlinVersion) {
        set(version.toGradleKotlinVersion())
    }

    /**
     * Sets the property to the value of the given [version] provider.
     */
    fun Property<GradleKotlinVersion>.set(version: Provider<out KotlinVersion>) {
        set(version.map { it.toGradleKotlinVersion() })
    }

    /**
     * Sets the property to the given [version] with the `=` operator.
     */
    fun Property<GradleKotlinVersion>.assign(version: KotlinVersion) {
        set(version)
    }

    /**
     * Sets the property to the value of the given [version] provider with the `=` operator.
     */
    fun Property<GradleKotlinVersion>.assign(version: Provider<out KotlinVersion>) {
        set(version)
    }

    /**
     * Uses the given [version] if the property has no value.
     */
    fun Property<GradleKotlinVersion>.convention(version: KotlinVersion): Property<GradleKotlinVersion> =
        convention(version.toGradleKotlinVersion())

    /**
     * Uses the value of the given [version] provider if the property has no value.
     */
    fun Property<GradleKotlinVersion>.convention(version: Provider<out KotlinVersion>): Property<GradleKotlinVersion> =
        convention(version.map { it.toGradleKotlinVersion() })
}
