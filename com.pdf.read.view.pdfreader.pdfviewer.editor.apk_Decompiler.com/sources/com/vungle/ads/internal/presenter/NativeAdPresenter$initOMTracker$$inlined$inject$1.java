package com.vungle.ads.internal.presenter;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO00oO0O.C7506Wja3o2vx62;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import org.jetbrains.annotations.NotNull;

public final class NativeAdPresenter$initOMTracker$$inlined$inject$1 extends Lambda implements Function0<C7506Wja3o2vx62> {
    final /* synthetic */ Context $context;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NativeAdPresenter$initOMTracker$$inlined$inject$1(Context context) {
        super(0);
        this.$context = context;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, oOOO0O0O.oO00oO0O.Wja3o2vx62] */
    @NotNull
    public final C7506Wja3o2vx62 invoke() {
        return C7846OoooO0O.Companion.getInstance(this.$context).getService(C7506Wja3o2vx62.class);
    }
}
