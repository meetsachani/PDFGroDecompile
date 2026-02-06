package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6957OooOO0o;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;

public final class h$g extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ C3036Oooo0oO a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h$g(C3036Oooo0oO oooo0oO) {
        super(1);
        this.a = oooo0oO;
    }

    public final void a(boolean z) {
        this.a.setValue(new C6957OooOO0o(Boolean.valueOf(z)));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }
}
