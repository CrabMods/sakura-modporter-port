package cn.mcmod.sakura.block;

import java.util.function.Supplier;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
public class SakuraLeavesBlock extends com.modporter.generated.sakura.v2612.block.LegacyLeavesBlock {
    private final Supplier<SimpleParticleType> leaf_particle;

    public SakuraLeavesBlock(Properties builder, Supplier<SimpleParticleType> particle) {
        super(builder);
        this.leaf_particle = particle;
    }

    @Override
    public void animateTick(BlockState stateIn, Level worldIn, BlockPos pos, RandomSource rand) {
        if (net.neoforged.fml.loading.FMLLoader.getCurrent().getDist() != net.neoforged.api.distmarker.Dist.CLIENT) {
            super.animateTick(stateIn, worldIn, pos, rand);
            return;
        }
        ModporterClientOnly.modporterClientAnimateTick(this, stateIn, worldIn, pos, rand);
    }
    
    private static final class ModporterClientOnly {
    
    static void modporterClientAnimateTick(SakuraLeavesBlock modporterSelf, BlockState stateIn, Level worldIn, BlockPos pos, RandomSource rand) {
        modporterSelf.modporterSuperAnimateTick(stateIn, worldIn, pos, rand);
        if (rand.nextInt(40) == 0) {
            int j = rand.nextInt(2) * 2 - 1;
            int k = rand.nextInt(2) * 2 - 1;

            double d0 = pos.getX() + 0.5D + 0.25D * j;
            double d1 = pos.getY() - 0.15D;
            double d2 = pos.getZ() + 0.5D + 0.25D * k;
            double d3 = rand.nextFloat() * j * 0.1D;
            double d4 = (rand.nextFloat() * 0.055D) + 0.015D;
            double d5 = rand.nextFloat() * k * 0.1D;
            worldIn.addParticle(modporterSelf.leaf_particle.get(), d0, d1, d2, d3, -d4, d5);
        }
    }
    }
    
    private void modporterSuperAnimateTick(BlockState stateIn, Level worldIn, BlockPos pos, RandomSource rand) {
        super.animateTick(stateIn, worldIn, pos, rand);
    }
}
