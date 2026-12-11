package com.github.tryflle.fakenameenhanced.command

import com.github.tryflle.fakenameenhanced.util.Config
import net.minecraft.client.Minecraft
import net.minecraft.server.command.AbstractCommand
import net.minecraft.server.command.source.CommandSource
import net.minecraft.text.Formatting
import net.minecraft.text.LiteralText

class FakeNameCommand : AbstractCommand() {

    private val colorMap = hashMapOf(
        Pair("&f", Formatting.WHITE.toString()),
        Pair("&d", Formatting.LIGHT_PURPLE.toString()),
        Pair("&b", Formatting.AQUA.toString()),
        Pair("&a", Formatting.GREEN.toString()),
        Pair("&9", Formatting.BLUE.toString()),
        Pair("&e", Formatting.YELLOW.toString()),
        Pair("&c", Formatting.RED.toString()),
        Pair("&7", Formatting.GRAY.toString()),
        Pair("&8", Formatting.DARK_GRAY.toString()),
        Pair("&0", Formatting.BLACK.toString()),
        Pair("&l", Formatting.BOLD.toString()),
        Pair("&n", Formatting.UNDERLINE.toString()),
        Pair("&o", Formatting.ITALIC.toString()),
        Pair("&m", Formatting.STRIKETHROUGH.toString()),
        Pair("&r", Formatting.RESET.toString()),
        Pair("&6", Formatting.GOLD.toString()),
        Pair("&2", Formatting.DARK_GREEN.toString()),
        Pair("&3", Formatting.DARK_AQUA.toString()),
        Pair("&4", Formatting.DARK_RED.toString()),
        Pair("&5", Formatting.DARK_PURPLE.toString()),
        Pair("&1", Formatting.DARK_BLUE.toString())
        )

    override fun getName(): String {
        return "fakename"
    }

    override fun getUsage(sender: CommandSource): String {
        return "/fakename name"
    }

    override fun getRequiredPermissionLevel(): Int {
        return 0
    }

    override fun run(sender: CommandSource?, args: Array<out String?>?) {
        if (args != null && args.isEmpty()) {
            Config.enabled = false
            Config.save()
            Minecraft.getInstance()?.player?.addMessage(LiteralText(Formatting.LIGHT_PURPLE.toString() + "Disabled FakeNameEnhanced"))
        } else {
            Config.enabled = true
            var replaceString = args?.joinToString(" ") ?: "something died"
            for ((code, formatting) in colorMap) {
                replaceString = replaceString.replace(code, formatting)
            }
            Config.entry = replaceString
            Config.save()
            Minecraft.getInstance()?.player?.addMessage(LiteralText(Formatting.LIGHT_PURPLE.toString() + "Enabled FakeNameEnhanced with name: " + replaceString))
        }
    }
}