package com.gudu0.items;

import java.util.List;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

@SuppressWarnings("RedundantCast")
public class LightningStick extends Item {
    public static final String ITEM_ID = "lightning_stick";

    public LightningStick(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        if (world.isClient) return TypedActionResult.pass(user.getStackInHand(hand));

        BlockPos frontOfPlayer = user.getBlockPos().offset(user.getFacing(), 10);

        // Spawn the lightning bolt.
        LightningEntity lightningBolt = new LightningEntity(EntityType.LIGHTNING_BOLT, world);
        Vec3d boltCenter = frontOfPlayer.toCenterPos();
        lightningBolt.setPos(boltCenter.x, boltCenter.y, boltCenter.z);
        ((ServerWorld) world).spawnEntity(lightningBolt);

        return TypedActionResult.success(user.getStackInHand(hand));
    }

    @Override
    public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType type) {
        tooltip.add(Text.translatable("mechanics.item.tooltip.lightning_stick").formatted(Formatting.GOLD, Formatting.ITALIC));
        super.appendTooltip(stack, context, tooltip, type);
    }
}
