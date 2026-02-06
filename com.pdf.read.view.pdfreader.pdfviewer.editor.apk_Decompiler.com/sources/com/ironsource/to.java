package com.ironsource;

import android.content.Context;
import com.ironsource.d9;
import com.ironsource.sdk.IronSourceNetwork;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class to implements so {
    public void a(int i) {
        SDKUtils.setDebugMode(i);
    }

    public void b(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "controllerUrl");
        SDKUtils.setControllerUrl(str);
    }

    public void a(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull Map<String, String> map) {
        C8255OooO0o0.OooOOO0(context, "applicationContext");
        C8255OooO0o0.OooOOO0(str, d9.i.g);
        C8255OooO0o0.OooOOO0(str2, "userId");
        C8255OooO0o0.OooOOO0(map, "initParams");
        IronSourceNetwork.initSDK(context, str, str2, map);
    }

    public void a(@NotNull pp ppVar) {
        C8255OooO0o0.OooOOO0(ppVar, "onNetworkSDKInitListener");
        IronSourceNetwork.addInitListener(ppVar);
    }

    public void a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "controllerConfig");
        SDKUtils.setControllerConfig(str);
    }
}
