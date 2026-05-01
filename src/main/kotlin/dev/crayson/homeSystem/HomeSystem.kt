package dev.crayson.homeSystem

import dev.crayson.homeSystem.commands.DeleteHome
import dev.crayson.homeSystem.commands.Home
import dev.crayson.homeSystem.commands.SetHome
import dev.crayson.homeSystem.system.HomeManager
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents
import org.bukkit.plugin.java.JavaPlugin

class HomeSystem : JavaPlugin() {

    companion object {
        lateinit var instance: HomeSystem
            private set
    }

    lateinit var homeManager: HomeManager

    override fun onEnable() {
        instance = this

        saveDefaultConfig()

        homeManager = HomeManager(this).also { it.loadHomes() }


        registerCommands(homeManager)
    }

    override fun onDisable() {
        homeManager.saveHomes()
    }

    private fun registerCommands(homeManager: HomeManager) {
        lifecycleManager.registerEventHandler(LifecycleEvents.COMMANDS) { event ->
            val registrar = event.registrar()

            registrar.register(DeleteHome(homeManager).command)
            registrar.register(Home(homeManager).command)
            registrar.register(SetHome(homeManager).command)
        }
    }
}
