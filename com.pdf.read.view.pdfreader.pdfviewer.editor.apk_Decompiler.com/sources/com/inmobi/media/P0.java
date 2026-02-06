package com.inmobi.media;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class P0 extends E1 {
    public final /* synthetic */ Q0 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public P0(Q0 q0, String str, String str2) {
        super(q0);
        this.d = q0;
        this.e = str;
        this.f = str2;
    }

    public final void a() {
        Q0 q0 = (Q0) this.f4343b.get();
        if (q0 != null) {
            C5834h m = q0.m();
            if (m == null || !C8255OooO0o0.OooO0o(m.s(), this.e)) {
                C5810f5 f5Var = this.d.j;
                if (f5Var != null) {
                    String e2 = Q0.e();
                    C8255OooO0o0.OooOO0o(e2, "<get-TAG>(...)");
                    ((C5825g5) f5Var).b(e2, "Impression ID is null for saveBlob");
                    return;
                }
                return;
            }
            Q0.a(q0, m, this.f);
            C5810f5 f5Var2 = this.d.j;
            if (f5Var2 != null) {
                String e3 = Q0.e();
                StringBuilder a = C5871j6.a(e3, "<get-TAG>(...)", "Updated blob ");
                a.append(this.f);
                ((C5825g5) f5Var2).c(e3, a.toString());
            }
        }
    }
}
