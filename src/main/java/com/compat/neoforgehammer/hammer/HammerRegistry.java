package com.compat.neoforgehammer.hammer;

import com.compat.neoforgehammer.NeoForgeHammerMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/** NeoForge Hammer 的方块 / 物品 / 方块实体 / 菜单 / 创造栏 / 网络载荷注册（命名空间 neoforge_hammer）。 */
public final class HammerRegistry {

    public static final String NAME = "neoforge_hammer";

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(NeoForgeHammerMod.MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(NeoForgeHammerMod.MODID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, NeoForgeHammerMod.MODID);
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, NeoForgeHammerMod.MODID);
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, NeoForgeHammerMod.MODID);

    public static final DeferredBlock<NeoForgeHammerBlock> BLOCK = BLOCKS.register(NAME, () ->
            new NeoForgeHammerBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .destroyTime(6.0F)
                    .explosionResistance(1200.0F)
                    .sound(SoundType.ANVIL)
                    .requiresCorrectToolForDrops()
                    .dynamicShape()
                    .noOcclusion()
                    .forceSolidOn()));

    public static final DeferredItem<BlockItem> ITEM = ITEMS.register(NAME, () ->
            new BlockItem(BLOCK.get(), new Item.Properties()));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<NeoForgeHammerBlockEntity>> BLOCK_ENTITY =
            BLOCK_ENTITIES.register(NAME, () ->
                    BlockEntityType.Builder.of(NeoForgeHammerBlockEntity::new, BLOCK.get()).build(null));

    public static final DeferredHolder<MenuType<?>, MenuType<NeoForgeHammerMenu>> MENU = MENUS.register(NAME, () ->
            IMenuTypeExtension.create(NeoForgeHammerMenu::new));

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB = TABS.register("main", () ->
            CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.neoforge_hammer"))
                    .icon(() -> new ItemStack(ITEM.get()))
                    .displayItems((parameters, output) -> output.accept(ITEM.get()))
                    .build());

    private HammerRegistry() {
    }

    public static void register(IEventBus modEventBus) {
        HammerRecipeSources.init();
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        BLOCK_ENTITIES.register(modEventBus);
        MENUS.register(modEventBus);
        TABS.register(modEventBus);
        modEventBus.addListener(HammerRegistry::registerPayloads);
        NeoForgeHammerMod.LOGGER.info("[{}] Registered NeoForge Hammer block/item/block entity/menu/creative tab/payload", NeoForgeHammerMod.MODID);
    }

    private static void registerPayloads(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(
                HammerMoveRecipePayload.TYPE,
                HammerMoveRecipePayload.STREAM_CODEC,
                (payload, context) -> payload.handle(context));
    }
}
