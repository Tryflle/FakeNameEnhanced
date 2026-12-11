package com.github.tryflle.fakenameenhanced.compat

import com.github.tryflle.fakenameenhanced.util.Config
import org.polyfrost.oneconfig.api.toggle.v1.ModToggle

class FakeNameEnhancedToggle : ModToggle {

    override fun isEnabled(): Boolean = Config.enabled

    override fun setEnabled(enabled: Boolean) {
        Config.enabled = enabled
    }
}