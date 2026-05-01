package dev.crayson.homeSystem.commands

import com.mojang.brigadier.Command
import dev.crayson.homeSystem.system.HomeManager
import io.papermc.paper.command.brigadier.Commands
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.entity.Player

class Home(private val homeManager: HomeManager) {

    val command =
        Commands.literal("home")
            .requires { it.sender is Player }
            .executes { ctx ->
                val player = ctx.source.sender as Player

                val loc = homeManager.getHome(player)

                if (loc == null) {
                    player.sendMessage(Component.text("Du hast aktuell kein Home!", NamedTextColor.RED))
                    return@executes 0
                }

                player.teleport(loc)
                player.sendMessage(Component.text("Erfolgreich zum Home teleportiert!", NamedTextColor.GREEN))

                Command.SINGLE_SUCCESS
            }
            .build()
}