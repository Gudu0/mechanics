package com.gudu0.screen;
//src/main/java/com/gudu0/screen/LawnMowerScreenHandler.java

import com.gudu0.ModScreenHandlers;
import com.gudu0.entities.LawnMowerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ArrayPropertyDelegate;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.server.network.ServerPlayerEntity;

public class LawnMowerScreenHandler extends ScreenHandler {

    // ----- Slot layout: 0 = fuel, 1-8 = block drops -----
    public static final int FUEL_SLOT = 0;
    private static final int DROP_SLOT_COUNT = 8;
    public static final int TOTAL_SLOTS = 1 + DROP_SLOT_COUNT;

    // ----- Synced property indices. PropertyDelegate values auto-sync
    // to the client every tick — no packet code needed to keep these current -----
    private static final int PROP_MOW_LEVEL = 0;
    private static final int PROP_MOW_FLOWERS = 1;
    private static final int PROP_COUNT = 2;

    // ----- Button IDs sent client -> server via clickButton() -----
    public static final int BUTTON_LEVEL_DIRT = 0;
    public static final int BUTTON_LEVEL_GRASS = 1;
    public static final int BUTTON_LEVEL_TALL = 2;
    public static final int BUTTON_FLOWER_TOGGLE = 3;
    public static final int BUTTON_PICKUP = 4;

    private final Inventory inventory;
    private final PropertyDelegate propertyDelegate;
    private final LawnMowerEntity entity; // null in the client placeholder constructor

    // ---- Server-side: real entity, real inventory, live property reads ----
    public LawnMowerScreenHandler(int syncId, PlayerInventory playerInventory, LawnMowerEntity entity) {
        super(ModScreenHandlers.LAWN_MOWER, syncId);
        this.entity = entity;
        this.inventory = entity.getInventory();

        // Reads/writes go straight to the entity's own fields — no
        // separate storage to keep in sync with the "real" values
        this.propertyDelegate = new PropertyDelegate() {
            @Override
            public int get(int index) {
                return switch (index) {
                    case PROP_MOW_LEVEL -> entity.level.ordinal();
                    case PROP_MOW_FLOWERS -> entity.mowFlowers ? 1 : 0;
                    default -> 0;
                };
            }

            @Override
            public void set(int index, int value) {
                switch (index) {
                    case PROP_MOW_LEVEL -> entity.level = LawnMowerEntity.MOW_LEVEL.values()[value];
                    case PROP_MOW_FLOWERS -> entity.mowFlowers = value != 0;
                }
            }

            @Override
            public int size() {
                return PROP_COUNT;
            }
        };

        this.inventory.onOpen(playerInventory.player);
        addSlots(playerInventory);
    }

    // ---- Client-side: registerSimple calls this with no entity reference.
    // Blank local storage gets silently overwritten by vanilla's automatic
    // slot/property sync once the server responds — this is the same
    // dual-constructor trick vanilla containers like HopperScreenHandler use. ----
    public LawnMowerScreenHandler(int syncId, PlayerInventory playerInventory) {
        super(ModScreenHandlers.LAWN_MOWER, syncId);
        this.entity = null;
        this.inventory = new SimpleInventory(TOTAL_SLOTS);
        this.propertyDelegate = new ArrayPropertyDelegate(PROP_COUNT);
        addSlots(playerInventory);
    }

    private void addSlots(PlayerInventory playerInventory) {
        this.addSlot(new Slot(inventory, FUEL_SLOT, 134, 40));

        // 4x2 drop grid, pushed down below the button row — old y=54 start
        // is what collided with the player inventory below it
        int startX = 98, startY = 62, spacing = 18;
        for (int i = 0; i < DROP_SLOT_COUNT; i++) {
            int col = i % 4;
            int row = i / 4;
            this.addSlot(new Slot(inventory, FUEL_SLOT + 1 + i,
                    startX + col * spacing, startY + row * spacing));
        }

        // Player inventory, pushed down to clear the Pickup button + drop grid
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(playerInventory, 9 + col + row * 9,
                        8 + col * 18, 132 + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(playerInventory, col, 8 + col * 18, 192));
        }
        this.addProperties(propertyDelegate);
    }

    // Required by ScreenHandler — handles shift-click transfers between
    // the mower's slots and the player's inventory
    @Override
    public ItemStack quickMove(PlayerEntity player, int slotIndex) {
        ItemStack result = ItemStack.EMPTY;
        Slot slot = this.slots.get(slotIndex);
        if (slot != null && slot.hasStack()) {
            ItemStack stackInSlot = slot.getStack();
            result = stackInSlot.copy();
            if (slotIndex < TOTAL_SLOTS) {
                if (!this.insertItem(stackInSlot, TOTAL_SLOTS, this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else {
                if (!this.insertItem(stackInSlot, 0, TOTAL_SLOTS, false)) {
                    return ItemStack.EMPTY;
                }
            }
            if (stackInSlot.isEmpty()) {
                slot.setStack(ItemStack.EMPTY);
            } else {
                slot.markDirty();
            }
        }
        return result;
    }

    // Required by ScreenHandler — governs whether the screen stays open.
    // Checked against the entity's LIVE position, not a fixed block,
    // since it'll be moving once the auto-mow AI exists.
    @Override
    public boolean canUse(PlayerEntity player) {
        return entity != null && entity.isAlive() && player.squaredDistanceTo(entity) <= 64.0;
    }

    // Server-side handling for clicks sent via clickButton() — the same
    // mechanism vanilla's Stonecutter uses for its recipe buttons
    @Override
    public boolean onButtonClick(PlayerEntity player, int id) {
        if (entity == null) return false;
        switch (id) {
            case BUTTON_LEVEL_DIRT -> entity.level = LawnMowerEntity.MOW_LEVEL.DIRT;
            case BUTTON_LEVEL_GRASS -> entity.level = LawnMowerEntity.MOW_LEVEL.GRASS;
            case BUTTON_LEVEL_TALL -> entity.level = LawnMowerEntity.MOW_LEVEL.TALL;
            case BUTTON_FLOWER_TOGGLE -> entity.mowFlowers = !entity.mowFlowers;
            case BUTTON_PICKUP -> {
                entity.pickUp(player);
                ((ServerPlayerEntity) player).closeHandledScreen(); // public override; base PlayerEntity's is protected
            }
            default -> {
                return false;
            }
        }
        return true;
    }

    public PropertyDelegate getPropertyDelegate() {
        return propertyDelegate;
    }
}