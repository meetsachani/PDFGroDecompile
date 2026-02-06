package com.inmobi.media;

import android.os.Looper;
import android.util.SparseArray;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.foundation.entity.b;
import java.util.LinkedHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o000OOoO.OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class A {
    public static final A a = new A();

    /* renamed from: b  reason: collision with root package name */
    public static final SparseArray f4327b = new SparseArray();
    public static final ThreadPoolExecutor c;

    static {
        LinkedHashMap linkedHashMap = K2.a;
        AdConfig adConfig = (AdConfig) V4.a(b.JSON_KEY_ADS, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", (J2) null);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(adConfig.getMaxPoolSize(), adConfig.getMaxPoolSize(), 5, TimeUnit.SECONDS, new LinkedBlockingQueue(), new C5960p5("A".concat("-AD")));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        c = threadPoolExecutor;
    }

    public static void a(int i, E1 e1) {
        C8255OooO0o0.OooOOO0(e1, "task");
        if (C8255OooO0o0.OooO0o(Looper.myLooper(), Looper.getMainLooper())) {
            c(i, e1);
            return;
        }
        P6 p6 = (P6) C5914m4.d.getValue();
        OooO0OO oooO0OO = new OooO0OO(i, e1);
        p6.getClass();
        p6.a.post(oooO0OO);
    }

    public static final void b(int i, E1 e1) {
        C8255OooO0o0.OooOOO0(e1, "$task");
        c(i, e1);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        return;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:12:0x002d */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void c(int r2, com.inmobi.media.E1 r3) {
        /*
            android.util.SparseArray r0 = f4327b     // Catch:{ Exception -> 0x0013 }
            java.lang.Object r1 = r0.get(r2)     // Catch:{ Exception -> 0x0013 }
            java.util.Queue r1 = (java.util.Queue) r1     // Catch:{ Exception -> 0x0013 }
            if (r1 != 0) goto L_0x0015
            java.util.LinkedList r1 = new java.util.LinkedList     // Catch:{ Exception -> 0x0013 }
            r1.<init>()     // Catch:{ Exception -> 0x0013 }
            r0.put(r2, r1)     // Catch:{ Exception -> 0x0013 }
            goto L_0x0015
        L_0x0013:
            r2 = move-exception
            goto L_0x0031
        L_0x0015:
            r1.add(r3)     // Catch:{ Exception -> 0x0013 }
            java.lang.Object r2 = r1.peek()     // Catch:{ Exception -> 0x0013 }
            com.inmobi.media.E1 r2 = (com.inmobi.media.E1) r2     // Catch:{ Exception -> 0x0013 }
            int r3 = r1.size()     // Catch:{ Exception -> 0x0013 }
            r0 = 1
            if (r3 != r0) goto L_0x003e
            if (r2 == 0) goto L_0x003e
            java.util.concurrent.ThreadPoolExecutor r3 = c     // Catch:{ OutOfMemoryError -> 0x002d }
            r3.execute(r2)     // Catch:{ OutOfMemoryError -> 0x002d }
            goto L_0x003e
        L_0x002d:
            r2.c()     // Catch:{ Exception -> 0x0013 }
            goto L_0x003e
        L_0x0031:
            com.inmobi.media.w5 r3 = com.inmobi.media.C6058w5.a
            java.lang.String r3 = "event"
            com.inmobi.media.d2 r2 = com.inmobi.media.C5765c5.a(r2, r3)
            com.inmobi.media.g6 r3 = com.inmobi.media.C6058w5.d
            r3.a((com.inmobi.media.C5777d2) r2)
        L_0x003e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.A.c(int, com.inmobi.media.E1):void");
    }
}
