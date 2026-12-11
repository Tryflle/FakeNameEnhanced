package com.github.tryflle.fakenameenhanced

import com.github.tryflle.fakenameenhanced.command.ClientCommands
import com.github.tryflle.fakenameenhanced.command.FakeNameColorCommand
import com.github.tryflle.fakenameenhanced.command.FakeNameCommand
import com.github.tryflle.fakenameenhanced.util.Config
import net.ornithemc.osl.entrypoints.api.client.ClientModInitializer

class FakeNameEnhanced : ClientModInitializer {

    override fun initClient() {
        Config.load()
        ClientCommands.register(FakeNameCommand())
        ClientCommands.register(FakeNameColorCommand())
    }
}
