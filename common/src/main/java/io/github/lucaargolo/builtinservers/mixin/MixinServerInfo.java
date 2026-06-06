package io.github.lucaargolo.builtinservers.mixin;

import io.github.lucaargolo.builtinservers.mixed.MixedServerInfo;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.nbt.CompoundTag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerData.class)
public class MixinServerInfo implements MixedServerInfo {

    private boolean builtinservers_isBuiltin;
    private boolean builtinservers_isForced;

    @Override
    public boolean builtinservers_isBuiltin() {
        return builtinservers_isBuiltin;
    }

    public void builtinservers_setBuiltin(boolean value) {
        this.builtinservers_isBuiltin = value;
    }

    @Override
    public boolean builtinservers_isForced() {
        return builtinservers_isForced;
    }

    @Override
    public void builtinservers_setForced(boolean value) {
        this.builtinservers_isForced = value;
    }

    @Inject(at = @At("RETURN"), method = "write")
    public void builtinservers_injectCustomDataToNbt(CallbackInfoReturnable<CompoundTag> cir) {
        CompoundTag nbtCompound = cir.getReturnValue();
        nbtCompound.putBoolean("builtinservers_isBuiltin", builtinservers_isBuiltin);
        nbtCompound.putBoolean("builtinservers_isForced", builtinservers_isForced);
    }

    @Inject(at = @At("RETURN"), method = "read")
    private static void builtinservers_readCustomDataFromNbt(CompoundTag root, CallbackInfoReturnable<ServerData> cir) {
        ServerData serverInfo = cir.getReturnValue();
        MixedServerInfo mixedServerInfo = (MixedServerInfo) serverInfo;
        mixedServerInfo.builtinservers_setBuiltin(root.getBoolean("builtinservers_isBuiltin"));
        mixedServerInfo.builtinservers_setForced(root.getBoolean("builtinservers_isForced"));
    }

}
