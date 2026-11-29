package com.github.Ringoame196

import org.bukkit.Bukkit
import org.bukkit.ChatColor
import org.bukkit.GameMode
import org.bukkit.Material
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.event.player.PlayerChangedWorldEvent
import org.bukkit.event.player.PlayerJoinEvent
import org.bukkit.event.player.PlayerLoginEvent
import org.bukkit.event.player.PlayerMoveEvent

class Events : Listener {
    @EventHandler
    fun onlogin(e: PlayerJoinEvent) {
        val player = e.player
        Teleport().lobby(player)
        player.scoreboardTags.remove("pvpjoin")
        prefix().set(player)
    }
    @EventHandler
    fun onPlayerChangedWorld(e: PlayerChangedWorldEvent) {
        val player = e.player
        val world = player.world
        if (world.name == "world") { prefix().set(player) }
    }
    @EventHandler
    fun ondamage(e: EntityDamageEvent) {
        val player = e.entity
        if (player !is Player) { return }
        if (player.world.name == "world") {
            e.isCancelled = true
        }
    }
    @EventHandler
    fun onLogin(e: PlayerLoginEvent) {
        val player = e.player
        if (!player.isWhitelisted && !player.isOp) {
            Bukkit.broadcastMessage("${ChatColor.RED}[ホワリス]${player.name}さんのサーバー参加を感知しました")
        }
    }
    @EventHandler
    fun onPlayerMove(e: PlayerMoveEvent) {
        val player = e.player
        val world = player.world.name
        val setY = 2.5
        if (player.gameMode == GameMode.CREATIVE) { return }
        if (player.gameMode == GameMode.SPECTATOR) { return }
        if (world != "world") { return }
        if (player.location.y <= setY && !player.allowFlight && player.location.add(0.0, -1.0, 0.0).block.type == Material.AIR) {
            fly().on(player)
        } else if (player.location.y >= setY + 1 && player.isFlying) {
            fly().off(player)
        }
    }
}
