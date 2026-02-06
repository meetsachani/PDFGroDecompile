package com.inmobi.media;

import com.ironsource.qt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.t1  reason: case insensitive filesystem */
public final class C6012t1 extends Lambda implements Function1 {
    public final /* synthetic */ C6026u1 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6012t1(C6026u1 u1Var) {
        super(1);
        this.a = u1Var;
    }

    public final Object invoke(Object obj) {
        C5919m9 m9Var = (C5919m9) obj;
        C8255OooO0o0.OooOOO0(m9Var, qt.n);
        if (m9Var.b()) {
            C5810f5 f5Var = this.a.a.a.d;
            if (f5Var != null) {
                String str = Y5.a;
                C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
                ((C5825g5) f5Var).b(str, "asyncPing Failed");
            }
        } else {
            C5810f5 f5Var2 = this.a.a.a.d;
            if (f5Var2 != null) {
                String str2 = Y5.a;
                C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).a(str2, "asyncPing Successful");
            }
        }
        return Unit.INSTANCE;
    }
}
