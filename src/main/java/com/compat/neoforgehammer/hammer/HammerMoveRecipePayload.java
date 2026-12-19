package com.compat.neoforgehammer.hammer;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/** 配方查看器（EMI 等）把配方填入 NeoForge Hammer 菜单时用的服务端包。 */
public record HammerMoveRecipePayload(int containerId, ResourceLocation recipeId, int fillAction, int amount)
        implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<HammerMoveRecipePayload> TYPE =
            new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(
                    com.compat.neoforgehammer.NeoForgeHammerMod.MODID, "neoforge_hammer_move_recipe"));

    public static final StreamCodec<RegistryFriendlyByteBuf, HammerMoveRecipePayload> STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.VAR_INT, HammerMoveRecipePayload::containerId,
                    ResourceLocation.STREAM_CODEC, HammerMoveRecipePayload::recipeId,
                    ByteBufCodecs.VAR_INT, HammerMoveRecipePayload::fillAction,
                    ByteBufCodecs.VAR_INT, HammerMoveRecipePayload::amount,
                    HammerMoveRecipePayload::new);

    @Override
    public CustomPacketPayload.Type<HammerMoveRecipePayload> type() {
        return TYPE;
    }

    public void handle(IPayloadContext context) {
        context.enqueueWork(() -> {
            Player player = context.player();
            if (player.containerMenu instanceof NeoForgeHammerMenu menu && menu.containerId == this.containerId) {
                menu.moveRecipe(this.recipeId, this.fillAction, this.amount);
            }
        });
    }
}
