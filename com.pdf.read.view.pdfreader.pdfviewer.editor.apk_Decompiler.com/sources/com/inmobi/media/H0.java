package com.inmobi.media;

import androidx.core.app.NotificationCompat;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class H0 extends E1 {
    public final /* synthetic */ Q0 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ C5732a2 f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public H0(Q0 q0, String str, C5732a2 a2Var, String str2, String str3) {
        super(q0);
        this.d = q0;
        this.e = str;
        this.f = a2Var;
        this.g = str2;
        this.h = str3;
    }

    public final void a() {
        Q0 q0 = (Q0) this.f4343b.get();
        if (q0 != null) {
            try {
                C5834h m = q0.m();
                if (m != null) {
                    if (C8255OooO0o0.OooO0o(m.s(), this.e)) {
                        String F = m.F();
                        C5732a2 a2Var = this.f;
                        String str = this.g;
                        String str2 = this.h;
                        Ya ya = (Ya) a2Var;
                        ya.getClass();
                        C8255OooO0o0.OooOOO0(str, "jsCallbackNamespace");
                        C8255OooO0o0.OooOOO0(str2, "callback");
                        C8255OooO0o0.OooOOO0(F, "blob");
                        C5810f5 f5Var = ya.i;
                        if (f5Var != null) {
                            String str3 = Ya.P0;
                            C8255OooO0o0.OooOO0o(str3, "TAG");
                            ((C5825g5) f5Var).a(str3, "retrievedBlob");
                        }
                        ya.a(str, str2 + '(' + F + ");");
                        C5810f5 f5Var2 = this.d.j;
                        if (f5Var2 != null) {
                            String e2 = Q0.e();
                            C8255OooO0o0.OooOO0o(e2, "<get-TAG>(...)");
                            ((C5825g5) f5Var2).c(e2, "Returning blob ".concat(F));
                            return;
                        }
                        return;
                    }
                }
                C5810f5 f5Var3 = this.d.j;
                if (f5Var3 != null) {
                    String e3 = Q0.e();
                    C8255OooO0o0.OooOO0o(e3, "<get-TAG>(...)");
                    ((C5825g5) f5Var3).c(e3, "Returning blob as empty string");
                }
                C5732a2 a2Var2 = this.f;
                String str4 = this.g;
                String str5 = this.h;
                Ya ya2 = (Ya) a2Var2;
                ya2.getClass();
                C8255OooO0o0.OooOOO0(str4, "jsCallbackNamespace");
                C8255OooO0o0.OooOOO0(str5, "callback");
                C5810f5 f5Var4 = ya2.i;
                if (f5Var4 != null) {
                    String str6 = Ya.P0;
                    C8255OooO0o0.OooOO0o(str6, "TAG");
                    ((C5825g5) f5Var4).a(str6, "retrievedBlob");
                }
                ya2.a(str4, str5.concat("();"));
            } catch (Exception e4) {
                C5810f5 f5Var5 = this.d.j;
                if (f5Var5 != null) {
                    String e5 = Q0.e();
                    C8255OooO0o0.OooOO0o(e5, "<get-TAG>(...)");
                    ((C5825g5) f5Var5).a(e5, "Exception while getBlob", e4);
                }
                C6058w5 w5Var = C6058w5.a;
                C6058w5.d.a(C5765c5.a(e4, NotificationCompat.CATEGORY_EVENT));
            }
        }
    }
}
