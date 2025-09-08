package com.xitssunny.config

@Retention(AnnotationRetention.RUNTIME)
@Target(AnnotationTarget.FIELD)
annotation class FeatureToggle (
    val trueIsEnabled: Boolean = true,
)