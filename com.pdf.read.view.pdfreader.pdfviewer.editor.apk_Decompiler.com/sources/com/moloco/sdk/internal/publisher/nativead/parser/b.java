package com.moloco.sdk.internal.publisher.nativead.parser;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class b extends Exception {
    public final int a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final HISPj7KHQ7 f6334b;

    public b(int i, @NotNull HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "errorSubType");
        this.a = i;
        this.f6334b = hISPj7KHQ7;
    }

    public final int a() {
        return this.a;
    }

    @NotNull
    public final HISPj7KHQ7 b() {
        return this.f6334b;
    }
}
