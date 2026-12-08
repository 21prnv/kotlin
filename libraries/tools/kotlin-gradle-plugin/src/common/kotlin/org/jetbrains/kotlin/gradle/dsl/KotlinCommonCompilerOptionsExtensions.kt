/*
 * Copyright 2010-2023 JetBrains s.r.o. and Kotlin Programming Language contributors.
 * Use of this source code is governed by the Apache 2.0 license that can be found in the license/LICENSE.txt file.
 */

package org.jetbrains.kotlin.gradle.dsl

import org.gradle.api.provider.Provider
import org.jetbrains.kotlin.buildtools.api.arguments.enums.KotlinVersion
import org.jetbrains.kotlin.gradle.utils.defaultKotlinVersion

internal val KotlinCommonCompilerOptions.usesK2: Provider<Boolean>
    get() = this.languageVersion
        .map { version -> version.toBtaKotlinVersion() >= KotlinVersion.V2_0 }
        .orElse(defaultKotlinVersion >= KotlinVersion.V2_0)
