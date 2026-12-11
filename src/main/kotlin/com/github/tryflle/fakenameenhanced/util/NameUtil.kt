package com.github.tryflle.fakenameenhanced.util

import net.minecraft.client.Minecraft
import net.minecraft.text.Formatting

object NameUtil {

    @JvmOverloads
    fun replaceString(input: String, stripFormatting: Boolean = false): String? {
        val mc = Minecraft.getInstance()
        val originalName = mc.player?.gameProfile?.name ?: mc.session?.username
        if (!Config.enabled || originalName.isNullOrEmpty()) {
            return input
        }
        if (!input.contains(originalName, ignoreCase = true)) return input

        val replacement = if (stripFormatting) {
            Formatting.strip(Config.entry).orEmpty()
        } else {
            Config.entry
        }
        val regex = Regex(Regex.escape(originalName), RegexOption.IGNORE_CASE)
        return input.replace(regex, Regex.escapeReplacement(replacement))
    }
}
