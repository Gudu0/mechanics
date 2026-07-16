package com.gudu0.client.screen;
//src/client/java/com/gudu0/client/screen/LawnMowerScreen.java

import com.gudu0.screen.LawnMowerScreenHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Text;

public class LawnMowerScreen extends HandledScreen<LawnMowerScreenHandler> {
    // ----- Colors matching vanilla's own inventory chrome -----
    private static final int PANEL_FILL = 0xFFC6C6C6;
    private static final int PANEL_BORDER = 0xFF373737;
    private static final int SLOT_FILL = 0xFF8B8B8B;
    private static final int SLOT_SHADOW = 0xFF373737;
    private static final int SLOT_HIGHLIGHT = 0xFFFFFFFF;

    // Stand-in icons for each button. TALL is a placeholder — your own
    // enum comment admits it's still "Mow down to ??"
    private static final ItemStack ICON_DIRT = new ItemStack(Items.DIRT);
    private static final ItemStack ICON_GRASS = new ItemStack(Items.GRASS_BLOCK);
    private static final ItemStack ICON_TALL = new ItemStack(Items.FERN);
    private static final ItemStack ICON_FLOWER = new ItemStack(Items.POPPY);

    private ButtonWidget dirtButton, grassButton, tallButton, flowerButton;

    public LawnMowerScreen(LawnMowerScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
        this.backgroundWidth = 176;
        this.backgroundHeight = 216;
    }

    @Override
    protected void init() {
        super.init();
        int left = this.x;
        int top = this.y;

        // Text left empty — icons drawn on top in render() below stand in
        // for the letters. Tooltip explains function since there's no label.
        dirtButton = addDrawableChild(ButtonWidget.builder(Text.literal(""),
                        btn -> click(LawnMowerScreenHandler.BUTTON_LEVEL_DIRT))
                .dimensions(left + 26, top + 18, 16, 16)
                .tooltip(Tooltip.of(Text.literal("Mow to dirt")))
                .build());
        grassButton = addDrawableChild(ButtonWidget.builder(Text.literal(""),
                        btn -> click(LawnMowerScreenHandler.BUTTON_LEVEL_GRASS))
                .dimensions(left + 44, top + 18, 16, 16)
                .tooltip(Tooltip.of(Text.literal("Mow to short grass")))
                .build());
        tallButton = addDrawableChild(ButtonWidget.builder(Text.literal(""),
                        btn -> click(LawnMowerScreenHandler.BUTTON_LEVEL_TALL))
                .dimensions(left + 62, top + 18, 16, 16)
                .tooltip(Tooltip.of(Text.literal("Leave tall growth")))
                .build());
        flowerButton = addDrawableChild(ButtonWidget.builder(Text.literal(""),
                        btn -> click(LawnMowerScreenHandler.BUTTON_FLOWER_TOGGLE))
                .dimensions(left + 26, top + 40, 16, 16)
                .tooltip(Tooltip.of(Text.literal("Toggle flower cutting")))
                .build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Pickup"),
                        btn -> click(LawnMowerScreenHandler.BUTTON_PICKUP))
                .dimensions(left + 8, top + 104, 60, 20).build());
    }

    private void click(int buttonId) {
        MinecraftClient client = MinecraftClient.getInstance();
        client.interactionManager.clickButton(this.handler.syncId, buttonId);
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        context.fill(this.x, this.y, this.x + backgroundWidth, this.y + backgroundHeight, PANEL_FILL);
        context.drawBorder(this.x, this.y, backgroundWidth, backgroundHeight, PANEL_BORDER);

        // One frame per slot — mower's and player's alike. This is what
        // was completely missing before, hence everything blending together.
        for (Slot slot : this.handler.slots) {
            drawSlotFrame(context, this.x + slot.x, this.y + slot.y);
        }
    }

    // Vanilla's slots use exactly this visual language: mid-gray fill,
    // dark top/left edge, light bottom/right edge — reads as "sunken into
    // the panel," same as a chest, just built from fill() calls instead
    // of sampled from a texture file.
    private void drawSlotFrame(DrawContext context, int x, int y) {
        context.fill(x - 1, y - 1, x + 17, y + 17, SLOT_FILL);
        context.fill(x - 1, y - 1, x + 17, y, SLOT_SHADOW);          // top
        context.fill(x - 1, y, x, y + 17, SLOT_SHADOW);              // left
        context.fill(x, y + 16, x + 17, y + 17, SLOT_HIGHLIGHT);     // bottom
        context.fill(x + 16, y - 1, x + 17, y + 16, SLOT_HIGHLIGHT); // right
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // super.render() draws background -> slots -> widgets -> foreground
        // internally. Icons/highlights need to land on TOP of the buttons'
        // own chrome, so they're a separate pass after super, rather than
        // inside drawBackground/drawForeground where the buttons would
        // just paint over them.
        super.render(context, mouseX, mouseY, delta);

        int level = this.handler.getPropertyDelegate().get(0);
        ButtonWidget[] levelButtons = { dirtButton, grassButton, tallButton };
        context.fill(levelButtons[level].getX() - 1, levelButtons[level].getY() - 1,
                levelButtons[level].getX() + 17, levelButtons[level].getY() + 17, 0x80FFFFFF);

        if (this.handler.getPropertyDelegate().get(1) != 0) {
            context.fill(flowerButton.getX() - 1, flowerButton.getY() - 1,
                    flowerButton.getX() + 17, flowerButton.getY() + 17, 0x80FFFFFF);
        }

        context.drawItem(ICON_DIRT, dirtButton.getX(), dirtButton.getY());
        context.drawItem(ICON_GRASS, grassButton.getX(), grassButton.getY());
        context.drawItem(ICON_TALL, tallButton.getX(), tallButton.getY());
        context.drawItem(ICON_FLOWER, flowerButton.getX(), flowerButton.getY());
    }

    @Override
    protected void drawForeground(DrawContext context, int mouseX, int mouseY) {
        context.drawText(this.textRenderer, this.title, 8, 6, 0x404040, false);
    }
}