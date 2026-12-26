package com.ao310.thermal.dt.platform

import android.app.Application

/**
 * Plain Application entry point.
 *
 * The spatial UI runtime is intentionally not launched: this build renders a
 * single planar window whose content is the offline WebView shell declared in
 * LaunchActivity. Keeping the Application hook free of the spatial DSL avoids
 * competing window containers.
 */
class SpatialApplication : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}
