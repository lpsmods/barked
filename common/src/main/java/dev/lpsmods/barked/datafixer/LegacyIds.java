package dev.lpsmods.barked.datafixer;

import dev.lpsmods.barked.Constants;
import net.minecraft.resources.ResourceLocation;

import java.util.List;
import java.util.stream.Stream;

public class LegacyIds {
    public static final List<String> BLOCKS = List.of(
        "oak_bark",
        "spruce_bark",
        "birch_bark",
        "jungle_bark",
        "dark_oak_bark",
        "acacia_bark",
        "crimson_stipe",
        "warped_stipe",
        "mangrove_bark",
        "cherry_bark",
        "bamboo_sheath"
    );
    private static final List<String> STANDALONE_ITEMS = List.of();
    public static final List<String> ITEMS = Stream.concat(BLOCKS.stream(), STANDALONE_ITEMS.stream()).toList();

    public static ResourceLocation oldId(String path) {
        return ResourceLocation.fromNamespaceAndPath("barked", path);
    }

    public static ResourceLocation newId(String path) {
        return ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, path);
    }

    private LegacyIds() {}
}
