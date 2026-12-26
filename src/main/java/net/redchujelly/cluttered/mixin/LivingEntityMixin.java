package net.redchujelly.cluttered.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AbstractBedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.redchujelly.cluttered.block.multiblock.MultiblockBedBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.OptionalDouble;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    // Lets vanilla run its own bed logic for Cluttered beds; the block state it reads and writes is still the real one.
    @ModifyExpressionValue(
            method = {
                    "startSleeping",
                    "setPosToBed(Lnet/minecraft/core/BlockPos;)Z",
                    "lambda$checkBedExists$0",
                    "lambda$stopSleeping$0"
            },
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/state/BlockState;getBlock()Lnet/minecraft/world/level/block/Block;"
            )
    )
    private Block cluttered$treatCustomBedAsVanillaBed(Block original) {
        return original instanceof MultiblockBedBlock ? MultiblockBedBlock.getVanillaBed() : original;
    }

    @WrapOperation(
            method = {
                    "startSleeping",
                    "setPosToBed(Lnet/minecraft/core/BlockPos;)Z",
                    "lambda$checkBedExists$0"
            },
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/AbstractBedBlock;getSleepHeight(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)Ljava/util/OptionalDouble;"
            )
    )
    private OptionalDouble cluttered$getCustomBedSleepHeight(AbstractBedBlock bed, BlockState state, Level level, BlockPos pos, Operation<OptionalDouble> original) {
        return state.getBlock() instanceof MultiblockBedBlock
                ? OptionalDouble.of(MultiblockBedBlock.SLEEP_HEIGHT)
                : original.call(bed, state, level, pos);
    }
}
