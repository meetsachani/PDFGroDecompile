package com.ironsource;

import android.content.Context;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public final class bb {
    @NotNull
    public static final bb a = new bb();

    private bb() {
    }

    public final int a(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return a(context, context.getResources().getDisplayMetrics().heightPixels);
    }

    public final int b(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return a(context, context.getResources().getDisplayMetrics().widthPixels);
    }

    private final int a(Context context, int i) {
        return C8275HISPj7KHQ7.OoooOO0(((float) i) / context.getResources().getDisplayMetrics().density);
    }
}
