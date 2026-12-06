package cn.mcmod.sakura.fluid;

import cn.mcmod.sakura.SakuraMod;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import com.modporter.generated.sakura.v2612.client.render.LegacyClientFluidTypeExtensions;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import java.util.function.Consumer;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;

public class FluidTypeRegistry {

    public static final DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, SakuraMod.MODID);

    public static final DeferredHolder<FluidType, FluidType> FOOD_OIL = register("food_oil", 0xFFFFF050);

    public static final DeferredHolder<FluidType, FluidType> DOBUROKU = register("doburoku", 0xFFCCC299);

    public static final DeferredHolder<FluidType, FluidType> SAKE = register("sake", 0xDDFFF8CC);

    public static final DeferredHolder<FluidType, FluidType> SHOUCHU = register("shouchu", 0xBBFFFCF2);

    public static final DeferredHolder<FluidType, FluidType> BEER = register("beer", 0xFFF2A918);

    public static final DeferredHolder<FluidType, FluidType> WHISKEY = register("whiskey", 0xFFA52121);

    public static final DeferredHolder<FluidType, FluidType> RUM = register("rum", 0xFFFFAA32);

    public static final DeferredHolder<FluidType, FluidType> RED_WINE = register("red_wine", 0xFFA71844);

    public static final DeferredHolder<FluidType, FluidType> WHITE_WINE = register("white_wine", 0xFFFFF8B2);

    public static final DeferredHolder<FluidType, FluidType> CHAMPAGNE = register("champagne", 0xFFFFE772);

    public static final DeferredHolder<FluidType, FluidType> BRANDY = register("brandy", 0xFFBF2F00);

    private static DeferredHolder<FluidType, FluidType> register(String name, int color) {
        return FLUID_TYPES.register(name, () -> create(color));
    }

    private static FluidType create(int color) {
        return new com.modporter.generated.sakura.v2612.client.render.LegacyFluidType(FluidType.Properties.create().temperature(27).sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL).sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY).density(3000).viscosity(1000)) {

            public void initializeClient(Consumer<LegacyClientFluidTypeExtensions> consumer) {
                consumer.accept(new LegacyClientFluidTypeExtensions() {

                    @Override
                    public int getTintColor() {
                        return color;
                    }

                    @Override
                    public Identifier getStillTexture() {
                        return Identifier.parse("block/water_still");
                    }

                    @Override
                    public Identifier getFlowingTexture() {
                        return Identifier.parse("block/water_flow");
                    }
                });
            }
        };
    }
}
