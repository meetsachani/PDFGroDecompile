package com.inmobi.media;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class F6 extends Lambda implements Function1 {
    public final /* synthetic */ G6 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f4351b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public F6(G6 g6, Context context) {
        super(1);
        this.a = g6;
        this.f4351b = context;
    }

    public final Object invoke(Object obj) {
        C6101z6 z6Var = (C6101z6) obj;
        C8255OooO0o0.OooOOO0(z6Var, "it");
        G6 g6 = this.a;
        g6.a(this.f4351b, g6.a, z6Var);
        return Unit.INSTANCE;
    }
}
