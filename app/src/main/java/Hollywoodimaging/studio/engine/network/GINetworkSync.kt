package Hollywoodimaging.studio.engine.network

import Hollywoodimaging.studio.GIConfig
import java.net.HttpURLConnection
import java.net.URL

object GINetworkSync {

    fun pingRepo(): Boolean {
        return try {
            val url = URL(GIConfig.ghostInnovationsRepo)
            val conn = url.openConnection() as HttpURLConnection
            conn.requestMethod = "GET"
            conn.connectTimeout = 3000
            conn.readTimeout = 3000
            conn.responseCode == 200
        } catch (e: Exception) {
            false
        }
    }
}
