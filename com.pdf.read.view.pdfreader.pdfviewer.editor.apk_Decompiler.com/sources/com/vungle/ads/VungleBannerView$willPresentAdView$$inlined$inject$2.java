package com.vungle.ads;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO00oO0O.C7504DxDJysLV5r;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import org.jetbrains.annotations.NotNull;

public final class VungleBannerView$willPresentAdView$$inlined$inject$2 extends Lambda implements Function0<C7504DxDJysLV5r> {
    final /* synthetic */ Context $context;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VungleBannerView$willPresentAdView$$inlined$inject$2(Context context) {
        super(0);
        this.$context = context;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, oOOO0O0O.oO00oO0O.DxDJysLV5r] */
    @NotNull
    public final C7504DxDJysLV5r invoke() {
        return C7846OoooO0O.Companion.getInstance(this.$context).getService(C7504DxDJysLV5r.class);
    }
}
