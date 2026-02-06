package com.inmobi.media;

import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.pb  reason: case insensitive filesystem */
public final class C5966pb implements Runnable {
    public final C5921mb a;

    /* renamed from: b  reason: collision with root package name */
    public final C5936nb f4555b;

    public C5966pb(C5921mb mbVar, C5936nb nbVar) {
        C8255OooO0o0.OooOOO0(mbVar, "request");
        this.a = mbVar;
        this.f4555b = nbVar;
    }

    /* JADX WARNING: type inference failed for: r7v5, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public static final void a(C5966pb pbVar, C5981qb qbVar) {
        C8255OooO0o0.OooOOO0(pbVar, "this$0");
        C8255OooO0o0.OooOOO0(qbVar, "$response");
        C5921mb mbVar = pbVar.a;
        mbVar.getClass();
        C5889k9 k9Var = mbVar.l;
        if (k9Var != null) {
            C5919m9 m9Var = new C5919m9();
            byte[] bArr = qbVar.c;
            if (bArr != null) {
                if (bArr.length == 0) {
                    m9Var.f4534b = new byte[0];
                } else {
                    byte[] bArr2 = new byte[bArr.length];
                    m9Var.f4534b = bArr2;
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                }
            }
            m9Var.e = qbVar.f4559b;
            m9Var.d = qbVar.e;
            m9Var.c = qbVar.a;
            C8255OooO0o0.OooOOO0(k9Var.a, "request");
            k9Var.f4522b.invoke(m9Var);
        }
        mbVar.l = null;
        try {
            C5951ob.a.remove(mbVar);
        } catch (Exception unused) {
        }
    }

    public final void run() {
        this.a.getClass();
        C5981qb a2 = C5844h9.a(this.a, (Function2) this.f4555b);
        C5859i9 i9Var = a2.a;
        if ((i9Var != null ? i9Var.a : null) != C5764c4.m) {
            P6 p6 = (P6) C5914m4.d.getValue();
            C6530OooOO0o oooOO0o = new C6530OooOO0o(15, (Object) this, (Object) a2);
            p6.getClass();
            p6.a.post(oooOO0o);
            this.a.getClass();
        }
    }
}
