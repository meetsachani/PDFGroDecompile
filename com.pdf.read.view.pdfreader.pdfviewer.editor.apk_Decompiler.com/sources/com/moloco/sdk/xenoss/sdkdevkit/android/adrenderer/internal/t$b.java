package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

public final /* synthetic */ class t$b extends FunctionReferenceImpl implements Function0<Unit> {
    public t$b(Object obj) {
        super(0, obj, C6923OooOOoo.class, "detachMraidViewFromAdViewWrapper", "detachMraidViewFromAdViewWrapper()V", 0);
    }

    public final void a() {
        int i = C6923OooOOoo.o0000oOO;
        ((C6923OooOOoo) this.receiver).setAdView((View) null);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.INSTANCE;
    }
}
