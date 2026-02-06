package com.moloco.sdk.xenoss.sdkdevkit.android.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O00o0.C7689OooOo0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class a$a extends Lambda implements Function1<C7689OooOo0O, Unit> {
    public final /* synthetic */ long a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a$a(long j) {
        super(1);
        this.a = j;
    }

    public final void a(@NotNull C7689OooOo0O oooOo0O) {
        C8255OooO0o0.OooOOO0(oooOo0O, "$this$timeout");
        oooOo0O.cWbN6pumKk(Long.valueOf(this.a));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((C7689OooOo0O) obj);
        return Unit.INSTANCE;
    }
}
