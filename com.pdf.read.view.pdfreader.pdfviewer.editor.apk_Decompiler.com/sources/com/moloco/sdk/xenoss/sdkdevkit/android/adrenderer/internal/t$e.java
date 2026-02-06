package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.R7N8DF4OVS;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class t$e extends Lambda implements Function1<d, Unit> {
    public final /* synthetic */ C6923OooOOoo a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public t$e(C6923OooOOoo oooOOoo) {
        super(1);
        this.a = oooOOoo;
    }

    public final void a(@NotNull d dVar) {
        C8255OooO0o0.OooOOO0(dVar, "it");
        R7N8DF4OVS adShowListener = this.a.getAdShowListener();
        if (adShowListener != null) {
            adShowListener.HISPj7KHQ7(Wja3o2vx62.OyIbF7L6XB(dVar));
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((d) obj);
        return Unit.INSTANCE;
    }
}
