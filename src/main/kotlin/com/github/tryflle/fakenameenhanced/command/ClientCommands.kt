package com.github.tryflle.fakenameenhanced.command

import com.mojang.brigadier.Command
import com.mojang.brigadier.CommandDispatcher
import com.mojang.brigadier.arguments.StringArgumentType
import com.mojang.brigadier.builder.LiteralArgumentBuilder
import com.mojang.brigadier.builder.RequiredArgumentBuilder
import com.mojang.brigadier.exceptions.CommandSyntaxException
import net.minecraft.server.command.AbstractCommand
import net.minecraft.server.command.source.CommandSource
import net.minecraft.text.Formatting
import net.minecraft.text.LiteralText

object ClientCommands {

    private val dispatcher = CommandDispatcher<CommandSource>()

    fun register(command: AbstractCommand) {
        val name = command.name ?: return
        dispatcher.register(
            LiteralArgumentBuilder.literal<CommandSource>(name)
                .executes { ctx ->
                    command.run(ctx.source, emptyArray())
                    Command.SINGLE_SUCCESS
                }
                .then(
                    RequiredArgumentBuilder.argument<CommandSource, String>(
                        "args",
                        StringArgumentType.greedyString()
                    ).executes { ctx ->
                        val rawArgs = StringArgumentType.getString(ctx, "args").trim()
                        val args = if (rawArgs.isEmpty()) emptyArray() else rawArgs.split(" ").toTypedArray()
                        command.run(ctx.source, args)
                        Command.SINGLE_SUCCESS
                    }
                )
        )
    }

    fun dispatch(message: String, source: CommandSource): Boolean {
        if (!message.startsWith("/")) return false
        val input = message.substring(1).trimStart()
        if (input.isEmpty()) return false

        val commandName = input.substringBefore(' ')
        if (dispatcher.root.getChild(commandName) == null) return false

        try {
            dispatcher.execute(input, source)
        } catch (e: CommandSyntaxException) {
            source.sendMessage(LiteralText("${Formatting.RED}${e.message}"))
        }
        return true
    }
}
