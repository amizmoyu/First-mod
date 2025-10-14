package net.zima.tutorialmod.menu;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.items.SlotItemHandler;
import net.zima.tutorialmod.Attachments.ModAttachments;
import org.jetbrains.annotations.NotNull;



public class ExplosionMenu extends AbstractContainerMenu {

    private final ItemStackHandler container;

    public ExplosionMenu(int id, Inventory playerInventory) {
        super(ModMenuTypes.EXPLOSION_MENU.get(), id);

        Player player = playerInventory.player;
        this.container = ModAttachments.getExplosionInventory(player);
        // GUI
        for (int i = 0; i < container.getSlots(); i++) {
            this.addSlot(new SlotItemHandler(container, i, 62 + i * 18, 35));
        }
        // 玩家物品栏
        for (int r = 0; r < 3; ++r) {
            for (int col = 0; col < 9; ++col) {
                this.addSlot(new Slot(playerInventory, col + r * 9 + 9, 8 + col * 18, 84 + r * 18));
            }
        }
        // 快捷栏
        for (int c = 0; c < 9; ++c) {
            this.addSlot(new Slot(playerInventory, c, 8 + c * 18, 142));
        }
    }

    // 始终有效
    @Override
    public boolean stillValid(@NotNull Player player) {
        return true;
    }
    // 禁用快速转移
    @Override
    public @NotNull ItemStack quickMoveStack(@NotNull Player player, int index) {
        return ItemStack.EMPTY;
    }
    // 关闭时同步容器和更新等级
    @Override
    public void removed(Player player) {
        super.removed(player);
        updateLevel(player);
        player.setData(ModAttachments.EXPLOSION_INVENTORY.get(), container);
    }

    // 更新爆炸等级
    private void updateLevel(Player player) {
        ItemStackHandler inv = ModAttachments.getExplosionInventory(player);
        int level = 0;
        for (int i = 0; i < inv.getSlots(); i++) {
            ItemStack stack = inv.getStackInSlot(i);
            if (!stack.isEmpty()) {
                level += getItemExplosionLevel(stack);
            }
        }
        ModAttachments.setExplosionLevel(player, level);
    }

    // 从物品获取爆炸等级
    public static int getItemExplosionLevel(ItemStack stack) {
        var data = stack.get(DataComponents.CUSTOM_DATA);
        if (data != null && data.copyTag().contains("explosion_level")) {
            return data.copyTag().getInt("explosion_level");
        }
        return 0;
    }


}
