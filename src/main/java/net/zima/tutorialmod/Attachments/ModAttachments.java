package net.zima.tutorialmod.Attachments;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.attachment.IAttachmentHolder;
import net.neoforged.neoforge.attachment.IAttachmentSerializer;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.zima.tutorialmod.TutorialMod;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nonnull;

public class ModAttachments {

    private static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
            DeferredRegister.create(
                    net.neoforged.neoforge.registries.NeoForgeRegistries.ATTACHMENT_TYPES,
                    TutorialMod.MOD_ID
            );
    // 爆炸等级
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Integer>> EXPLOSION_LEVEL =
            ATTACHMENTS.register("explosion_level", () ->
                    AttachmentType.<Integer>builder(() -> 0)
                            .serialize(new IAttachmentSerializer<CompoundTag, Integer>() {
                                @Override
                                public CompoundTag write(@Nonnull Integer attachment,
                                                         @Nonnull HolderLookup.Provider provider) {
                                    CompoundTag tag = new CompoundTag();
                                    tag.putInt("value", attachment);
                                    return tag;
                                }

                                @Override
                                public @NotNull Integer read(@Nonnull IAttachmentHolder holder,
                                                             @Nonnull CompoundTag tag,
                                                             @Nonnull HolderLookup.Provider provider) {
                                    return tag.getInt("value");
                                }
                            })
                            .copyOnDeath()
                            .build()
            );

    // 物品存储
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<ItemStackHandler>> EXPLOSION_INVENTORY =
            ATTACHMENTS.register("explosion_inventory", () ->
                    AttachmentType.builder(() -> new ItemStackHandler(3))
                            .serialize(new IAttachmentSerializer<CompoundTag, ItemStackHandler>() {
                                @Override
                                public CompoundTag write(@Nonnull ItemStackHandler handler,
                                                         @Nonnull HolderLookup.Provider provider) {
                                    return handler.serializeNBT(provider);
                                }

                                @Override
                                public @NotNull ItemStackHandler read(@Nonnull IAttachmentHolder holder,
                                                                      @Nonnull CompoundTag tag,
                                                                      @Nonnull HolderLookup.Provider provider) {
                                    ItemStackHandler handler = new ItemStackHandler(3);
                                    handler.deserializeNBT(provider, tag);
                                    return handler;
                                }
                            })
                            .copyOnDeath()
                            .build()
            );


    //读写
    public static int getExplosionLevel(Player player) {
        return player.getData(EXPLOSION_LEVEL.get());
    }
    public static void setExplosionLevel(Player player, int level) {
        player.setData(EXPLOSION_LEVEL.get(), level);
    }

    // 访问物品存储
    public static ItemStackHandler getExplosionInventory(Player player) {
        return player.getData(EXPLOSION_INVENTORY.get());
    }

    public static void register(IEventBus eventBus) { ATTACHMENTS.register(eventBus); }
}
