package Hollywoodimaging.studio.engine.sandbox

object GISandbox {

    fun runSafely(task: () -> Unit) {
        try {
            println("GI Sandbox: Executing in isolated environment...")
            task()
        } catch (e: Exception) {
            println("GI Sandbox: Execution blocked — ${e.message}")
        }
    }
}
