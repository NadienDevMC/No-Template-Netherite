package nadiendev.ntp.compat.forbidden;

import nadiendev.ntp.NoNetheriteTemplate;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Only loaded when Forbidden and Arcanus is installed. */
public final class ForbiddenCompat {
    private static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, NoNetheriteTemplate.MODID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<ModifierRecipe>> MODIFIER_SERIALIZER =
            SERIALIZERS.register("apply_modifier",
                    () -> new RecipeSerializer<>(ModifierRecipe.CODEC, ModifierRecipe.STREAM_CODEC));

    private ForbiddenCompat() {}

    public static void register(IEventBus modEventBus) {
        SERIALIZERS.register(modEventBus);
    }
}
