package net.redchujelly.cluttered;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.EntitySleepEvents;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.component.Compostable;
import net.minecraft.world.level.block.AbstractBedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.redchujelly.cluttered.block.multiblock.MultiblockBedBlock;
import net.redchujelly.cluttered.platform.BusGroup;
import net.redchujelly.cluttered.platform.RegistryObject;
import net.redchujelly.cluttered.setup.BlockRegistration;
import net.redchujelly.cluttered.setup.ChestLootRegistration;
import net.redchujelly.cluttered.setup.CreativeTabRegistration;
import net.redchujelly.cluttered.setup.EntityTypeRegistration;
import net.redchujelly.cluttered.setup.FoliagePlacerTypeRegistration;
import net.redchujelly.cluttered.setup.ItemRegistration;
import net.redchujelly.cluttered.setup.SoundRegistration;
import net.redchujelly.cluttered.setup.TileEntityRegistration;
import net.redchujelly.cluttered.setup.TreeDecoratorTypeRegistration;
import net.redchujelly.cluttered.setup.TrunkPlacerTypeRegistration;
import org.slf4j.Logger;

public class Cluttered implements ModInitializer {
    public static final String MODID = "cluttered";

    private static final Logger LOGGER = LogUtils.getLogger();

    // 7.5% chance, defined in data/cluttered/context_int_provider because no vanilla provider matches it.
    private static final ResourceKey<ContextIntProvider> COMPOSTABLE_FLOWERING_CARPET = ResourceKey.create(
            Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath(MODID, "compostable/flowering_carpet"));

    @Override
    public void onInitialize() {
        BusGroup eventBus = BusGroup.INSTANCE;

        SoundRegistration.register(eventBus);
        ItemRegistration.register(eventBus);
        BlockRegistration.register(eventBus);
        TileEntityRegistration.register(eventBus);
        EntityTypeRegistration.register(eventBus);
        TrunkPlacerTypeRegistration.register(eventBus);
        FoliagePlacerTypeRegistration.register(eventBus);
        TreeDecoratorTypeRegistration.register(eventBus);
        CreativeTabRegistration.register(eventBus);

        ItemRegistration.registerFabricContent();
        BlockRegistration.registerFabricContent();
        ChestLootRegistration.register();
        commonSetup();
        LOGGER.info("Loaded Cluttered Fabric port");
    }

    private void commonSetup() {
        // Fabric API only looks for a wake-up position next to an AbstractBedBlock, so Cluttered beds have to ask for it here.
        EntitySleepEvents.MODIFY_WAKE_UP_POSITION.register((sleeper, pos, state, wakeUpPos) -> {
            if (wakeUpPos != null || !(state.getBlock() instanceof MultiblockBedBlock)) {
                return wakeUpPos;
            }
            return AbstractBedBlock.findStandUpPosition(sleeper.getType(), sleeper.level(), pos, state.getValue(MultiblockBedBlock.FACING), sleeper.getYRot()).orElse(null);
        });
        DefaultItemComponentEvents.MODIFY.register(context -> {
            setCompostable(context, BlockRegistration.WILLOW_LEAVES, ContextIntProviders.COMPOSTABLE_LOW);
            setCompostable(context, BlockRegistration.FLOWERING_CARPET_WILLOW, COMPOSTABLE_FLOWERING_CARPET);
            setCompostable(context, BlockRegistration.WILLOW_SAPLING, ContextIntProviders.COMPOSTABLE_LOW);
            setCompostable(context, BlockRegistration.WILLOW_VINES, ContextIntProviders.COMPOSTABLE_LOW_MEDIUM);
            setCompostable(context, BlockRegistration.POPLAR_LEAVES, ContextIntProviders.COMPOSTABLE_LOW);
            setCompostable(context, BlockRegistration.FLOWERING_CARPET_POPLAR, COMPOSTABLE_FLOWERING_CARPET);
            setCompostable(context, BlockRegistration.FLOWERING_POPLAR_LEAVES, ContextIntProviders.COMPOSTABLE_LOW);
            setCompostable(context, BlockRegistration.POPLAR_SAPLING, ContextIntProviders.COMPOSTABLE_LOW);
            setCompostable(context, BlockRegistration.CRABAPPLE_LEAVES, ContextIntProviders.COMPOSTABLE_LOW);
            setCompostable(context, BlockRegistration.FLOWERING_CARPET_CRABAPPLE, COMPOSTABLE_FLOWERING_CARPET);
            setCompostable(context, BlockRegistration.CRABAPPLE_SAPLING, ContextIntProviders.COMPOSTABLE_LOW);
            setCompostable(context, BlockRegistration.SYCAMORE_LEAVES, ContextIntProviders.COMPOSTABLE_LOW);
            setCompostable(context, BlockRegistration.SYCAMORE_SAPLING, ContextIntProviders.COMPOSTABLE_LOW);
            setCompostable(context, BlockRegistration.MAPLE_LEAVES_FLOWERING, ContextIntProviders.COMPOSTABLE_LOW);
            setCompostable(context, BlockRegistration.MAPLE_LEAVES, ContextIntProviders.COMPOSTABLE_LOW);
            setCompostable(context, BlockRegistration.MAPLE_SAPLING, ContextIntProviders.COMPOSTABLE_LOW);
            setCompostable(context, BlockRegistration.BLUE_MUSHROOM_SAPLING, ContextIntProviders.COMPOSTABLE_MEDIUM);
            setCompostable(context, BlockRegistration.RED_MUSHROOM_SAPLING, ContextIntProviders.COMPOSTABLE_MEDIUM);
        });
    }

    private static void setCompostable(DefaultItemComponentEvents.ModifyContext context, RegistryObject<? extends Block> block, ResourceKey<ContextIntProvider> layers) {
        context.modify(block.get().asItem(), builder -> builder.set(DataComponents.COMPOSTABLE, new Compostable(layers)));
    }
}
