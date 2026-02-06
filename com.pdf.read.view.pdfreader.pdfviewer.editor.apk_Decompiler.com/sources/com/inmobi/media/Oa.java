package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Oa extends Lambda implements Function1 {
    public final /* synthetic */ Ya a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Oa(Ya ya) {
        super(1);
        this.a = ya;
    }

    public final Object invoke(Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        Ya ya = this.a;
        C5810f5 f5Var = ya.i;
        if (f5Var != null) {
            String str = Ya.P0;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "onRenderProcessGone");
        }
        ya.getListener().a(ya, booleanValue);
        return Unit.INSTANCE;
    }
}
