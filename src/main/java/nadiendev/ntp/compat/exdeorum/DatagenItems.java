package nadiendev.ntp.compat.exdeorum;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Placeholder Ex Deorum items, registered only while generating data. Ex Deorum cannot be on the data run classpath:
 * there it needs its own development library and registers placeholders for other mods.
 */
public final class DatagenItems {
    private DatagenItems() {}

    public static void register(IEventBus modEventBus) {
        DeferredRegister<Item> items = DeferredRegister.create(ForgeRegistries.ITEMS, "exdeorum");
        for (String material : new String[]{"diamond", "netherite"})
            for (String tool : new String[]{"hammer", "mesh", "watering_can"})
                items.register(material + "_" + tool, () -> new Item(new Item.Properties()));
        items.register(modEventBus);
    }
}
