package io.github.lucaargolo.builtinservers.mixin;

import io.github.lucaargolo.builtinservers.BuiltinServers;
import io.github.lucaargolo.builtinservers.mixed.MixedServerInfo;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.multiplayer.ServerSelectionList;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerSelectionList.OnlineServerEntry.class)
public class MixinServerEntry {

    @Shadow @Final private Minecraft minecraft;

    @Shadow @Final private JoinMultiplayerScreen screen;

    @Shadow @Final private ServerData serverData;

    private static final MutableComponent builtinservers_BADGE = Component.translatable("builtinservers.badge");
    private static final MutableComponent builtinservers_DESCRIPTION = Component.translatable("builtinservers.description");

    @Inject(at = @At("TAIL"), method = "render")
    public void bultinservers_injectBadge(GuiGraphics context, int index, int y, int x, int entryWidth, int entryHeight, int mouseX, int mouseY, boolean hovered, float tickDelta, CallbackInfo ci) {
        MixedServerInfo mixedServerInfo = (MixedServerInfo) this.serverData;
        if(BuiltinServers.CONFIG.isBadgeVisible() && mixedServerInfo.builtinservers_isBuiltin()) {
            int badgeWidth = this.minecraft.font.width(builtinservers_BADGE);
            context.drawString(this.minecraft.font, builtinservers_BADGE.withStyle(ChatFormatting.GOLD), x + entryWidth - badgeWidth - 3, y + 1 + 9, 0xFFFFFF, false);
            if(mouseX >= x + entryWidth - badgeWidth - 3 && mouseX <= x + entryWidth - 3 && mouseY >= y + 1 + 9 && mouseY <= y + 1 + 9 + 9) {
                this.screen.setTooltipForNextRenderPass(builtinservers_DESCRIPTION);
            }
        }
    }
}
