package com.github.Ringoame196

import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.entity.Player

class Teleport {
    fun lobby(player: Player) {
        val world = Bukkit.getWorld("world")
        val location = Location(world, -12.5, 6.0, 5.5, -180f, 0.0f)
        player.teleport(location)
    }
}
