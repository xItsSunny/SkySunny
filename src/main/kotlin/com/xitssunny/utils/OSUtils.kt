package com.xitssunny.utils

import java.awt.Desktop
import java.net.URI

object OSUtils {

    @JvmStatic
    fun openBrowser(url: String) {
        val desktopSupported = Desktop.isDesktopSupported()
        val supportedActionBrowser = Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)
        if (desktopSupported && supportedActionBrowser) {
                Desktop.getDesktop().browse(URI(url))
        }
    }
}