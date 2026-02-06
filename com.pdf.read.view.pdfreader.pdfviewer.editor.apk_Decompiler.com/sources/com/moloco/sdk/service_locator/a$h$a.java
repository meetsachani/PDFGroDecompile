package com.moloco.sdk.service_locator;

import android.app.ActivityManager;
import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class a$h$a extends Lambda implements Function0<ActivityManager> {
    public static final a$h$a a = new a$h$a();

    public a$h$a() {
        super(0);
    }

    @NotNull
    /* renamed from: a */
    public final ActivityManager invoke() {
        Object systemService = DxDJysLV5r.eyd3OXAZgV((Context) null).getSystemService("activity");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        return (ActivityManager) systemService;
    }
}
