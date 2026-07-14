package com.gudu0.entities;
//src/main/java/com/gudu0/entities/LawnMowerEntity.java
import com.gudu0.ModItems;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

public class LawnMowerEntity extends PathAwareEntity {
    public LawnMowerEntity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
    }

    // Every mob needs attributes registered (health, speed, etc) or it'll crash on spawn
    public static DefaultAttributeContainer.Builder createLawnMowerAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 10.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.25);
    }

    @Override
    protected void initGoals() {
        // empty for now — this is where the auto-mow / wander goals go later
    }


    // -----------------------------------------------------------------
    // Persistence. MobEntity already saves standard stuff (health, etc)
    // in its own writeCustomDataToNbt — always call super first or that
    // gets silently dropped. Add mow height / flower toggle / inventory
    // writes here once those fields exist; pickUp() below reuses this.
    // -----------------------------------------------------------------
    @Override
    public void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        // nbt.putInt("MowHeight", this.mowHeight);      <- future
        // nbt.putBoolean("MowFlowers", this.mowFlowers); <- future
    }

    @Override
    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        // this.mowHeight = nbt.getInt("MowHeight");      <- future
        // this.mowFlowers = nbt.getBoolean("MowFlowers"); <- future
    }

    // -----------------------------------------------------------------
    // Pickup: bundles current state into a fresh spawn-item stack via
    // the CUSTOM_DATA component (same mechanism shulker boxes use to
    // preserve their contents when broken), then removes the entity.
    // -----------------------------------------------------------------
    public void pickUp(PlayerEntity player) {
        if (this.getWorld().isClient) return;

        ItemStack stack = new ItemStack(ModItems.LAWN_MOWER); // swap for your real item field

        NbtCompound data = new NbtCompound();
        this.writeCustomDataToNbt(data);
        if (!data.isEmpty()) {
            stack.set(DataComponentTypes.CUSTOM_DATA, NbtComponent.of(data));
        }

        if (!player.getInventory().insertStack(stack)) {
            this.dropStack(stack);
        }

        this.discard(); // despawns without dropping loot — we already handled the drop above
    }

    // TEMP trigger: sneak + right-click, until the GUI's pickup button exists.
    // When you build the screen, its button handler calls pickUp() directly
    // and this can go back to just falling through to super.
    @Override
    public ActionResult interactMob(PlayerEntity player, Hand hand) {
        if (!this.getWorld().isClient && player.isSneaking()) {
            this.pickUp(player);
            return ActionResult.SUCCESS;
        }
        return super.interactMob(player, hand);
    }
}