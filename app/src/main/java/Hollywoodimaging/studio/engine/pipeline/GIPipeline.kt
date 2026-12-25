package Hollywoodimaging.studio.engine.pipeline

import Hollywoodimaging.studio.gi.GILoader

object GIPipeline {

    fun attach() {
        println("GI Pipeline: Attaching GI modules...")
        GILoader.init()
        // Future: asset routing, module injection, system binding
    }
}
