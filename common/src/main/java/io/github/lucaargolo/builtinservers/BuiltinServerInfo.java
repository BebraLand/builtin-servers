package io.github.lucaargolo.builtinservers;

import io.github.lucaargolo.builtinservers.mixed.MixedServerInfo;
import net.minecraft.client.multiplayer.ServerData;

public class BuiltinServerInfo extends ServerData {

    public BuiltinServerInfo(String name, String address, boolean forced) {
        super(name, address, Type.OTHER);
        ((MixedServerInfo) this).builtinservers_setBuiltin(true);
        ((MixedServerInfo) this).builtinservers_setForced(forced);
    }

}
