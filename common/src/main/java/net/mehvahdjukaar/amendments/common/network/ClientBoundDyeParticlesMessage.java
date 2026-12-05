package net.mehvahdjukaar.amendments.common.network;

import net.mehvahdjukaar.amendments.Amendments;
import net.mehvahdjukaar.amendments.integration.CompatHandler;
import net.mehvahdjukaar.amendments.integration.CompatObjects;
import net.mehvahdjukaar.amendments.reg.ModRegistry;
import net.mehvahdjukaar.moonlight.api.client.util.ParticleUtil;
import net.mehvahdjukaar.moonlight.api.platform.network.Message;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;

public record ClientBoundDyeParticlesMessage(BlockPos pos, DyeColor color) implements Message {

    public static final TypeAndCodec<RegistryFriendlyByteBuf, ClientBoundDyeParticlesMessage> TYPE = Message.makeType(
            Amendments.res("client_bound_dye_particles"), ClientBoundDyeParticlesMessage::new);

    public ClientBoundDyeParticlesMessage(RegistryFriendlyByteBuf buf) {
        this(buf.readBlockPos(), buf.readEnum(DyeColor.class));
    }

    @Override
    public void write(RegistryFriendlyByteBuf buf) {
        buf.writeBlockPos(this.pos);
        buf.writeEnum(this.color);
    }

    @Override
    @SuppressWarnings("unchecked")
    public void handle(Context context) {
        ParticleOptions particle = null;
        if (CompatHandler.DYE_DEPOT) {
            Block basket = CompatObjects.getDyeBasket(this.color);
            var poof = CompatObjects.DYE_POOF.get();
            if (basket != null && poof != null) {
                particle = new BlockParticleOption((ParticleType<BlockParticleOption>) poof, basket.defaultBlockState());
            }
        }
        if (particle == null) {
            particle = ColorParticleOption.create(ModRegistry.DYE_POOF_PARTICLE.get(), this.color.getTextureDiffuseColor());
        }
        ParticleUtil.spawnParticleOnBlockShape(context.getPlayer().level(), this.pos, particle, UniformInt.of(4, 6), 0.01f);
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE.type();
    }
}
