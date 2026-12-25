package Hollywoodimaging.studio.engine.reload

import Hollywoodimaging.studio.engine.events.GIEventBus
import Hollywoodimaging.studio.engine.modules.GIModuleExecutor

object GIHotReload {

    fun bind() {
        GIEventBus.subscribe { event ->
            if (event == "GI_RELOAD") {
                println("GI Hot Reload: Reloading GI modules...")
                GIModuleExecutor.execute()
            }
        }
    }
}
