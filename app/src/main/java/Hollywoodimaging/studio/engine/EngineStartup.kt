package Hollywoodimaging.studio.engine

import Hollywoodimaging.studio.engine.registry.GIRegistry
import Hollywoodimaging.studio.engine.events.GIEventBus
import Hollywoodimaging.studio.engine.hooks.GIHooks
import Hollywoodimaging.studio.engine.debug.GIDebugOverlay
import Hollywoodimaging.studio.engine.reload.GIHotReload
import Hollywoodimaging.studio.engine.telemetry.GITelemetry
import Hollywoodimaging.studio.engine.services.GIServiceManager
import Hollywoodimaging.studio.engine.orchestrator.GIOrchestrator
import Hollywoodimaging.studio.engine.autonomy.GIAutonomy
import Hollywoodimaging.studio.engine.policy.GIPolicyEngine
import Hollywoodimaging.studio.engine.adaptive.GIAdaptiveIntelligence

object EngineStartup {

    fun init() {
        GIPolicyEngine.setRule("auto_execute", true)
        GIAutonomy.enable()
        GIAdaptiveIntelligence.enable()
        GIHooks.register()
        GIDebugOverlay.bind()
        GIHotReload.bind()
        GITelemetry.bind()
        GIServiceManager.start()
        GIOrchestrator.start()
        GIRegistry.register()
        GIEventBus.emit("ENGINE_READY")
        println("Engine Startup Complete")
    }
}
