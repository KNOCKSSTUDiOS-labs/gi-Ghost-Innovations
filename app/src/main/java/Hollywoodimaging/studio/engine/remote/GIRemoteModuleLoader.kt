package Hollywoodimaging.studio.engine.remote

import Hollywoodimaging.studio.engine.cloud.GICloudBridge

object GIRemoteModuleLoader {

    fun load(url: String): String? {
        println("GI Remote Loader: Loading module from $url")
        return GICloudBridge.fetch(url)
    }
}
