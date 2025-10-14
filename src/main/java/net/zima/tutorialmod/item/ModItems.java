package net.zima.tutorialmod.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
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
                    .component(DataComponents.CUSTOM_DATA, explosionLevel(2))
            ));
    public static final DeferredItem<Item> EXPLOSION_CORE = ITEMS.register("explosion_core",
            () -> new Item(new Item.Properties()
                    .component(DataComponents.CUSTOM_DATA, explosionLevel(3))
            ));
    public static final DeferredItem<Item> EXPLOSION_BOOK = ITEMS.register("explosion_book",
            () -> new Item(new Item.Properties()
                    .component(DataComponents.CUSTOM_DATA, explosionLevel(4))
            ));


    private static CustomData explosionLevel(int level) {
        CompoundTag tag = new CompoundTag();
        tag.putInt("explosion_level", level);
        return CustomData.of(tag);
    }

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
