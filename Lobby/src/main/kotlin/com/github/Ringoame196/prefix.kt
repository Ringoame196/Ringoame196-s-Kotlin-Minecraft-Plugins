package com.github.Ringoame196

import org.bukkit.ChatColor
import org.bukkit.entity.Player

class prefix {
    fun set(player: Player) {
        if (player.isOp) { OP().display(player) } else {
            val name = "${ChatColor.GREEN}[参加者]${ChatColor.WHITE}${player.name}"
            player.setDisplayName(name)
            player.setPlayerListName(name)
        }
    }
}
