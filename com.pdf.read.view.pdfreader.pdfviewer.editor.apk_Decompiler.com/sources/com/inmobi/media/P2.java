package com.inmobi.media;

import android.os.Message;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class P2 implements Runnable {
    public final E2 a;

    /* renamed from: b  reason: collision with root package name */
    public final Q2 f4402b;
    public final Q2 c;

    public P2(E2 e2, Q2 q2, Q2 q22) {
        C8255OooO0o0.OooOOO0(e2, "callback");
        C8255OooO0o0.OooOOO0(q2, "request");
        this.a = e2;
        this.f4402b = q2;
        this.c = q22;
    }

    public final boolean a(Q2 q2, int i, LinkedHashMap linkedHashMap) {
        if (i > q2.z) {
            for (Map.Entry key : q2.y.entrySet()) {
                S2 s2 = (S2) linkedHashMap.get((String) key.getKey());
                if (s2 != null) {
                    E2 e2 = this.a;
                    Message obtain = Message.obtain();
                    obtain.what = 6;
                    obtain.obj = s2;
                    e2.sendMessage(obtain);
                }
            }
            return true;
        }
        Thread.sleep((long) (q2.A * 1000));
        return false;
    }

    public final void run() {
        try {
            a();
        } catch (InterruptedException unused) {
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0074, code lost:
        r6 = (java.lang.String) oOOO0O0O.oO0oO0.OooOO0.o0000((r6 = (java.util.List) r6.get("cip")));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
            r9 = this;
            r0 = 0
            r1 = r0
        L_0x0002:
            com.inmobi.media.Q2 r2 = r9.f4402b
            int r3 = r2.z
            r4 = 4
            java.lang.String r5 = "accountId"
            if (r1 > r3) goto L_0x00ae
            com.inmobi.media.m9 r3 = r2.b()
            com.inmobi.media.W2 r6 = new com.inmobi.media.W2
            r6.<init>(r2, r3)
            java.util.LinkedHashMap r2 = r6.c
            boolean r3 = r6.a()
            if (r3 == 0) goto L_0x005c
            com.inmobi.media.Q2 r3 = r9.c
            if (r3 == 0) goto L_0x005c
        L_0x0020:
            int r1 = r3.z
            if (r0 > r1) goto L_0x0049
            com.inmobi.media.m9 r1 = r3.b()
            com.inmobi.media.W2 r2 = new com.inmobi.media.W2
            r2.<init>(r3, r1)
            java.util.LinkedHashMap r1 = r2.c
            boolean r2 = r2.a()
            if (r2 == 0) goto L_0x0036
            goto L_0x0049
        L_0x0036:
            r9.a(r3, r1)
            java.util.Map r2 = r3.y
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L_0x0049
            int r0 = r0 + 1
            boolean r1 = r9.a(r3, r0, r1)
            if (r1 == 0) goto L_0x0020
        L_0x0049:
            com.inmobi.media.E2 r0 = r9.a
            java.lang.String r1 = r3.B
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r5)
            android.os.Message r2 = android.os.Message.obtain()
            r2.what = r4
            r2.obj = r1
            r0.sendMessage(r2)
            return
        L_0x005c:
            com.inmobi.media.Q2 r3 = r9.f4402b
            boolean r3 = r3.C
            if (r3 == 0) goto L_0x0095
            com.inmobi.media.E2 r3 = r9.a
            com.inmobi.media.m9 r6 = r6.a
            java.util.Map r6 = r6.e
            if (r6 == 0) goto L_0x0082
            java.lang.String r7 = "cip"
            java.lang.Object r6 = r6.get(r7)
            java.util.List r6 = (java.util.List) r6
            if (r6 == 0) goto L_0x0082
            java.lang.Object r6 = oOOO0O0O.oO0oO0.OooOO0.o0000(r6)
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L_0x0082
            com.inmobi.media.U2 r7 = new com.inmobi.media.U2
            r7.<init>(r6)
            goto L_0x0084
        L_0x0082:
            com.inmobi.media.T2 r7 = com.inmobi.media.T2.a
        L_0x0084:
            java.lang.String r6 = "ipAddress"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r6)
            android.os.Message r6 = android.os.Message.obtain()
            r8 = 7
            r6.what = r8
            r6.obj = r7
            r3.sendMessage(r6)
        L_0x0095:
            com.inmobi.media.Q2 r3 = r9.f4402b
            r9.a(r3, r2)
            com.inmobi.media.Q2 r3 = r9.f4402b
            java.util.Map r3 = r3.y
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L_0x00ae
            int r1 = r1 + 1
            com.inmobi.media.Q2 r3 = r9.f4402b
            boolean r2 = r9.a(r3, r1, r2)
            if (r2 == 0) goto L_0x0002
        L_0x00ae:
            com.inmobi.media.E2 r0 = r9.a
            com.inmobi.media.Q2 r1 = r9.f4402b
            java.lang.String r1 = r1.B
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r5)
            android.os.Message r2 = android.os.Message.obtain()
            r2.what = r4
            r2.obj = r1
            r0.sendMessage(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P2.a():void");
    }

    public final void a(Q2 q2, LinkedHashMap linkedHashMap) {
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            S2 s2 = (S2) entry.getValue();
            String str = (String) entry.getKey();
            if (s2.c == null) {
                E2 e2 = this.a;
                Message obtain = Message.obtain();
                obtain.what = 6;
                obtain.obj = s2;
                e2.sendMessage(obtain);
                q2.getClass();
                C8255OooO0o0.OooOOO0(str, "configType");
                q2.y.remove(str);
            }
        }
    }
}
