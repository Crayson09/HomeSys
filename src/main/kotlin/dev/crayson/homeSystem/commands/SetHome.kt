package dev.crayson.homeSystem.commands

import com.mojang.brigadier.Command
import dev.crayson.homeSystem.system.HomeManager
import io.papermc.paper.command.brigadier.Commands
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.entity.Player

class SetHome(private val homeManager: HomeManager) {

    val command =
        Commands.literal("sethome")
            .requires { it.sender is Player }
            .executes { ctx ->
                val player = ctx.source.sender as Player

                homeManager.setHome(player, player.location)

                player.sendMessage(Component.text("Home erfolgreich gesetzt!", NamedTextColor.GREEN))

                Command.SINGLE_SUCCESS
            }
            .build()
}