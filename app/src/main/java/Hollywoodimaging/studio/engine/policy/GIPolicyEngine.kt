package Hollywoodimaging.studio.engine.policy

object GIPolicyEngine {

    private val rules = mutableMapOf<String, Boolean>()

    fun setRule(key: String, allowed: Boolean) {
        rules[key] = allowed
        println("GI Policy: Rule '$key' set to $allowed")
    }

    fun allowed(key: String): Boolean {
        return rules[key] ?: true
    }
}
