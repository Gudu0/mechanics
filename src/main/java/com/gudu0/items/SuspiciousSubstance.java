package com.gudu0.items;

import java.util.List;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

@SuppressWarnings("RedundantCast")
public class SuspiciousSubstance extends Item {
    public static final String ITEM_ID = "suspicious_substance";

    public SuspiciousSubstance(Settings settings) {
        super(settings);
    }

    @Override
    public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType type) {
        tooltip.add(Text.translatable("mechanics.item.tooltip.suspicious_substance").formatted(Formatting.GOLD, Formatting.ITALIC));
        super.appendTooltip(stack, context, tooltip, type);
    }
}
