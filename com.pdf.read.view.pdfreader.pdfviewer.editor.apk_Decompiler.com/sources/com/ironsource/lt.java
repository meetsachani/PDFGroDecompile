package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class lt implements gi {
    public void a(@NotNull Context context, @NotNull String str, int i) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "key");
        IronSourceUtils.saveIntToSharedPrefs(context, str, i);
    }

    public int b(@NotNull Context context, @NotNull String str, int i) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "key");
        return IronSourceUtils.getIntFromSharedPrefs(context, str, i);
    }

    public void a(@NotNull Context context, @NotNull String str, long j) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "key");
        IronSourceUtils.saveLongToSharedPrefs(context, str, j);
    }

    public long b(@NotNull Context context, @NotNull String str, long j) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "key");
        return IronSourceUtils.getLongFromSharedPrefs(context, str, j);
    }
}
