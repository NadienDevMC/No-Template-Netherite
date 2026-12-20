package nadiendev.ntp.compat.exdeorum;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Placeholder Ex Deorum items, registered only while generating data. Ex Deorum cannot be on the data run classpath:
 * there it registers placeholders for other mods (AE2 among them) and the game fails with duplicate keys.
 */
public final class DatagenItems {
    private DatagenItems() {}

    public static void register(IEventBus modEventBus) {
        DeferredRegister.Items items = DeferredRegister.createItems("exdeorum");
        for (String material : new String[]{"diamond", "netherite"})
            for (String tool : new String[]{"hammer", "mesh", "watering_can"})
                items.registerSimpleItem(material + "_" + tool);
        items.register(modEventBus);
    }
}
