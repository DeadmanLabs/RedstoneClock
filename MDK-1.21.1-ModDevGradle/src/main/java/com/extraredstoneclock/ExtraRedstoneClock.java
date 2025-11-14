package com.extraredstoneclock;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(ExtraRedstoneClock.MODID)
public class ExtraRedstoneClock {
    public static final String MODID = "extraredstoneclock";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    public static final DeferredBlock<RedstoneClockBlock> REDSTONE_CLOCK = BLOCKS.register("redstone_clock",
        () -> new RedstoneClockBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(0.5f)));

    public static final DeferredItem<BlockItem> REDSTONE_CLOCK_ITEM = ITEMS.registerSimpleBlockItem("redstone_clock", REDSTONE_CLOCK);

    public ExtraRedstoneClock(IEventBus modEventBus, ModContainer modContainer) {
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);

        modEventBus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.REDSTONE_BLOCKS) {
            event.accept(REDSTONE_CLOCK_ITEM);
        }
    }
}
