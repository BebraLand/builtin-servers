package io.github.lucaargolo.builtinservers.mixin;

import io.github.lucaargolo.builtinservers.mixed.MixedServerInfo;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.multiplayer.ServerSelectionList;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(JoinMultiplayerScreen.class)
public abstract class MixinMultiplayerScreen extends Screen {
    @Shadow private Button editButton;
    @Shadow private Button deleteButton;
    @Shadow protected ServerSelectionList serverSelectionList;

    protected MixinMultiplayerScreen(Component title) {
        super(title);
    }

    private static final Component builtinservers_FORCED_TOOLTIP = Component.translatable("builtinservers.forced");

    @Inject(at = @At("HEAD"), method = "render")
    public void builtinservers_changeButtonTooltip(GuiGraphics context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        if(editButton.isHovered() || deleteButton.isHovered()) {
            ServerSelectionList.Entry entry = this.serverSelectionList.getSelected();
            if(entry instanceof ServerSelectionList.OnlineServerEntry serverEntry) {
                MixedServerInfo mixedServerInfo = (MixedServerInfo) serverEntry.getServerData();
                if(mixedServerInfo.builtinservers_isForced()) {
                    this.setTooltipForNextRenderPass(builtinservers_FORCED_TOOLTIP);
                }
            }
        }
    }

    @Inject(at = @At("TAIL"), method = "onSelectedChange")
    public void builtinservers_changeButtonsActivationStates(CallbackInfo ci) {
        ServerSelectionList.Entry entry = this.serverSelectionList.getSelected();
        if(entry instanceof ServerSelectionList.OnlineServerEntry serverEntry) {
            MixedServerInfo mixedServerInfo = (MixedServerInfo) serverEntry.getServerData();
            if(mixedServerInfo.builtinservers_isForced()) {
                this.editButton.active = false;
                this.deleteButton.active = false;
            }
        }

    }

}
