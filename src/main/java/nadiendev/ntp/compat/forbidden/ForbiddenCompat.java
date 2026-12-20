package nadiendev.ntp.compat.forbidden;

import nadiendev.ntp.NoNetheriteTemplate;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/** Only loaded when Forbidden and Arcanus is installed. */
public final class ForbiddenCompat {
    private static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, NoNetheriteTemplate.MODID);

    public static final RegistryObject<ModifierRecipe.Serializer> MODIFIER_SERIALIZER =
            SERIALIZERS.register("apply_modifier", ModifierRecipe.Serializer::new);

    private ForbiddenCompat() {}

    public static void register(IEventBus modEventBus) {
        SERIALIZERS.register(modEventBus);
    }
}
