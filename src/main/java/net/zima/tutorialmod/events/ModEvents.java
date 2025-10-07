package net.zima.tutorialmod.events;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.zima.tutorialmod.Attachments.ModAttachments;
import net.zima.tutorialmod.block.ModBlocks;
import net.zima.tutorialmod.commands.ModGuiCommand;
import net.zima.tutorialmod.commands.ModLevelCommand;

public class ModEvents {
    // 注册指令
    @SubscribeEvent
    public static void RegisterCommands(RegisterCommandsEvent event) {
        ModLevelCommand.register(event.getDispatcher());
        ModGuiCommand.register(event.getDispatcher());
    }


    //监听右键方块
    @SubscribeEvent
    public static void RightClick(PlayerInteractEvent.RightClickBlock event) {
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        BlockState state = level.getBlockState(pos);
        if (level.isClientSide()) return;
        if (!state.is(ModBlocks.EXPLOSION_BLOCK.get())) return;
        Player player = event.getEntity();

        int explosionLevel = ModAttachments.getExplosionLevel(player);

        float basePower = 2.0F;
        float power = basePower + (explosionLevel * 0.5F);
        double radius = power;

        //创建爆炸
        Explosion explosion = level.explode(
                player,
                pos.getX() + 0.5,
                pos.getY() + 0.5,
                pos.getZ() + 0.5,
                power,
                false,
                Level.ExplosionInteraction.BLOCK
        );

        float baseDamage = 1F + (explosionLevel * 1F);
        var aabb = new AABB(
                pos.getX() - radius,
                pos.getY() - radius,
                pos.getZ() - radius,
                pos.getX() + radius,
                pos.getY() + radius,
                pos.getZ() + radius
        );

        level.getEntities(player, aabb).forEach(entity -> {
            if (entity != player) {
                entity.hurt(level.damageSources().explosion(explosion), baseDamage);
            }
        });
        // 移除方块
        level.removeBlock(pos, false);

        // 本次右键结束
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS);

    }
}