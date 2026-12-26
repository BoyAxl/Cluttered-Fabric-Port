package net.redchujelly.cluttered.worldgen;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.redchujelly.cluttered.Cluttered;
import net.redchujelly.cluttered.setup.BlockRegistration;
import net.redchujelly.cluttered.worldgen.tree.custom.*;

import java.util.List;

public class ClutteredConfiguredFeatures {
    private static final Holder<BlockStateProvider> DIRT_PROVIDER = BlockStateProvider.holderOf(Blocks.DIRT);

    public static final ResourceKey<Feature> WILLOW_KEY = registerKey("willow");
    public static final ResourceKey<Feature> POPLAR_KEY = registerKey("poplar");
    public static final ResourceKey<Feature> BLUE_MUSHROOM_KEY = registerKey("blue_mushroom");
    public static final ResourceKey<Feature> RED_MUSHROOM_KEY = registerKey("red_mushroom");
    public static final ResourceKey<Feature> CRABAPPLE_KEY = registerKey("crabapple");
    public static final ResourceKey<Feature> SYCAMORE_KEY = registerKey("sycamore");
    public static final ResourceKey<Feature> MAPLE_KEY = registerKey("fluorescent_maple");

    public static void bootstrap(BootstrapContext<Feature> context){
        register(context, WILLOW_KEY, new TreeFeature.Builder(
                new WeightedStateProvider(WeightedList.<BlockState>builder()
                        .add(BlockRegistration.WILLOW_LOG.get().defaultBlockState(), 1)
                        .add(BlockRegistration.FLOWERING_WILLOW_LOG.get().defaultBlockState(), 1).build()),
                new WillowTrunkPlacer(6, 2, 6),

                new WeightedStateProvider(WeightedList.<BlockState>builder()
                        .add(BlockRegistration.WILLOW_LEAVES.get().defaultBlockState(), 3)
                        .add(BlockRegistration.FLOWERING_WILLOW_LEAVES.get().defaultBlockState(), 2).build()),
                new WillowFoliagePlacer(ConstantInt.of(1), ConstantInt.of(1), 1, 5),

                new TwoLayersFeatureSize(5, 2, 4),
                DIRT_PROVIDER).decorators(List.of(new WillowTreeDecorator(0.6f)))
                .build()
        );

        register(context, POPLAR_KEY, new TreeFeature.Builder(
                new WeightedStateProvider(WeightedList.<BlockState>builder()
                        .add(BlockRegistration.POPLAR_LOG.get().defaultBlockState(), 1)
                        .add(BlockRegistration.FLOWERING_POPLAR_LOG.get().defaultBlockState(), 1).build()),
                new StraightTrunkPlacer(6, 1, 3),


                new WeightedStateProvider(WeightedList.<BlockState>builder()
                        .add(BlockRegistration.POPLAR_LEAVES.get().defaultBlockState(), 3)
                        .add(BlockRegistration.FLOWERING_POPLAR_LEAVES.get().defaultBlockState(), 2).build()),
                new PoplarFoliagePlacer(ConstantInt.of(4), ConstantInt.of(5), 8),

                new TwoLayersFeatureSize(3, 0, 2),
                DIRT_PROVIDER).build()
        );

        register(context, BLUE_MUSHROOM_KEY, new TreeFeature.Builder(
                BlockStateProvider.of(BlockRegistration.BLUE_MUSHROOM_LOG.get()),
                new StraightTrunkPlacer(5, 1, 3),

                BlockStateProvider.of(BlockRegistration.BLUE_MUSHROOM_CAP.get()),
                new BlueMushroomFoliagePlacer(ConstantInt.of(3), ConstantInt.of(4), 3),

                new TwoLayersFeatureSize(5, 0, 4),
                DIRT_PROVIDER).build()
        );

        register(context, RED_MUSHROOM_KEY, new TreeFeature.Builder(
                BlockStateProvider.of(BlockRegistration.RED_MUSHROOM_LOG.get()),
                new RedMushroomTrunkPlacer(6, 0, 2),

                BlockStateProvider.of(BlockRegistration.RED_MUSHROOM_CAP.get()),
                new RedMushroomFoliagePlacer(ConstantInt.of(3), ConstantInt.of(4), 5),

                new TwoLayersFeatureSize(4, 1, 3),
                DIRT_PROVIDER).build()
        );

        register(context, CRABAPPLE_KEY, new TreeFeature.Builder(
                new WeightedStateProvider(WeightedList.<BlockState>builder()
                        .add(BlockRegistration.CRABAPPLE_LOG.get().defaultBlockState(), 1)
                        .add(BlockRegistration.FLOWERING_CRABAPPLE_LOG.get().defaultBlockState(), 1).build()),
                new CrabappleTrunkPlacer(4, 0, 2),


                new WeightedStateProvider(WeightedList.<BlockState>builder()
                        .add(BlockRegistration.CRABAPPLE_LEAVES.get().defaultBlockState(), 2)
                        .add(BlockRegistration.FLOWERING_CRABAPPLE_LEAVES.get().defaultBlockState(), 5).build()),
                new CrabappleFoliagePlacer(ConstantInt.of(3), ConstantInt.of(3), 3),

                new TwoLayersFeatureSize(4, 0, 3),
                DIRT_PROVIDER).build()
        );

        register(context, SYCAMORE_KEY, new TreeFeature.Builder(
                BlockStateProvider.of(BlockRegistration.SYCAMORE_LOG.get()),
                new SycamoreTrunkPlacer(6, 0, 4),

                BlockStateProvider.of(BlockRegistration.SYCAMORE_LEAVES.get()),
                new SycamoreFoliagePlacer(ConstantInt.of(3), ConstantInt.of(4), 6),

                new TwoLayersFeatureSize(4, 0, 3),
                DIRT_PROVIDER).build()
        );

        register(context, MAPLE_KEY, new TreeFeature.Builder(
                BlockStateProvider.of(BlockRegistration.MAPLE_LOG.get()),
                new MapleTrunkPlacer(6, 1, 3),


                new WeightedStateProvider(WeightedList.<BlockState>builder()
                        .add(BlockRegistration.MAPLE_LEAVES.get().defaultBlockState(), 25)
                        .add(BlockRegistration.MAPLE_LEAVES_FLOWERING.get().defaultBlockState(), 5).build()),
                new MapleFoliagePlacer(ConstantInt.of(4), ConstantInt.of(5)),

                new TwoLayersFeatureSize(4, 0, 3),
                DIRT_PROVIDER).build()
        );
    }

    //FROM KAUPENJOE 1.20.1 FORGE TUTORIAL
    public static ResourceKey<Feature> registerKey(String name) {
        return ResourceKey.create(Registries.FEATURE, Identifier.fromNamespaceAndPath(Cluttered.MODID, name));
    }

    private static void register(BootstrapContext<Feature> context, ResourceKey<Feature> key, Feature feature){
        context.register(key, feature);
    }


}
