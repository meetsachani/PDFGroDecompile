package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class E1 implements Runnable {
    public final String a = "E1";

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference f4343b;
    public final Handler c;

    public E1(Object obj) {
        this.f4343b = new WeakReference(obj);
        this.c = new Handler(Looper.getMainLooper());
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:9|10|12|13) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:12:0x0036 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(com.inmobi.media.E1 r4) {
        /*
            java.lang.String r0 = "this$0"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            java.lang.ref.WeakReference r4 = r4.f4343b
            java.lang.Object r4 = r4.get()
            if (r4 == 0) goto L_0x0050
            com.inmobi.media.A r0 = com.inmobi.media.A.a
            int r4 = r4.hashCode()
            android.util.SparseArray r0 = com.inmobi.media.A.f4327b     // Catch:{ Exception -> 0x0034 }
            java.lang.Object r1 = r0.get(r4)     // Catch:{ Exception -> 0x0034 }
            java.util.Queue r1 = (java.util.Queue) r1     // Catch:{ Exception -> 0x0034 }
            if (r1 == 0) goto L_0x0050
            r1.poll()     // Catch:{ Exception -> 0x0034 }
            java.lang.Object r2 = r1.peek()     // Catch:{ Exception -> 0x0034 }
            com.inmobi.media.E1 r2 = (com.inmobi.media.E1) r2     // Catch:{ Exception -> 0x0034 }
            int r3 = r1.size()     // Catch:{ Exception -> 0x0034 }
            if (r3 <= 0) goto L_0x0039
            if (r2 == 0) goto L_0x0039
            java.util.concurrent.ThreadPoolExecutor r3 = com.inmobi.media.A.c     // Catch:{ OutOfMemoryError -> 0x0036 }
            r3.execute(r2)     // Catch:{ OutOfMemoryError -> 0x0036 }
            goto L_0x0039
        L_0x0034:
            r4 = move-exception
            goto L_0x0043
        L_0x0036:
            r2.c()     // Catch:{ Exception -> 0x0034 }
        L_0x0039:
            int r1 = r1.size()     // Catch:{ Exception -> 0x0034 }
            if (r1 != 0) goto L_0x0050
            r0.remove(r4)     // Catch:{ Exception -> 0x0034 }
            goto L_0x0050
        L_0x0043:
            com.inmobi.media.w5 r0 = com.inmobi.media.C6058w5.a
            java.lang.String r0 = "event"
            com.inmobi.media.d2 r4 = com.inmobi.media.C5765c5.a(r4, r0)
            com.inmobi.media.g6 r0 = com.inmobi.media.C6058w5.d
            r0.a((com.inmobi.media.C5777d2) r4)
        L_0x0050:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.E1.a(com.inmobi.media.E1):void");
    }

    public abstract void a();

    public final void b() {
        this.c.post(new C4299cWbN6pumKk(this, 28));
    }

    public void c() {
        String str = this.a;
        C8255OooO0o0.OooOO0o(str, "TAG");
        I6.a((byte) 1, str, "Could not execute runnable due to OutOfMemory.");
        Object obj = this.f4343b.get();
        if (obj != null) {
            A a2 = A.a;
            int hashCode = obj.hashCode();
            SparseArray sparseArray = A.f4327b;
            sparseArray.remove(hashCode);
            sparseArray.size();
        }
    }

    public final void run() {
        a();
        b();
    }
}
