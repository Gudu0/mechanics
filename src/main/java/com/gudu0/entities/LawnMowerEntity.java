package com.gudu0.entities;
//src/main/java/com/gudu0/entities/LawnMowerEntity.java
import com.gudu0.ModItems;
import com.gudu0.screen.LawnMowerScreenHandler;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

// NamedScreenHandlerFactory lets player.openHandledScreen(this) work the
// same way it does for blocks — the entity itself IS the factory
public class LawnMowerEntity extends PathAwareEntity implements NamedScreenHandlerFactory {
    public boolean mowFlowers = false;
    public MOW_LEVEL level = MOW_LEVEL.GRASS;

    // 1 fuel slot + 8 drop slots. Exposed via getInventory() so the
    // ScreenHandler binds Slots to it without duplicating storage.
    private final SimpleInventory inventory = new SimpleInventory(LawnMowerScreenHandler.TOTAL_SLOTS);

    public LawnMowerEntity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createLawnMowerAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 10.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.25);
    }

    @Override
    protected void initGoals() {
        // empty for now — this is where the auto-mow / wander goals go later
    }

    public Inventory getInventory() {
        return inventory;
    }

    // -----------------------------------------------------------------
    // Persistence. MobEntity already saves standard stuff (health, etc.)
    // in its own writeCustomDataToNbt — always call super first.
    // -----------------------------------------------------------------
    @Override
    public void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        nbt.putInt("MowLevel", this.level.ordinal());
        nbt.putBoolean("MowFlowers", this.mowFlowers);
        // TODO: inventory contents. ItemStack serialization needs a
        // RegistryWrapper.WrapperLookup since the 1.20.5 components
        // rework (see Inventories.writeNbt/readNbt) — worth its own
        // pass, not required for the screen itself to work.
    }

    @Override
    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        if (nbt.contains("MowLevel")) {
            this.level = MOW_LEVEL.values()[nbt.getInt("MowLevel")];
        }
        this.mowFlowers = nbt.getBoolean("MowFlowers");
    }

    // -----------------------------------------------------------------
    // Pickup: bundles current state into a fresh spawn-item stack via
    // CUSTOM_DATA (same mechanism shulker boxes use), then despawns.
    // -----------------------------------------------------------------
    public void pickUp(PlayerEntity player) {
        if (this.getWorld().isClient) return;

        ItemStack stack = new ItemStack(ModItems.LAWN_MOWER);

        NbtCompound data = new NbtCompound();
        this.writeCustomDataToNbt(data);
        if (!data.isEmpty()) {
            stack.set(DataComponentTypes.CUSTOM_DATA, NbtComponent.of(data));
        }

        if (!player.getInventory().insertStack(stack)) {
            this.dropStack(stack);
        }

        this.discard();
    }

    @Override
    public ActionResult interactMob(PlayerEntity player, Hand hand) {
        if (!this.getWorld().isClient && player.isSneaking()) {
            this.pickUp(player);
            return ActionResult.SUCCESS;
        }
        if (!this.getWorld().isClient && !player.isSneaking()) {
            player.openHandledScreen(this); // routes to createMenu() below
            return ActionResult.SUCCESS;
        }
        return super.interactMob(player, hand);
    }

    // -----------------------------------------------------------------
    // NamedScreenHandlerFactory — required for openHandledScreen(this)
    // -----------------------------------------------------------------
    @Override
    public Text getDisplayName() {
        return Text.literal("Lawn Mower");
    }

    @Override
    public ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
        return new LawnMowerScreenHandler(syncId, playerInventory, this);
    }

    public enum MOW_LEVEL {
        DIRT, GRASS, TALL
    }

    //don't implement yet
    public enum MOW_PATTERN {
        LINES, ZIGZAG, SPIRAL
    }
}