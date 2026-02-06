package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.sdk.controller.f;
import java.util.UUID;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class fo extends e1 {
    public fo() {
        this(tf.a.a(), "", (Placement) null, 4, (C8263OyIbF7L6XB) null);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public fo(@NotNull UUID uuid, @NotNull String str, @Nullable Placement placement) {
        super(IronSource.AD_UNIT.NATIVE_AD, uuid, str, placement, (jv) null, (Double) null, 48, (C8263OyIbF7L6XB) null);
        C8255OooO0o0.OooOOO0(uuid, f.b.c);
        C8255OooO0o0.OooOOO0(str, "adUnitId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fo(UUID uuid, String str, Placement placement, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(uuid, str, (i & 4) != 0 ? null : placement);
    }
}
