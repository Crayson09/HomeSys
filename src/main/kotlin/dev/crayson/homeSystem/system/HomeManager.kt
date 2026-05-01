package dev.crayson.homeSystem.system

import org.bukkit.Location
import org.bukkit.entity.Player
import org.bukkit.plugin.java.JavaPlugin
import java.util.UUID

class HomeManager(private val plugin: JavaPlugin) {

    private val homes = mutableMapOf<UUID, Location>()

    private val config = plugin.config

    fun loadHomes() {
        val section = config.getConfigurationSection("homes") ?: return

        for (key in section.getKeys(false)) {
            val uuid = runCatching { UUID.fromString(key) }.getOrNull() ?: continue
            val loc = section.getLocation(key)

            if (loc != null) {
                homes[uuid] = loc
            }
        }
    }

    fun saveHomes() {
        config.set("homes", null)

        for ((uuid, loc) in homes) {
            config.set("homes.$uuid", loc)
        }
        plugin.saveConfig()
    }

    fun setHome(player: Player, loc: Location) {
        homes[player.uniqueId] = loc
    }

    fun deleteHome(player: Player): Boolean {
        return homes.remove(player.uniqueId) != null
    }

    fun getHome(player: Player): Location? = homes[player.uniqueId]
}