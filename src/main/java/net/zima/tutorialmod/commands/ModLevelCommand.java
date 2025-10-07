package net.zima.tutorialmod.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.zima.tutorialmod.Attachments.ModAttachments;

public class ModLevelCommand {
    // 注册查看当前等级的指令
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                Commands.literal("explosionlevel")
                        .executes(context -> {
                            CommandSourceStack source = context.getSource();
                            Player player = (Player) source.getEntity();
                            int level = ModAttachments.getExplosionLevel(player);
                            source.sendSuccess(
                                    () -> Component.literal("当前爆炸等级: " + level),
                                    false
                            );
                            return 1;
                        })
        );
    }
}
