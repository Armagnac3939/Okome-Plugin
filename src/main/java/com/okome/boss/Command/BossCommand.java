package com.okome.boss.Command;

import com.okome.boss.Manager.KnightManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class KnightCommand implements CommandExecutor {
    private final KnightManager knightManager;

    public KnightCommand(KnightManager knightManager) {
        this.knightManager = knightManager;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("§cこのコマンドはプレイヤーのみ実行可能です。");
            return true;
        }

        if (!player.hasPermission("okome.admin")) {
            player.sendMessage("§c権限がありません。");
            return true;
        }

        // 引数で動作を分けることも可能ですが、まずは単純召喚のみ
        player.sendMessage("§e§l[!] 咆哮の騎士を召喚しています...");

        // プレイヤーの足元にスポーン
        knightManager.spawnMeikyoKnight(player.getLocation());

        player.sendMessage("§a§l[✔] 召喚完了。");
        return true;
    }
}