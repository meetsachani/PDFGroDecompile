package com.vungle.ads.internal;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0OO00O.cWbN6pumKk;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import org.jetbrains.annotations.NotNull;

public final class VungleInternal$getAvailableBidTokens$$inlined$inject$1 extends Lambda implements Function0<cWbN6pumKk> {
    final /* synthetic */ Context $context;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VungleInternal$getAvailableBidTokens$$inlined$inject$1(Context context) {
        super(0);
        this.$context = context;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.oO0OO00O.cWbN6pumKk, java.lang.Object] */
    @NotNull
    public final cWbN6pumKk invoke() {
        return C7846OoooO0O.Companion.getInstance(this.$context).getService(cWbN6pumKk.class);
    }
}
