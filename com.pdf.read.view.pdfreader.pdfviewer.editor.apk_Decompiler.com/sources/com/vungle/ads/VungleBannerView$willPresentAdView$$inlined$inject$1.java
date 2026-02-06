package com.vungle.ads;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0OO0oO.C7768HISPj7KHQ7;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import org.jetbrains.annotations.NotNull;

public final class VungleBannerView$willPresentAdView$$inlined$inject$1 extends Lambda implements Function0<C7768HISPj7KHQ7> {
    final /* synthetic */ Context $context;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VungleBannerView$willPresentAdView$$inlined$inject$1(Context context) {
        super(0);
        this.$context = context;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, oOOO0O0O.oO0OO0oO.HISPj7KHQ7] */
    @NotNull
    public final C7768HISPj7KHQ7 invoke() {
        return C7846OoooO0O.Companion.getInstance(this.$context).getService(C7768HISPj7KHQ7.class);
    }
}
