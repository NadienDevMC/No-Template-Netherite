package nadiendev.ntp.compat.forbidden;

import nadiendev.ntp.NoNetheriteTemplate;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Only loaded when Forbidden and Arcanus is installed. */
public final class ForbiddenCompat {
    public static final String MODID = "forbidden_arcanus";

    private static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, NoNetheriteTemplate.MODID);

    public static final DeferredHolder<RecipeSerializer<?>, ModifierRecipe.Serializer> MODIFIER_SERIALIZER =
            SERIALIZERS.register("apply_modifier", ModifierRecipe.Serializer::new);

    private ForbiddenCompat() {}

    public static void register(IEventBus modEventBus) {
        SERIALIZERS.register(modEventBus);
    }
}
