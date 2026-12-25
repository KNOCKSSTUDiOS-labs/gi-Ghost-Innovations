package Hollywoodimaging.studio.engine.events

object GIEventBus {

    private val listeners = mutableListOf<(String) -> Unit>()

    fun subscribe(listener: (String) -> Unit) {
        listeners.add(listener)
    }

    fun emit(event: String) {
        println("GI EventBus: $event")
        listeners.forEach { it(event) }
    }
}
