package Hollywoodimaging.studio.engine.console

import Hollywoodimaging.studio.engine.events.GIEventBus

object GIConsole {

    fun run(command: String) {
        println("GI Console Command: $command")

        when (command.lowercase()) {
            "reload" -> GIEventBus.emit("GI_RELOAD")
            "status" -> GIEventBus.emit("GI_STATUS")
            "modules" -> GIEventBus.emit("GI_LIST_MODULES")
            else -> println("Unknown GI command: $command")
        }
    }
}
