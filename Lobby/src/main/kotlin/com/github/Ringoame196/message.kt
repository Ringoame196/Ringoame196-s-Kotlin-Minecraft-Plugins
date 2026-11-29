package com.github.Ringoame196

import net.md_5.bungee.api.ChatMessageType
import org.bukkit.entity.Player
import java.awt.TextComponent

class message {
    fun sendActionBarMessage(player: Player, message: String) {
        val actionBarMessage = net.md_5.bungee.api.chat.TextComponent(message)
        player.spigot().sendMessage(ChatMessageType.ACTION_BAR, actionBarMessage)
    }
}
