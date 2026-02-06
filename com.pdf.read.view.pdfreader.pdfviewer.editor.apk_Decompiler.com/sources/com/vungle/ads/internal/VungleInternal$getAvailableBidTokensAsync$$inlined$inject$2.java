package com.vungle.ads.internal;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0OO0oO.R7N8DF4OVS;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import org.jetbrains.annotations.NotNull;

public final class VungleInternal$getAvailableBidTokensAsync$$inlined$inject$2 extends Lambda implements Function0<R7N8DF4OVS> {
    final /* synthetic */ Context $context;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VungleInternal$getAvailableBidTokensAsync$$inlined$inject$2(Context context) {
        super(0);
        this.$context = context;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, oOOO0O0O.oO0OO0oO.R7N8DF4OVS] */
    @NotNull
    public final R7N8DF4OVS invoke() {
        return C7846OoooO0O.Companion.getInstance(this.$context).getService(R7N8DF4OVS.class);
    }
}
