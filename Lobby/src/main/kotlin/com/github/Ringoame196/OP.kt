package com.github.Ringoame196

import org.bukkit.ChatColor
import org.bukkit.entity.Player

class OP {
    fun display(player: Player) {
        val name = when (player.uniqueId.toString()) {
            "da9f99dc-5e11-4b11-af0e-328cda6f1dae" -> "${ChatColor.YELLOW}[鯖缶]"
            "1469b95f-9443-42c1-bd06-03c76f2ae028" -> "${ChatColor.YELLOW}[最高権力者]"
            "63caa8eb-0387-4204-87cf-86489dafb971" -> "${ChatColor.YELLOW}[代表戸締まり役]"
            else -> "${ChatColor.AQUA}[ADMIN]"
        } + "${ChatColor.WHITE}${player.name}"
        player.setDisplayName(name)
        player.setPlayerListName(name)
    }
}
