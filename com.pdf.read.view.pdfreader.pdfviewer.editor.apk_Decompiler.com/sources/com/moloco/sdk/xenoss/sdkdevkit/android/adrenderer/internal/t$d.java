package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.R7N8DF4OVS;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class t$d extends Lambda implements Function0<Unit> {
    public final /* synthetic */ C6923OooOOoo a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public t$d(C6923OooOOoo oooOOoo) {
        super(0);
        this.a = oooOOoo;
    }

    public final void a() {
        R7N8DF4OVS adShowListener = this.a.getAdShowListener();
        if (adShowListener != null) {
            adShowListener.a();
        }
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.INSTANCE;
    }
}
