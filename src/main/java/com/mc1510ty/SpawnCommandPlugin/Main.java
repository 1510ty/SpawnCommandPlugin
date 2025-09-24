package com.mc1510ty.SpawnCommandPlugin;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

public class Main extends JavaPlugin {
    @Override
    public void onEnable() {
        getLogger().info("MySpawnPluginが有効になりました!");
    }

    @Override
    public void onDisable() {
        getLogger().info("MySpawnPluginが無効になりました!");
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, Command command, @NotNull String label, String @NotNull [] args) {
        if (command.getName().equalsIgnoreCase("spawn")) {
            if (!(sender instanceof Player player)) {
                sender.sendMessage("このコマンドはプレイヤー専用です。");
                return true;
            }

            // メインワールドを取得
            World world = Bukkit.getWorlds().getFirst();
            Location spawnLocation = world.getSpawnLocation();

            // プレイヤーをスポーン地点にテレポート
            player.teleport(spawnLocation);
            player.sendMessage("初期スポーンにテレポートしました!");
            return true;
        }
        return false;
    }
}