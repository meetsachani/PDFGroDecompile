package com.vungle.ads;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oOo00ooo.C9918DxDJysLV5r;
import org.jetbrains.annotations.NotNull;

public final class NativeAd$registerViewForInteraction$$inlined$inject$1 extends Lambda implements Function0<C9918DxDJysLV5r> {
    final /* synthetic */ Context $context;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NativeAd$registerViewForInteraction$$inlined$inject$1(Context context) {
        super(0);
        this.$context = context;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.oOo00ooo.DxDJysLV5r, java.lang.Object] */
    @NotNull
    public final C9918DxDJysLV5r invoke() {
        return C7846OoooO0O.Companion.getInstance(this.$context).getService(C9918DxDJysLV5r.class);
    }
}
