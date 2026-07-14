package com.gudu0.items;

import com.gudu0.ModEntities;
import com.gudu0.entities.LawnMowerEntity;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class LawnMower extends Item {
    public static final String ITEM_ID = "lawn_mower";

    public LawnMower(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        PlayerEntity user = context.getPlayer();
        World world = context.getWorld();

        if (user == null) return ActionResult.FAIL;
        if (world.isClient || !user.isSneaking()) return ActionResult.PASS;

        ItemStack stack = context.getStack();
        LawnMowerEntity lawnmower = new LawnMowerEntity(ModEntities.LAWN_MOWER, world);

        // Restore saved state if this stack came from a pickUp() — stack-level
        // component, not item-level, since settings are per-instance not per-type
        NbtComponent nbtComponent = stack.get(DataComponentTypes.CUSTOM_DATA);
        if (nbtComponent != null) {
            NbtCompound customData = nbtComponent.copyNbt();
            if (!customData.isEmpty()) {
                lawnmower.readCustomDataFromNbt(customData);
            }
        }

        BlockPos spawnPos = context.getBlockPos().offset(context.getSide());
        lawnmower.refreshPositionAndAngles(spawnPos, user.getYaw(), 0.0f);

        ((ServerWorld) world).spawnEntity(lawnmower);

        if (!user.isCreative()) {
            stack.decrement(1);
        }

        return ActionResult.SUCCESS;
    }
}
