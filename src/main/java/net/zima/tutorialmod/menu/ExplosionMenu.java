package net.zima.tutorialmod.menu;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.zima.tutorialmod.Attachments.ModAttachments;
import org.jetbrains.annotations.NotNull;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExplosionMenu extends AbstractContainerMenu {

    private final SimpleContainer container;

    public ExplosionMenu(int id, Inventory playerInventory) {
        super(ModMenuTypes.EXPLOSION_MENU.get(), id);

        Player player = playerInventory.player;
        this.container = ModAttachments.getExplosionInventory(player);
        // GUI槽
        for (int i = 0; i < 3; i++) {
            this.addSlot(new Slot(container, i, 62 + i * 18, 35));
        }
        // 物品栏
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
    //始终开启
    @Override
    public boolean stillValid(@NotNull Player player) {
        return true;
    }
    //禁用快速转移
    @Override
    public @NotNull ItemStack quickMoveStack(@NotNull Player player, int index) {
        return ItemStack.EMPTY;
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        //关闭时更新
        updateLevel(player);
        //同步容器状态
        player.setData(ModAttachments.EXPLOSION_INVENTORY.get(), container);
    }

    private void updateLevel(Player player) {
        SimpleContainer inv = ModAttachments.getExplosionInventory(player);
        int Level = 0;
        for (int i = 0; i < inv.getContainerSize(); i++) {
            ItemStack stack = inv.getItem(i);
            if (!stack.isEmpty()) {
                Level += getLevel(stack);
            }
        }
        //更新
        ModAttachments.setExplosionLevel(player, Level);
    }
    //获取总值
    private int getLevel(ItemStack stack) {
        CompoundTag display = getDisplayTag(stack);
        if (display != null && display.contains("Lore")) {
            var lore = display.getList("Lore", 8);//TAG_String
            Pattern p = Pattern.compile("([+-]?\\d+)");
            for (int i = 0; i < lore.size(); i++) {
                String text = lore.getString(i);
                if (text.contains("爆炸等级") ) {
                    Matcher m = p.matcher(text);
                    if (m.find()) {
                        try {
                            return Integer.parseInt(m.group(1));
                        } catch (NumberFormatException ignored) {}
                    }
                }
            }
        }

        return 0;
    }

    //读物品
    private CompoundTag getDisplayTag(ItemStack stack) {
        CustomData customData = stack.get(DataComponents.CUSTOM_DATA);
        if (customData == null) return null;
        CompoundTag tag = customData.copyTag();
        if (!tag.contains("display")) return null;
        return tag.getCompound("display");
    }


}
