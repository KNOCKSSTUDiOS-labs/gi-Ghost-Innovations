package Hollywoodimaging.studio.engine.orchestrator

import Hollywoodimaging.studio.engine.remote.GIRemoteModuleLoader
import Hollywoodimaging.studio.engine.modules.GIModuleExecutor
import Hollywoodimaging.studio.engine.events.GIEventBus

object GIOrchestrator {

    fun start() {
        println("GI Orchestrator: Starting GI orchestration...")

        GIEventBus.subscribe { event ->
            when (event) {
                "GI_REMOTE_EXEC" -> {
                    println("GI Orchestrator: Executing remote module...")
                    val result = GIRemoteModuleLoader.load("https://example.com/gi/module")
                    println("GI Orchestrator: Remote module result = $result")
                }
                "GI_EXEC_LOCAL" -> {
                    println("GI Orchestrator: Executing local GI modules...")
                    GIModuleExecutor.execute()
                }
            }
        }
    }
}
