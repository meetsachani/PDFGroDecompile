package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Z5 extends Lambda implements Function1 {
    public final /* synthetic */ C5745b0 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Z5(C5745b0 b0Var) {
        super(1);
        this.a = b0Var;
    }

    public final Object invoke(Object obj) {
        C5919m9 m9Var = (C5919m9) obj;
        C8255OooO0o0.OooOOO0(m9Var, "it");
        this.a.invoke(m9Var.c);
        return Unit.INSTANCE;
    }
}
