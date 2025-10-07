package net.zima.tutorialmod.commands;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.SimpleMenuProvider;
import net.zima.tutorialmod.menu.ExplosionMenu;

public class ModGuiCommand {
    //注册打开gui的指令
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                Commands.literal("explosiongui")
                        .executes(context -> {
                            CommandSourceStack source = context.getSource();
                                Player player = (Player) source.getEntity();
                                player.openMenu(new SimpleMenuProvider(
                                        (syncId, inv, p) -> new ExplosionMenu(syncId, inv),
                                        Component.literal("放入提升爆炸等级的物品")
                                ));
                            return 1;
                        })
        );
    }


}
