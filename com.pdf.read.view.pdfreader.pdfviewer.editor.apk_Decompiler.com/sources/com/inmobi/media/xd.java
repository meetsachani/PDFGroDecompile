package com.inmobi.media;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class xd extends Lambda implements Function0 {
    public final /* synthetic */ yd a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public xd(yd ydVar) {
        super(0);
        this.a = ydVar;
    }

    public static final void a(yd ydVar) {
        C8255OooO0o0.OooOOO0(ydVar, "this$0");
        ydVar.c.post((td) ydVar.k.getValue());
    }

    /* renamed from: a */
    public final Runnable invoke() {
        return new C6573cWbN6pumKk(this.a, 15);
    }
}
