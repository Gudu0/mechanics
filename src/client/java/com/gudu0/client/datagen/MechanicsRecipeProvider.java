package com.gudu0.client.datagen;

import com.gudu0.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.CraftingRecipeJsonBuilder;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class MechanicsRecipeProvider extends FabricRecipeProvider {
    public MechanicsRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter exporter) {
        shapeless(RecipeCategory.MISC, Items.SAND, 4,
            Map.of(
                Items.SUNFLOWER, 2,
                Items.GRAVEL, 2
            )
        ).offerTo(exporter);

        shaped(RecipeCategory.MISC, Items.QUARTZ_BLOCK, 12,
                Map.of('s', Items.SAND, 'o', Items.OBSIDIAN),
                "sss", "sos", "sss"
        ).offerTo(exporter);

        shaped(RecipeCategory.MISC, ModItems.SUSPICIOUS_SUBSTANCE, 64,
                Map.of(
                        'a', Items.WHEAT,
                        'b', Items.FERMENTED_SPIDER_EYE,
                        'c', Items.DRIED_KELP,
                        'd', Items.BLAZE_POWDER,
                        'e', Items.GUNPOWDER,
                        'f', Items.DRAGON_BREATH,
                        'g', Items.STRING,
                        'h', Items.GLOWSTONE_DUST,
                        'i', Items.RABBIT_HIDE
                ),
                "abc", "def", "ghi"
        ).offerTo(exporter);

        shaped(RecipeCategory.MISC, ModItems.LAWN_MOWER, 1,
                Map.of(
                        'a', Items.IRON_INGOT,
                        'b', Items.COPPER_BLOCK
                ),
                "aaa", "aba", "aaa"
        ).offerTo(exporter);
    }

    /**
     * Creates a shapeless recipe and automatically adds an unlock criterion <br>
     * ("has_x") for every distinct ingredient, so you don't have to write <br>
     * <code>.criterion(hasItem(...), conditionsFromItem(...))</code> by hand for each one. <br>
     * <br>
     * @param category    the recipe book category this recipe belongs to
     * @param output      the item produced by the recipe
     * @param count       how many of the output item are produced
     * @param ingredients map of ingredient item -> how many of that item are required
     * @return the configured builder, ready to have .offerTo(exporter) called on it
     */
    private ShapelessRecipeJsonBuilder shapeless(RecipeCategory category, ItemConvertible output, int count, Map<ItemConvertible, Integer> ingredients) {
        ShapelessRecipeJsonBuilder builder = ShapelessRecipeJsonBuilder.create(category, output, count);
        for (var entry : ingredients.entrySet()) {
            builder.input(entry.getKey(), entry.getValue());
            builder.criterion(hasItem(entry.getKey()), conditionsFromItem(entry.getKey()));
        }
        return builder;
    }

    /**
     * Creates a shaped (patterned) recipe and automatically adds an unlock <br>
     * criterion ("has_x") for every distinct ingredient, so you don't have to<br>
     * write <code>.criterion(hasItem(...), conditionsFromItem(...))</code> by hand for each one.<br>
     *<br>
     * @param category the recipe book category this recipe belongs to
     * @param output   the item produced by the recipe
     * @param count    how many of the output item are produced
     * @param key      map of pattern character -> the item that character represents
     * @param pattern  the recipe grid rows, top to bottom (e.g. "sss", "sos", "sss");
     *                 every character used here must have an entry in {@code key},
     *                 and ' ' (space) always means an empty slot
     * @return the configured builder, ready to have .offerTo(exporter) called on it
     */
    private ShapedRecipeJsonBuilder shaped(RecipeCategory category, ItemConvertible output, int count, Map<Character, ItemConvertible> key, String... pattern) {
        ShapedRecipeJsonBuilder builder = ShapedRecipeJsonBuilder.create(category, output, count);
        for (String row : pattern) {
            builder.pattern(row);
        }
        for (var entry : key.entrySet()) {
            builder.input(entry.getKey(), entry.getValue());
            builder.criterion(hasItem(entry.getValue()), conditionsFromItem(entry.getValue()));
        }
        return builder;
    }
}
