package net.mehvahdjukaar.amendments.mixins;

import net.mehvahdjukaar.supplementaries.common.block.blocks.SconceBlock;
import net.minecraft.core.particles.SimpleParticleType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.function.Supplier;

@Pseudo
@Mixin(SconceBlock.class)
public interface CompatSconceBlockAccessor {

    @Accessor("particleData")
    Supplier<SimpleParticleType> amendments$getParticleData();
}
