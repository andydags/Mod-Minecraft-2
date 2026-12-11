package com.questmods.capstone;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(Capstone.MODID)
public class Capstone {
    public static final String MODID = "capstone";

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    private static Item.Properties relic() {
        return new Item.Properties().rarity(Rarity.EPIC).stacksTo(16).fireResistant();
    }

    // 1. Vanilla end-game
    public static final DeferredItem<Item> STARFORGED_HEART =
            ITEMS.registerItem("starforged_heart", QuestRelicItem::new, relic());
    // 2. Create + addons
    public static final DeferredItem<Item> CLOCKWORK_PARAGON =
            ITEMS.registerItem("clockwork_paragon", QuestRelicItem::new, relic());
    // 3. Apotheosis
    public static final DeferredItem<Item> ASCENDANT_SIGIL =
            ITEMS.registerItem("ascendant_sigil", QuestRelicItem::new, relic());
    // 4. Cooking mods
    public static final DeferredItem<Item> ETERNAL_BANQUET =
            ITEMS.registerItem("eternal_banquet", QuestRelicItem::new, relic());
    // 5. Dimensions
    public static final DeferredItem<Item> WORLDWEAVERS_ORB =
            ITEMS.registerItem("worldweavers_orb", QuestRelicItem::new, relic());

    // Final capstone block
    public static final DeferredBlock<Block> QUESTBOUND_NEXUS = BLOCKS.registerSimpleBlock(
            "questbound_nexus",
            BlockBehaviour.Properties.of()
                    .strength(50.0F, 1200.0F)
                    .requiresCorrectToolForDrops()
                    .lightLevel(state -> 12)
                    .sound(SoundType.AMETHYST));
    public static final DeferredItem<net.minecraft.world.item.BlockItem> QUESTBOUND_NEXUS_ITEM =
            ITEMS.registerSimpleBlockItem("questbound_nexus", QUESTBOUND_NEXUS,
                    new Item.Properties().rarity(Rarity.EPIC).fireResistant());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CAPSTONE_TAB =
            TABS.register("capstone", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + MODID))
                    .icon(() -> QUESTBOUND_NEXUS_ITEM.get().getDefaultInstance())
                    .displayItems((params, output) -> {
                        output.accept(STARFORGED_HEART.get());
                        output.accept(CLOCKWORK_PARAGON.get());
                        output.accept(ASCENDANT_SIGIL.get());
                        output.accept(ETERNAL_BANQUET.get());
                        output.accept(WORLDWEAVERS_ORB.get());
                        output.accept(QUESTBOUND_NEXUS_ITEM.get());
                    })
                    .build());

    public Capstone(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
        BLOCKS.register(modEventBus);
        TABS.register(modEventBus);
    }
}
