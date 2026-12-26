package net.redchujelly.cluttered.client;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.HangingSignRenderer;
import net.minecraft.client.renderer.blockentity.StandingSignRenderer;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.Registry;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.redchujelly.cluttered.platform.RegistryObject;
import net.redchujelly.cluttered.setup.EntityTypeRegistration;
import net.redchujelly.cluttered.setup.TileEntityRegistration;

public class ClutteredClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, EntityTypeRegistration.CHAIR_ENTITY.getId(), ChairEntityRenderer::new);
        registerRenderer(TileEntityRegistration.CLUTTERED_SIGN_BE, StandingSignRenderer::new);
        registerRenderer(TileEntityRegistration.CLUTTERED_HANGING_SIGN_BE, HangingSignRenderer::new);
    }

    private static <T extends BlockEntity, S extends BlockEntityRenderState> void registerRenderer(
            RegistryObject<? extends BlockEntityType<? extends T>> type, BlockEntityRendererProvider<T, S> renderer) {
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, type.getId(), renderer);
    }
}
