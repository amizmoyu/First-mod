package net.zima.tutorialmod.Attachments;
//本想包名大写改小写，结果重构之后出现了神秘崩溃
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.attachment.IAttachmentSerializer;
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
                                //序列化
                                @Override
                                public CompoundTag write(@Nonnull Integer attachment,
                                                         @Nonnull net.minecraft.core.HolderLookup.Provider provider) {
                                    CompoundTag tag = new CompoundTag();
                                    tag.putInt("explosion_level", attachment);
                                    return tag;
                                }
                                //反序列化
                                @Override
                                public @NotNull Integer read(@Nonnull net.neoforged.neoforge.attachment.IAttachmentHolder holder,
                                                             @Nonnull CompoundTag tag,
                                                             @Nonnull net.minecraft.core.HolderLookup.Provider provider) {
                                    return tag.contains("explosion_level") ? tag.getInt("explosion_level") : 0;
                                }
                            })
                            .copyOnDeath()
                            .build()
            );

    // 物品存储
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<SimpleContainer>> EXPLOSION_INVENTORY =
            ATTACHMENTS.register("explosion_inventory", () ->
                    AttachmentType.builder(() -> new SimpleContainer(3))

                            .serialize(new IAttachmentSerializer<CompoundTag, SimpleContainer>() {
                                //序列化
                                @Override
                                public CompoundTag write(SimpleContainer container,
                                                         net.minecraft.core.HolderLookup.Provider provider) {
                                    CompoundTag tag = new CompoundTag();
                                    for (int i = 0; i < container.getContainerSize(); i++) {
                                        ItemStack stack = container.getItem(i);
                                        if (!stack.isEmpty()) {
                                            tag.put("slot_" + i, stack.save(provider));
                                        }
                                    }
                                    return tag;
                                }
                                //反序列化
                                @Override
                                public SimpleContainer read(net.neoforged.neoforge.attachment.IAttachmentHolder holder,
                                                            CompoundTag tag,
                                                            net.minecraft.core.HolderLookup.Provider provider) {
                                    SimpleContainer container = new SimpleContainer(3);
                                    for (int i = 0; i < 3; i++) {
                                        if (tag.contains("slot_" + i)) {
                                            container.setItem(i,
                                                    ItemStack.parse(provider, tag.getCompound("slot_" + i))
                                                            .orElse(ItemStack.EMPTY));
                                        }
                                    }
                                    return container;
                                }
                            })
                            .copyOnDeath()
                            .build()
            );

    //读写
    public static int getExplosionLevel(net.minecraft.world.entity.player.Player player) {
        return player.getData(EXPLOSION_LEVEL.get());
    }
    public static void setExplosionLevel(net.minecraft.world.entity.player.Player player, int level) {
        player.setData(EXPLOSION_LEVEL.get(), level);
    }

    // 访问物品存储
    public static SimpleContainer getExplosionInventory(net.minecraft.world.entity.player.Player player) {
        return player.getData(EXPLOSION_INVENTORY.get());
    }
    public static void register(IEventBus eventBus) {
        ATTACHMENTS.register(eventBus);
    }
}
