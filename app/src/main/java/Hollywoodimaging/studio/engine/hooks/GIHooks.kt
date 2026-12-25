package Hollywoodimaging.studio.engine.hooks

import Hollywoodimaging.studio.engine.events.GIEventBus
import Hollywoodimaging.studio.engine.modules.GIModuleExecutor

object GIHooks {

    fun register() {
        GIEventBus.subscribe { event ->
            println("GI Hook triggered: $event")
            if (event == "ENGINE_READY") {
                GIModuleExecutor.execute()
            }
        }
    }
}
