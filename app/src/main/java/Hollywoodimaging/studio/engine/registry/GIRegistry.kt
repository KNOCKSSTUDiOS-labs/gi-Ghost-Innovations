package Hollywoodimaging.studio.engine.registry

import Hollywoodimaging.studio.engine.modules.GIModuleExecutor

object GIRegistry {

    fun register() {
        println("GI Registry: Registering GI subsystem...")
        GIModuleExecutor.execute()
    }
}
