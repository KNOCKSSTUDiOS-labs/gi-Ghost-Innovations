package Hollywoodimaging.studio

import android.app.Application
import Hollywoodimaging.studio.engine.EngineStartup

class MainApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        EngineStartup.init()
    }
}
