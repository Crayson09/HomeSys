package dev.crayson.homeSystem.commands

import com.mojang.brigadier.Command
import dev.crayson.homeSystem.system.HomeManager
import io.papermc.paper.command.brigadier.Commands
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.entity.Player

class DeleteHome(private val homeManager: HomeManager) {

    val command =
        Commands.literal("delhome")
            .requires { it.sender is Player }
            .executes { ctx ->
                val player = ctx.source.sender as Player

                when(homeManager.deleteHome(player)) {
                    true -> player.sendMessage(Component.text("Home erfolgreich gelöscht!", NamedTextColor.GREEN))
                    false -> player.sendMessage(Component.text("Du hast aktuell noch kein Home!", NamedTextColor.RED))
                }
                
                Command.SINGLE_SUCCESS
            }
            .build()
}