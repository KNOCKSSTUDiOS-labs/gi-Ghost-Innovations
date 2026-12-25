package Hollywoodimaging.studio.engine.modules

import Hollywoodimaging.studio.engine.assets.GIAssetRouter

object GIModuleExecutor {

    fun execute() {
        println("GI Module Executor: Executing GI modules...")
        GIAssetRouter.route()
        // Future: dynamic module execution, script loading, runtime hooks
    }
}
