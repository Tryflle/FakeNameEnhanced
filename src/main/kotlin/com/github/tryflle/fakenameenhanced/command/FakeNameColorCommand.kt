package com.github.tryflle.fakenameenhanced.command

import net.minecraft.server.command.AbstractCommand
import net.minecraft.server.command.source.CommandSource
import net.minecraft.text.Formatting
import net.minecraft.text.LiteralText

class FakeNameColorCommand : AbstractCommand() {

    override fun getName(): String? {
        return "fakenamecolor"
    }

    override fun getUsage(sender: CommandSource?): String {
        return "Usage: /fakenamecolor <color_code>"
    }

    override fun getRequiredPermissionLevel(): Int {
        return 0
    }

    override fun run(sender: CommandSource?, args: Array<out String?>?) {
        sender?.sendMessage(
            LiteralText(
                Formatting.AQUA.toString() + "These are the chat formatting options that are available:"
                        + "\n" + Formatting.WHITE + " &f - White"
                        + "\n" + Formatting.LIGHT_PURPLE + " &d - Light Purple"
                        + "\n" + Formatting.AQUA + " &b - Aqua"
                        + "\n" + Formatting.GREEN + " &a - Green"
                        + "\n" + Formatting.BLUE + " &9 - Blue"
                        + "\n" + Formatting.YELLOW + " &e - Yellow"
                        + "\n" + Formatting.RED + " &c - Red"
                        + "\n" + Formatting.DARK_GREEN + " &2 - Dark Green"
                        + "\n" + Formatting.DARK_AQUA + " &3 - Dark Aqua"
                        + "\n" + Formatting.DARK_RED + " &4 - Dark Red"
                        + "\n" + Formatting.DARK_PURPLE + " &5 - Dark Purple"
                        + "\n" + Formatting.DARK_BLUE + " &1 - Dark Blue"
                        + "\n" + Formatting.GOLD + " &6 - Gold"
                        + "\n" + Formatting.GRAY + " &7 - Gray"
                        + "\n" + Formatting.DARK_GRAY + " &8 - Dark Gray"
                        + "\n" + Formatting.BLACK + " &0 - Black"
                        + "\n" + Formatting.BOLD + " &l - Bold"
                        + "\n" + Formatting.UNDERLINE + " &n - Underline"
                        + "\n" + Formatting.ITALIC + " &o - Italic"
                        + "\n" + Formatting.STRIKETHROUGH + " &m - Strikethrough"
                        + "\n" + Formatting.RESET + " &r - Reset"
            )
        )
    }
}