package com.github.Ringoame196

import org.bukkit.ChatColor
import org.bukkit.Sound
import org.bukkit.entity.Player

class fly {
    fun on(player: Player) {
        player.allowFlight = true
        player.isFlying = true
        player.playSound(player, Sound.BLOCK_STONE_BUTTON_CLICK_ON, 1f, 1f)
        message().sendActionBarMessage(player, "${ChatColor.YELLOW}フライ許可")
    }
    fun off(player: Player) {
        player.allowFlight = false
        player.isFlying = false
        player.playSound(player, Sound.BLOCK_STONE_BUTTON_CLICK_OFF, 1f, 1f)
        message().sendActionBarMessage(player, "${ChatColor.RED}フライオフ")
    }
}
