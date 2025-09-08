package com.xitssunny.features

import com.google.gson.annotations.Expose
import com.xitssunny.config.ConfigVersionDisplay
import com.xitssunny.config.FeatureToggle
import com.xitssunny.utils.OSUtils.openBrowser
import io.github.moulberry.moulconfig.annotations.*
import io.github.moulberry.moulconfig.observer.Property

class About {
    @ConfigOption( name = "Current Version", desc = "This is the SkySunny version you are currently running")
    @ConfigVersionDisplay
    @Transient
    var currentVersion: Unit? = null

    @ConfigOption(name = "Check for Updates", desc = "Automatically check for updates on each startup")
    @Expose
    @ConfigEditorBoolean
    var autoUpdates: Boolean = true

    @ConfigOption(name = "Auto Updates", desc = "Automatically download new version on each startup")
    @Expose
    @FeatureToggle
    @ConfigEditorBoolean
    var fullAutoUpdates: Boolean = false

    @ConfigOption(name = "Update Stream", desc = "How frequently you want updates for SkySunny")
    @Expose
    @ConfigEditorDropdown
    val updateStream: Property<UpdateStream> = Property.of(UpdateStream.RELEASES)

    @ConfigOption(name = "Used Software", desc = "Information about used software and licenses")
    @Accordion
    @Expose
    val licenses: Licenses = Licenses()

    enum class UpdateStream(private val label: String, val stream: String) {
        NONE("None", "none"),
        BETA("Beta", "beta"),
        RELEASES("Full", "full");

        override fun toString() = label
    }

    class Licenses
    @ConfigOption(name = "MoulConfig", desc = "MoulConfig is available under the LGPL 3.0 License or later version")
    @ConfigEditorButton(buttonText = "Source")
    val moulConfig: Runnable = Runnable { openBrowser("https://github.com/NotEnoughUpdates/MoulConfig") }

    @ConfigOption(name = "NotEnoughUpdates", desc = "NotEnoughUpdates is available under the LGPL 3.0 License or later version")
    @ConfigEditorButton(buttonText = "Source")
    val notEnoughUpdates: Runnable = Runnable { openBrowser("https://github.com/NotEnoughUpdates/NotEnoughUpdates") }

    @ConfigOption(name = "Forge", desc = "Forge is available under the LGPL 3.0 license")
    @ConfigEditorButton(buttonText = "Source")
    val forge: Runnable = Runnable { openBrowser("https://github.com/MinecraftForge/MinecraftForge") }

    @ConfigOption(name = "LibAutoUpdate", desc = "LibAutoUpdate is available under the BSD 2 Clause License")
    @ConfigEditorButton(buttonText = "Source")
    val libAutoUpdate: Runnable = Runnable { openBrowser("https://github.com/nea89o/libautoupdate") }

    @ConfigOption(name = "Mixin", desc = "Mixin is available under the MIT License")
    @ConfigEditorButton(buttonText = "Source")
    val mixin: Runnable = Runnable { openBrowser("https://github.com/SpongePowered/Mixin/") }

    @ConfigOption(name = "DiscordIPC", desc = "DiscordIPC is available under the Apache License 2.0")
    @ConfigEditorButton(buttonText = "GitHub")
    val discordRPC: Runnable = Runnable { openBrowser("https://github.com/jagrosh/DiscordIPC") }
}