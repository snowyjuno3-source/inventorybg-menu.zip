package com.example.invbg.mixin;

import com.example.invbg.BlackScreenMenu;
import com.example.invbg.Config;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InventoryScreen.class)
public abstract class InventoryScreenMixin extends Screen {
    @Unique
    private Button invbg$button;

    private InventoryScreenMixin(Component title) {
        super(title);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void invbg$addButton(CallbackInfo ci) {
        ContainerAccessor pos = (ContainerAccessor) this;
        // Small icon button to the right of the recipe book, with no On/Off text.
        invbg$button = Button.builder(Component.literal("\u25A0"), button -> minecraft.setScreen(new BlackScreenMenu(this)))
                .bounds(pos.invbg$leftPos() + 128, pos.invbg$topPos() + 61, 20, 18).build();
        addRenderableWidget(invbg$button);
    }

    // Runs after the inventory texture is drawn, just before the player model.
    // Full signatures so the build can translate the names for the real game.
    // require = 0: if this ever fails to match, the game still starts.
    @Inject(method = "renderBg(Lnet/minecraft/client/gui/GuiGraphics;FII)V", require = 0,
            at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gui/screens/inventory/InventoryScreen;renderEntityInInventoryFollowsMouse(Lnet/minecraft/client/gui/GuiGraphics;IIIIIFFFLnet/minecraft/world/entity/LivingEntity;)V"))
    private void invbg$coverBlackBox(CallbackInfo ci, @Local(argsOnly = true) GuiGraphics graphics) {
        ContainerAccessor pos = (ContainerAccessor) this;
        int x = pos.invbg$leftPos();
        int y = pos.invbg$topPos();

        // Opening the recipe book moves the inventory, so keep the button with it.
        if (invbg$button != null) {
            invbg$button.setX(x + 128);
            invbg$button.setY(y + 61);
        }

        if (!Config.blackScreen()) {
            graphics.fill(x + 26, y + 8, x + 75, y + 78, 0xFF4F4F4F);
        }
    }
}
