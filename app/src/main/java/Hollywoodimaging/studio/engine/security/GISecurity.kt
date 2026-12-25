package Hollywoodimaging.studio.engine.security

import Hollywoodimaging.studio.engine.sandbox.GISandbox

object GISecurity {

    fun validate(module: String): Boolean {
        println("GI Security: Validating module '$module'...")
        return module.isNotBlank() && !module.contains("..")
    }

    fun execute(module: String, action: () -> Unit) {
        if (!validate(module)) {
            println("GI Security: Module rejected — invalid or unsafe")
            return
        }

        GISandbox.runSafely(action)
    }
}
