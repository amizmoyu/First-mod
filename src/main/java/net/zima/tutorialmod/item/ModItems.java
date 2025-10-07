package net.zima.tutorialmod.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.CustomData;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.zima.tutorialmod.TutorialMod;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TutorialMod.MOD_ID);

    //添加物品
    public static final DeferredItem<Item> BISMUTH = ITEMS.register("bismuth",
            ()-> new Item(new Item.Properties()));

    public static final DeferredItem<Item> RAW_BISMUTH = ITEMS.register("raw_bismuth",
            ()-> new Item(new Item.Properties()));

    public static final DeferredItem<Item> EXPLOSION_GEM = ITEMS.register("explosion_gem",
            () -> new Item(new Item.Properties()
                    .component(DataComponents.CUSTOM_DATA, explosionLoreData(2))
            ));
    public static final DeferredItem<Item> EXPLOSION_CORE = ITEMS.register("explosion_core",
            () -> new Item(new Item.Properties()
                    .component(DataComponents.CUSTOM_DATA, explosionLoreData(3))
            ));
    public static final DeferredItem<Item> EXPLOSION_BOOK = ITEMS.register("explosion_book",
            () -> new Item(new Item.Properties()
                    .component(DataComponents.CUSTOM_DATA, explosionLoreData(4))
            ));

   //初始化爆炸lore
   private static CustomData explosionLoreData(int level) {
       String line = "爆炸等级: +" + level;
       String json = "{\"text\":\"" + line + "\"}"; // JSON拼接

       ListTag loreList = new ListTag();
       loreList.add(StringTag.valueOf(json));

       CompoundTag display = new CompoundTag();
       display.put("Lore", loreList);

       CompoundTag root = new CompoundTag();
       root.put("display", display);

       return CustomData.of(root);
   }

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
