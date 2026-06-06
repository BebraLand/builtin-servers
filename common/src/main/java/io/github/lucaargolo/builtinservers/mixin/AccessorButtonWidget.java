package io.github.lucaargolo.builtinservers.mixin;

import net.minecraft.client.gui.components.Button;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Button.class)
public interface AccessorButtonWidget {

    @Accessor
    Button.OnPress getOnPress();


}
