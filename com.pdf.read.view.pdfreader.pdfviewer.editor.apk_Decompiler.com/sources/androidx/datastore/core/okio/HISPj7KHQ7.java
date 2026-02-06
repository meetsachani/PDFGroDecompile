package androidx.datastore.core.okio;

import oOOO0O0O.o000o0OO.OooOO0O;
import oOOO0O0O.o000o0o0.C1630HISPj7KHQ7;
import oOOO0O0O.o000o0o0.C1631Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8768OooO;
import oOOO0O0O.oO0oooOO.C8787OooOo;

public class HISPj7KHQ7 implements OooOO0O {
    private final C1630HISPj7KHQ7 closed = new C1630HISPj7KHQ7();
    private final C8768OooO fileSystem;
    private final C8787OooOo path;
    private final C1631Wja3o2vx62 serializer;

    public HISPj7KHQ7(C8768OooO oooO, C8787OooOo oooOo, C1631Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(oooO, "fileSystem");
        C8255OooO0o0.OooOOO0(oooOo, "path");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "serializer");
        this.fileSystem = oooO;
        this.path = oooOo;
        this.serializer = wja3o2vx62;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0072 A[SYNTHETIC, Splitter:B:29:0x0072] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0092 A[Catch:{ FileNotFoundException -> 0x008c }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0097 A[Catch:{ FileNotFoundException -> 0x008c }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00c4 A[SYNTHETIC, Splitter:B:57:0x00c4] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00df  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object BsUTWEAMAI(androidx.datastore.core.okio.HISPj7KHQ7 r7, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            boolean r0 = r8 instanceof androidx.datastore.core.okio.OkioReadScope$readData$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            androidx.datastore.core.okio.OkioReadScope$readData$1 r0 = (androidx.datastore.core.okio.OkioReadScope$readData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.datastore.core.okio.OkioReadScope$readData$1 r0 = new androidx.datastore.core.okio.OkioReadScope$readData$1
            r0.<init>(r7, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 2
            r5 = 0
            if (r2 == 0) goto L_0x0049
            if (r2 == r3) goto L_0x003b
            if (r2 != r4) goto L_0x0033
            java.lang.Object r7 = r0.L$0
            java.io.Closeable r7 = (java.io.Closeable) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)     // Catch:{ all -> 0x0030 }
            goto L_0x00c2
        L_0x0030:
            r8 = move-exception
            goto L_0x00d0
        L_0x0033:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003b:
            java.lang.Object r7 = r0.L$1
            java.io.Closeable r7 = (java.io.Closeable) r7
            java.lang.Object r2 = r0.L$0
            androidx.datastore.core.okio.HISPj7KHQ7 r2 = (androidx.datastore.core.okio.HISPj7KHQ7) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)     // Catch:{ all -> 0x0047 }
            goto L_0x0070
        L_0x0047:
            r8 = move-exception
            goto L_0x0081
        L_0x0049:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            r7.HISPj7KHQ7()
            oOOO0O0O.oO0oooOO.OooO r8 = r7.fileSystem     // Catch:{ FileNotFoundException -> 0x0098 }
            oOOO0O0O.oO0oooOO.OooOo r2 = r7.path     // Catch:{ FileNotFoundException -> 0x0098 }
            oOOO0O0O.oO0oooOO.Oooo000 r8 = r8.OooO0o(r2)     // Catch:{ FileNotFoundException -> 0x0098 }
            oOOO0O0O.oO0oooOO.OooOoOO r8 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0Oo(r8)     // Catch:{ FileNotFoundException -> 0x0098 }
            oOOO0O0O.o000o0o0.Wja3o2vx62 r2 = r7.serializer     // Catch:{ all -> 0x007f }
            r0.L$0 = r7     // Catch:{ all -> 0x007f }
            r0.L$1 = r8     // Catch:{ all -> 0x007f }
            r0.label = r3     // Catch:{ all -> 0x007f }
            oOOO0O0O.o000o0oo.R7N8DF4OVS r2 = (oOOO0O0O.o000o0oo.C1645R7N8DF4OVS) r2     // Catch:{ all -> 0x007f }
            androidx.datastore.preferences.core.HISPj7KHQ7 r2 = r2.HISPj7KHQ7(r8)     // Catch:{ all -> 0x007f }
            if (r2 != r1) goto L_0x006c
            return r1
        L_0x006c:
            r6 = r2
            r2 = r7
            r7 = r8
            r8 = r6
        L_0x0070:
            if (r7 == 0) goto L_0x0078
            r7.close()     // Catch:{ all -> 0x0076 }
            goto L_0x0078
        L_0x0076:
            r7 = move-exception
            goto L_0x0090
        L_0x0078:
            r7 = r5
            goto L_0x0090
        L_0x007a:
            r6 = r2
            r2 = r7
            r7 = r8
            r8 = r6
            goto L_0x0081
        L_0x007f:
            r2 = move-exception
            goto L_0x007a
        L_0x0081:
            if (r7 == 0) goto L_0x008e
            r7.close()     // Catch:{ all -> 0x0087 }
            goto L_0x008e
        L_0x0087:
            r7 = move-exception
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0O0(r8, r7)     // Catch:{ FileNotFoundException -> 0x008c }
            goto L_0x008e
        L_0x008c:
            r7 = r2
            goto L_0x0098
        L_0x008e:
            r7 = r8
            r8 = r5
        L_0x0090:
            if (r7 != 0) goto L_0x0097
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r8)     // Catch:{ FileNotFoundException -> 0x008c }
            goto L_0x00f1
        L_0x0097:
            throw r7     // Catch:{ FileNotFoundException -> 0x008c }
        L_0x0098:
            oOOO0O0O.oO0oooOO.OooO r8 = r7.fileSystem
            oOOO0O0O.oO0oooOO.OooOo r2 = r7.path
            boolean r8 = r8.cWbN6pumKk(r2)
            if (r8 == 0) goto L_0x00e4
            oOOO0O0O.oO0oooOO.OooO r8 = r7.fileSystem
            oOOO0O0O.oO0oooOO.OooOo r2 = r7.path
            oOOO0O0O.oO0oooOO.Oooo000 r8 = r8.OooO0o(r2)
            oOOO0O0O.oO0oooOO.OooOoOO r8 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0Oo(r8)
            oOOO0O0O.o000o0o0.Wja3o2vx62 r7 = r7.serializer     // Catch:{ all -> 0x00ce }
            r0.L$0 = r8     // Catch:{ all -> 0x00ce }
            r0.L$1 = r5     // Catch:{ all -> 0x00ce }
            r0.label = r4     // Catch:{ all -> 0x00ce }
            oOOO0O0O.o000o0oo.R7N8DF4OVS r7 = (oOOO0O0O.o000o0oo.C1645R7N8DF4OVS) r7     // Catch:{ all -> 0x00ce }
            androidx.datastore.preferences.core.HISPj7KHQ7 r7 = r7.HISPj7KHQ7(r8)     // Catch:{ all -> 0x00ce }
            if (r7 != r1) goto L_0x00bf
            return r1
        L_0x00bf:
            r6 = r8
            r8 = r7
            r7 = r6
        L_0x00c2:
            if (r7 == 0) goto L_0x00dd
            r7.close()     // Catch:{ all -> 0x00c8 }
            goto L_0x00dd
        L_0x00c8:
            r5 = move-exception
            goto L_0x00dd
        L_0x00ca:
            r6 = r8
            r8 = r7
            r7 = r6
            goto L_0x00d0
        L_0x00ce:
            r7 = move-exception
            goto L_0x00ca
        L_0x00d0:
            if (r7 == 0) goto L_0x00da
            r7.close()     // Catch:{ all -> 0x00d6 }
            goto L_0x00da
        L_0x00d6:
            r7 = move-exception
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0O0(r8, r7)
        L_0x00da:
            r6 = r5
            r5 = r8
            r8 = r6
        L_0x00dd:
            if (r5 != 0) goto L_0x00e3
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r8)
            goto L_0x00f1
        L_0x00e3:
            throw r5
        L_0x00e4:
            oOOO0O0O.o000o0o0.Wja3o2vx62 r7 = r7.serializer
            oOOO0O0O.o000o0oo.R7N8DF4OVS r7 = (oOOO0O0O.o000o0oo.C1645R7N8DF4OVS) r7
            r7.getClass()
            androidx.datastore.preferences.core.HISPj7KHQ7 r7 = new androidx.datastore.preferences.core.HISPj7KHQ7
            r7.<init>(r3)
            r8 = r7
        L_0x00f1:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.okio.HISPj7KHQ7.BsUTWEAMAI(androidx.datastore.core.okio.HISPj7KHQ7, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final C1631Wja3o2vx62 DxDJysLV5r() {
        return this.serializer;
    }

    public final void HISPj7KHQ7() {
        if (!(!this.closed.HISPj7KHQ7())) {
            throw new IllegalStateException("This scope has already been closed.".toString());
        }
    }

    public final C8768OooO Wja3o2vx62() {
        return this.fileSystem;
    }

    public final void close() {
        this.closed.Wja3o2vx62();
    }

    public final C8787OooOo eyd3OXAZgV() {
        return this.path;
    }
}
