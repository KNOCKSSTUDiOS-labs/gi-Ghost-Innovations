package Hollywoodimaging.studio.engine.autonomy

import Hollywoodimaging.studio.engine.events.GIEventBus
import Hollywoodimaging.studio.engine.policy.GIPolicyEngine
import Hollywoodimaging.studio.engine.modules.GIModuleExecutor

object GIAutonomy {

    fun enable() {
        println("GI Autonomy: Autonomous mode enabled")

        GIEventBus.subscribe { event ->
            if (event == "ENGINE_READY" && GIPolicyEngine.allowed("auto_execute")) {
                println("GI Autonomy: Auto-executing GI modules...")
                GIModuleExecutor.execute()
            }
        }
    }
}
