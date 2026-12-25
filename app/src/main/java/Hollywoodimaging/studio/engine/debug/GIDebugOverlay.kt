package Hollywoodimaging.studio.engine.debug

import Hollywoodimaging.studio.engine.events.GIEventBus

object GIDebugOverlay {

    private var visible = false

    fun toggle() {
        visible = !visible
        println("GI Debug Overlay: ${if (visible) "Visible" else "Hidden"}")
    }

    fun bind() {
        GIEventBus.subscribe { event ->
            if (event == "GI_STATUS") {
                println("GI Debug Overlay: Showing GI status...")
            }
        }
    }
}
