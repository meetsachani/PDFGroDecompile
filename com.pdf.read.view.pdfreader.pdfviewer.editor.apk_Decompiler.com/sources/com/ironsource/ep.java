package com.ironsource;

import android.app.Activity;
import com.ironsource.d9;
import com.ironsource.sdk.IronSourceNetwork;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class ep implements dp {
    public void a(@NotNull Activity activity, @NotNull zj zjVar, @NotNull Map<String, String> map) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(zjVar, d9.h.p0);
        C8255OooO0o0.OooOOO0(map, "showParams");
        IronSourceNetwork.showAd(activity, zjVar, map);
    }

    public boolean a(@NotNull zj zjVar) {
        C8255OooO0o0.OooOOO0(zjVar, d9.h.p0);
        return IronSourceNetwork.isAdAvailableForInstance(zjVar);
    }
}
