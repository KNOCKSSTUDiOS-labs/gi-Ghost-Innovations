package Hollywoodimaging.studio.gi

import Hollywoodimaging.studio.GIConfig

object GILoader {

    val repo: String
        get() = GIConfig.ghostInnovationsRepo

    fun init() {
        println("GI Loaded from: $repo")
        // Future: dynamic module loading, asset injection, engine hooks
    }
}
