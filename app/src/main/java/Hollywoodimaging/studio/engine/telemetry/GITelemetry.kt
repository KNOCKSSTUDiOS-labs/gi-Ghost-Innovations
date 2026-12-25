package Hollywoodimaging.studio.engine.telemetry

import Hollywoodimaging.studio.engine.events.GIEventBus

object GITelemetry {

    private var reloadCount = 0

    fun bind() {
        GIEventBus.subscribe { event ->
            when (event) {
                "GI_RELOAD" -> {
                    reloadCount++
                    println("GI Telemetry: Reload count = $reloadCount")
                }
                "GI_STATUS" -> {
                    println("GI Telemetry: Current reload count = $reloadCount")
                }
            }
        }
    }
}
