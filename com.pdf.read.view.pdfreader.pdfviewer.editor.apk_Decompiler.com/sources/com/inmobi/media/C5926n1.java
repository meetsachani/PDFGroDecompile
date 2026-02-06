package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.n1  reason: case insensitive filesystem */
public final class C5926n1 extends Handler {
    public final WeakReference a;

    /* renamed from: b  reason: collision with root package name */
    public final C5911m1 f4539b = new C5911m1(this);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5926n1(Looper looper, C5984r1 r1Var) {
        super(looper);
        C8255OooO0o0.OooOOO0(looper, "looper");
        C8255OooO0o0.OooOOO0(r1Var, "assetStore");
        this.a = new WeakReference(r1Var);
    }

    public final void a() {
        try {
            sendEmptyMessage(1);
        } catch (Exception unused) {
            C5984r1 r1Var = C5984r1.a;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: com.inmobi.media.j} */
    /* JADX WARNING: type inference failed for: r5v0 */
    /* JADX WARNING: type inference failed for: r5v9 */
    /* JADX WARNING: type inference failed for: r5v10 */
    /* JADX WARNING: Can't wrap try/catch for region: R(3:80|81|100) */
    /* JADX WARNING: Can't wrap try/catch for region: R(6:39|40|41|42|43|85) */
    /* JADX WARNING: Can't wrap try/catch for region: R(6:52|53|54|55|56|93) */
    /* JADX WARNING: Code restructure failed: missing block: B:100:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:?, code lost:
        r9 = com.inmobi.media.C5984r1.a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:?, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:42:0x0098 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:54:0x00bd */
    /* JADX WARNING: Missing exception handler attribute for start block: B:80:0x015d */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:72:0x0123=Splitter:B:72:0x0123, B:42:0x0098=Splitter:B:42:0x0098, B:54:0x00bd=Splitter:B:54:0x00bd} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void handleMessage(android.os.Message r9) {
        /*
            r8 = this;
            java.lang.String r0 = "msg"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = com.inmobi.media.C5984r1.m     // Catch:{ Exception -> 0x0034 }
            boolean r0 = r0.get()     // Catch:{ Exception -> 0x0034 }
            if (r0 != 0) goto L_0x000e
            return
        L_0x000e:
            java.lang.ref.WeakReference r0 = r8.a     // Catch:{ Exception -> 0x0034 }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0034 }
            com.inmobi.media.r1 r0 = (com.inmobi.media.C5984r1) r0     // Catch:{ Exception -> 0x0034 }
            int r1 = r9.what     // Catch:{ Exception -> 0x0034 }
            r2 = 0
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == r4) goto L_0x00c5
            r4 = 4
            r6 = 3
            if (r1 == r3) goto L_0x0059
            if (r1 == r6) goto L_0x0054
            if (r1 == r4) goto L_0x0028
            goto L_0x016f
        L_0x0028:
            if (r0 == 0) goto L_0x004f
            java.lang.Object r9 = r9.obj     // Catch:{ Exception -> 0x0034 }
            boolean r0 = r9 instanceof com.inmobi.media.C5864j     // Catch:{ Exception -> 0x0034 }
            if (r0 == 0) goto L_0x0037
            r5 = r9
            com.inmobi.media.j r5 = (com.inmobi.media.C5864j) r5     // Catch:{ Exception -> 0x0034 }
            goto L_0x0037
        L_0x0034:
            r9 = move-exception
            goto L_0x0160
        L_0x0037:
            if (r5 == 0) goto L_0x004f
            com.inmobi.media.k1 r9 = com.inmobi.media.Db.a()     // Catch:{ Exception -> 0x0034 }
            r9.getClass()     // Catch:{ Exception -> 0x0034 }
            int r0 = r5.a     // Catch:{ Exception -> 0x0034 }
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ Exception -> 0x0034 }
            java.lang.String[] r0 = new java.lang.String[]{r0}     // Catch:{ Exception -> 0x0034 }
            java.lang.String r1 = "id = ?"
            r9.a(r1, r0)     // Catch:{ Exception -> 0x0034 }
        L_0x004f:
            r8.a()     // Catch:{ Exception -> 0x0034 }
            goto L_0x016f
        L_0x0054:
            r8.a()     // Catch:{ Exception -> 0x0034 }
            goto L_0x016f
        L_0x0059:
            if (r0 == 0) goto L_0x016f
            java.lang.Object r9 = r9.obj     // Catch:{ Exception -> 0x0034 }
            boolean r1 = r9 instanceof java.lang.String     // Catch:{ Exception -> 0x0034 }
            if (r1 == 0) goto L_0x0064
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x0034 }
        L_0x0064:
            if (r5 != 0) goto L_0x0067
            return
        L_0x0067:
            com.inmobi.media.k1 r9 = com.inmobi.media.Db.a()     // Catch:{ Exception -> 0x0034 }
            com.inmobi.media.j r9 = r9.b((java.lang.String) r5)     // Catch:{ Exception -> 0x0034 }
            if (r9 != 0) goto L_0x0075
            r8.a()     // Catch:{ Exception -> 0x0034 }
            return
        L_0x0075:
            boolean r1 = r9.a()     // Catch:{ Exception -> 0x0034 }
            if (r1 != 0) goto L_0x00b9
            com.inmobi.commons.core.configs.AdConfig$AssetCacheConfig r1 = com.inmobi.media.C5984r1.c     // Catch:{ Exception -> 0x0034 }
            if (r1 == 0) goto L_0x0082
            r1.getMaxRetries()     // Catch:{ Exception -> 0x0034 }
        L_0x0082:
            int r1 = r9.d     // Catch:{ Exception -> 0x0034 }
            if (r1 > 0) goto L_0x009b
            r1 = 6
            r9.l = r1     // Catch:{ Exception -> 0x0034 }
            r0.a((com.inmobi.media.C5864j) r9, (byte) r1)     // Catch:{ Exception -> 0x0034 }
            android.os.Message r0 = android.os.Message.obtain()     // Catch:{ Exception -> 0x0098 }
            r0.what = r4     // Catch:{ Exception -> 0x0098 }
            r0.obj = r9     // Catch:{ Exception -> 0x0098 }
            r8.sendMessage(r0)     // Catch:{ Exception -> 0x0098 }
            goto L_0x009a
        L_0x0098:
            com.inmobi.media.r1 r9 = com.inmobi.media.C5984r1.a     // Catch:{ Exception -> 0x0034 }
        L_0x009a:
            return
        L_0x009b:
            com.inmobi.media.c4 r1 = com.inmobi.media.C5964p9.a((boolean) r2)     // Catch:{ Exception -> 0x0034 }
            if (r1 == 0) goto L_0x00aa
            byte r1 = r9.l     // Catch:{ Exception -> 0x0034 }
            r0.a((com.inmobi.media.C5864j) r9, (byte) r1)     // Catch:{ Exception -> 0x0034 }
            com.inmobi.media.C5984r1.d()     // Catch:{ Exception -> 0x0034 }
            return
        L_0x00aa:
            com.inmobi.media.m1 r0 = r8.f4539b     // Catch:{ Exception -> 0x0034 }
            boolean r9 = com.inmobi.media.C5984r1.a((com.inmobi.media.C5864j) r9, (com.inmobi.media.C5896l1) r0)     // Catch:{ Exception -> 0x0034 }
            if (r9 == 0) goto L_0x00b4
            goto L_0x016f
        L_0x00b4:
            r8.a()     // Catch:{ Exception -> 0x0034 }
            goto L_0x016f
        L_0x00b9:
            r8.sendEmptyMessage(r6)     // Catch:{ Exception -> 0x00bd }
            goto L_0x00bf
        L_0x00bd:
            com.inmobi.media.r1 r1 = com.inmobi.media.C5984r1.a     // Catch:{ Exception -> 0x0034 }
        L_0x00bf:
            r1 = -1
            r0.a((com.inmobi.media.C5864j) r9, (byte) r1)     // Catch:{ Exception -> 0x0034 }
            goto L_0x016f
        L_0x00c5:
            if (r0 == 0) goto L_0x016f
            com.inmobi.commons.core.configs.AdConfig$AssetCacheConfig r9 = com.inmobi.media.C5984r1.c     // Catch:{ Exception -> 0x0034 }
            if (r9 != 0) goto L_0x00e2
            java.util.LinkedHashMap r9 = com.inmobi.media.K2.a     // Catch:{ Exception -> 0x0034 }
            java.lang.String r9 = "ads"
            java.lang.String r0 = com.inmobi.media.Kb.b()     // Catch:{ Exception -> 0x0034 }
            com.inmobi.commons.core.configs.Config r9 = com.inmobi.media.I2.a(r9, r0, r5)     // Catch:{ Exception -> 0x0034 }
            java.lang.String r0 = "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r9, r0)     // Catch:{ Exception -> 0x0034 }
            com.inmobi.commons.core.configs.AdConfig r9 = (com.inmobi.commons.core.configs.AdConfig) r9     // Catch:{ Exception -> 0x0034 }
            com.inmobi.commons.core.configs.AdConfig$AssetCacheConfig r9 = r9.getAssetCacheConfig()     // Catch:{ Exception -> 0x0034 }
        L_0x00e2:
            com.inmobi.media.k1 r0 = com.inmobi.media.Db.a()     // Catch:{ Exception -> 0x0034 }
            java.util.ArrayList r0 = r0.b()     // Catch:{ Exception -> 0x0034 }
            boolean r1 = r0.isEmpty()     // Catch:{ Exception -> 0x0034 }
            if (r1 == 0) goto L_0x00f5
            com.inmobi.media.C5984r1.d()     // Catch:{ Exception -> 0x0034 }
            goto L_0x016f
        L_0x00f5:
            java.lang.Object r1 = r0.get(r2)     // Catch:{ Exception -> 0x0034 }
            com.inmobi.media.j r1 = (com.inmobi.media.C5864j) r1     // Catch:{ Exception -> 0x0034 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ Exception -> 0x0034 }
        L_0x00ff:
            boolean r2 = r0.hasNext()     // Catch:{ Exception -> 0x0034 }
            if (r2 == 0) goto L_0x0116
            java.lang.Object r2 = r0.next()     // Catch:{ Exception -> 0x0034 }
            com.inmobi.media.j r2 = (com.inmobi.media.C5864j) r2     // Catch:{ Exception -> 0x0034 }
            java.util.concurrent.ConcurrentHashMap r5 = com.inmobi.media.C5984r1.k     // Catch:{ Exception -> 0x0034 }
            java.lang.String r6 = r1.f4515b     // Catch:{ Exception -> 0x0034 }
            boolean r5 = r5.containsKey(r6)     // Catch:{ Exception -> 0x0034 }
            if (r5 != 0) goto L_0x00ff
            r1 = r2
        L_0x0116:
            android.os.Message r0 = android.os.Message.obtain()     // Catch:{ Exception -> 0x0034 }
            r0.what = r4     // Catch:{ Exception -> 0x0034 }
            long r4 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0034 }
            long r6 = r1.e     // Catch:{ Exception -> 0x0034 }
            long r4 = r4 - r6
            int r2 = r9.getRetryInterval()     // Catch:{ Exception -> 0x015d }
            int r2 = r2 * 1000
            long r6 = (long) r2     // Catch:{ Exception -> 0x015d }
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L_0x013a
            int r9 = r9.getRetryInterval()     // Catch:{ Exception -> 0x015d }
            int r9 = r9 * 1000
            long r1 = (long) r9     // Catch:{ Exception -> 0x015d }
            long r1 = r1 - r4
            r8.sendMessageDelayed(r0, r1)     // Catch:{ Exception -> 0x015d }
            goto L_0x016f
        L_0x013a:
            java.util.concurrent.ConcurrentHashMap r2 = com.inmobi.media.C5984r1.k     // Catch:{ Exception -> 0x015d }
            java.lang.String r4 = r1.f4515b     // Catch:{ Exception -> 0x015d }
            boolean r2 = r2.containsKey(r4)     // Catch:{ Exception -> 0x015d }
            if (r2 == 0) goto L_0x014f
            int r9 = r9.getRetryInterval()     // Catch:{ Exception -> 0x015d }
            int r9 = r9 * 1000
            long r1 = (long) r9     // Catch:{ Exception -> 0x015d }
            r8.sendMessageDelayed(r0, r1)     // Catch:{ Exception -> 0x015d }
            goto L_0x016f
        L_0x014f:
            android.os.Message r9 = android.os.Message.obtain()     // Catch:{ Exception -> 0x015d }
            r9.what = r3     // Catch:{ Exception -> 0x015d }
            java.lang.String r0 = r1.f4515b     // Catch:{ Exception -> 0x015d }
            r9.obj = r0     // Catch:{ Exception -> 0x015d }
            r8.sendMessage(r9)     // Catch:{ Exception -> 0x015d }
            goto L_0x016f
        L_0x015d:
            com.inmobi.media.r1 r9 = com.inmobi.media.C5984r1.a     // Catch:{ Exception -> 0x0034 }
            goto L_0x016f
        L_0x0160:
            com.inmobi.media.r1 r0 = com.inmobi.media.C5984r1.a
            com.inmobi.media.w5 r0 = com.inmobi.media.C6058w5.a
            java.lang.String r0 = "event"
            com.inmobi.media.d2 r9 = com.inmobi.media.C5765c5.a(r9, r0)
            com.inmobi.media.g6 r0 = com.inmobi.media.C6058w5.d
            r0.a((com.inmobi.media.C5777d2) r9)
        L_0x016f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5926n1.handleMessage(android.os.Message):void");
    }
}
