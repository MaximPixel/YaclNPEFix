package dev.maximpixel.yaclfix.mixin;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Style;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Screen.class)
public class ScreenMixin {
    @Inject(
            method = "handleTextClick(Lnet/minecraft/text/Style;)Z",
            at = @At("HEAD"),
            cancellable = true,
            require = 1
    )
    private void onHandleTextClick(Style style, CallbackInfoReturnable<Boolean> cir) {
        if (style == null) {
            cir.setReturnValue(false);
            cir.cancel();
        }
    }
}
