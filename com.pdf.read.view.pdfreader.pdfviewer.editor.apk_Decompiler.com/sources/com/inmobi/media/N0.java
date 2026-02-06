package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class N0 extends Lambda implements Function0 {
    public final /* synthetic */ Q0 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ byte[] f4388b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public N0(Q0 q0, byte[] bArr) {
        super(0);
        this.a = q0;
        this.f4388b = bArr;
    }

    public final Object invoke() {
        this.a.d((byte) 1);
        C5810f5 f5Var = this.a.j;
        if (f5Var != null) {
            String e = Q0.e();
            StringBuilder a2 = C5871j6.a(e, "<get-TAG>(...)", "AdUnit ");
            a2.append(this.a);
            a2.append(" state - LOADING");
            ((C5825g5) f5Var).d(e, a2.toString());
        }
        C5810f5 f5Var2 = this.a.j;
        if (f5Var2 != null) {
            String e2 = Q0.e();
            C8255OooO0o0.OooOO0o(e2, "<get-TAG>(...)");
            ((C5825g5) f5Var2).c(e2, "starting load with response worker");
        }
        A v = this.a.v();
        int hashCode = this.a.hashCode();
        Q0 q0 = this.a;
        C6062w9 H = q0.H();
        C8255OooO0o0.OooOO0(H);
        C6059w6 w6Var = new C6059w6(q0, H, this.f4388b, this.a.I().l(), this.a.j);
        v.getClass();
        A.a(hashCode, w6Var);
        return Unit.INSTANCE;
    }
}
