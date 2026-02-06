package com.ironsource;

import com.unity3d.mediation.LevelPlay;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class tq {
    @NotNull
    private final String a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final LevelPlay.AdFormat f5260b;

    public tq(@NotNull String str, @NotNull LevelPlay.AdFormat adFormat) {
        C8255OooO0o0.OooOOO0(str, uq.d);
        C8255OooO0o0.OooOOO0(adFormat, "adFormat");
        this.a = str;
        this.f5260b = adFormat;
    }

    @NotNull
    public final String a() {
        return this.a + '_' + this.f5260b;
    }
}
