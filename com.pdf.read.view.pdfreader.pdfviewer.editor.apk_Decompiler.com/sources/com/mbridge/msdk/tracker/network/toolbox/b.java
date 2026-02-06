package com.mbridge.msdk.tracker.network.toolbox;

import android.text.TextUtils;
import com.ironsource.ko;
import com.mbridge.msdk.tracker.network.m;
import com.mbridge.msdk.tracker.network.p;
import com.mbridge.msdk.tracker.network.t;

public class b implements m {
    private final a a;

    /* renamed from: b  reason: collision with root package name */
    protected final c f6024b;

    public b(a aVar) {
        this(aVar, new c(4096));
    }

    private static p b(t<?> tVar) {
        if (tVar == null) {
            return null;
        }
        try {
            if (!tVar.a() || TextUtils.isEmpty(tVar.t())) {
                return null;
            }
            p pVar = new p(tVar.p(), tVar.g() == 0 ? ko.a : ko.f4878b);
            pVar.d("queue");
            pVar.e(tVar.d("local_id"));
            pVar.a(tVar.d("ad_type"));
            pVar.i(tVar.r());
            tVar.a(pVar);
            return pVar;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0091  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.mbridge.msdk.tracker.network.q a(com.mbridge.msdk.tracker.network.t<?> r20) throws com.mbridge.msdk.tracker.network.b0 {
        /*
            r19 = this;
            r1 = r19
            r8 = r20
            long r9 = android.os.SystemClock.elapsedRealtime()
            com.mbridge.msdk.tracker.network.p r11 = b(r20)
        L_0x000c:
            java.util.Collections.emptyList()
            r2 = 0
            com.mbridge.msdk.tracker.network.b$a r0 = r20.d()     // Catch:{ IOException -> 0x007f }
            java.util.Map r0 = com.mbridge.msdk.tracker.network.toolbox.f.a((com.mbridge.msdk.tracker.network.b.a) r0)     // Catch:{ IOException -> 0x007f }
            com.mbridge.msdk.tracker.network.toolbox.a r3 = r1.a     // Catch:{ IOException -> 0x007f }
            com.mbridge.msdk.tracker.network.toolbox.g r3 = r3.a(r8, r0)     // Catch:{ IOException -> 0x007f }
            int r13 = r3.d()     // Catch:{ IOException -> 0x0037 }
            a(r11, r13)     // Catch:{ IOException -> 0x0037 }
            java.util.List r0 = r3.c()     // Catch:{ IOException -> 0x0037 }
            r4 = 304(0x130, float:4.26E-43)
            if (r13 != r4) goto L_0x003c
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch:{ IOException -> 0x0037 }
            long r4 = r4 - r9
            com.mbridge.msdk.tracker.network.q r0 = com.mbridge.msdk.tracker.network.toolbox.k.a(r8, r4, r0)     // Catch:{ IOException -> 0x0037 }
            return r0
        L_0x0037:
            r0 = move-exception
            r7 = r2
            r6 = r3
        L_0x003a:
            r3 = r0
            goto L_0x0083
        L_0x003c:
            java.io.InputStream r4 = r3.a()     // Catch:{ IOException -> 0x0037 }
            if (r4 == 0) goto L_0x004d
            int r5 = r3.b()     // Catch:{ IOException -> 0x0037 }
            com.mbridge.msdk.tracker.network.toolbox.c r6 = r1.f6024b     // Catch:{ IOException -> 0x0037 }
            byte[] r4 = com.mbridge.msdk.tracker.network.toolbox.k.a((java.io.InputStream) r4, (int) r5, (com.mbridge.msdk.tracker.network.toolbox.c) r6, (com.mbridge.msdk.tracker.network.p) r11)     // Catch:{ IOException -> 0x0037 }
            goto L_0x0050
        L_0x004d:
            r4 = 0
            byte[] r4 = new byte[r4]     // Catch:{ IOException -> 0x0037 }
        L_0x0050:
            long r5 = android.os.SystemClock.elapsedRealtime()     // Catch:{ IOException -> 0x0075 }
            long r5 = r5 - r9
            com.mbridge.msdk.tracker.network.toolbox.k.a((long) r5, (com.mbridge.msdk.tracker.network.t<?>) r8, (byte[]) r4, (int) r13)     // Catch:{ IOException -> 0x0075 }
            r5 = 200(0xc8, float:2.8E-43)
            if (r13 < r5) goto L_0x0079
            r5 = 299(0x12b, float:4.19E-43)
            if (r13 > r5) goto L_0x0079
            r5 = 1
            a(r11, r5, r2)     // Catch:{ IOException -> 0x0075 }
            com.mbridge.msdk.tracker.network.q r2 = new com.mbridge.msdk.tracker.network.q     // Catch:{ IOException -> 0x0075 }
            long r5 = android.os.SystemClock.elapsedRealtime()     // Catch:{ IOException -> 0x0075 }
            long r16 = r5 - r9
            r15 = 0
            r12 = r2
            r14 = r4
            r18 = r0
            r12.<init>(r13, r14, r15, r16, r18)     // Catch:{ IOException -> 0x0075 }
            return r2
        L_0x0075:
            r0 = move-exception
            r6 = r3
            r7 = r4
            goto L_0x003a
        L_0x0079:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ IOException -> 0x0075 }
            r0.<init>()     // Catch:{ IOException -> 0x0075 }
            throw r0     // Catch:{ IOException -> 0x0075 }
        L_0x007f:
            r0 = move-exception
            r3 = r0
            r6 = r2
            r7 = r6
        L_0x0083:
            java.lang.String r0 = r3.getMessage()
            java.lang.String r2 = "timeout"
            boolean r0 = android.text.TextUtils.equals(r0, r2)
            if (r0 == 0) goto L_0x0091
            r0 = 3
            goto L_0x0092
        L_0x0091:
            r0 = 2
        L_0x0092:
            a(r11, r0, r3)
            r2 = r20
            r4 = r9
            com.mbridge.msdk.tracker.network.toolbox.k$b r0 = com.mbridge.msdk.tracker.network.toolbox.k.a(r2, r3, r4, r6, r7)
            com.mbridge.msdk.tracker.network.toolbox.k.a((com.mbridge.msdk.tracker.network.t<?>) r8, (com.mbridge.msdk.tracker.network.toolbox.k.b) r0)
            goto L_0x000c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.tracker.network.toolbox.b.a(com.mbridge.msdk.tracker.network.t):com.mbridge.msdk.tracker.network.q");
    }

    public b(a aVar, c cVar) {
        this.a = aVar;
        this.f6024b = cVar;
    }

    private static void a(p pVar, int i, Exception exc) {
        if (pVar != null) {
            try {
                pVar.a(exc);
                pVar.a(i);
            } catch (Exception unused) {
            }
        }
    }

    private static void a(p pVar, int i) {
        if (pVar != null) {
            try {
                pVar.b(i);
            } catch (Exception unused) {
            }
        }
    }
}
