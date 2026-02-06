package androidx.compose.ui.text.font;

import oOOO0O0O.o000.DxDJysLV5r;
import oOOO0O0O.o0000oOO.C1332Wja3o2vx62;

public final class eyd3OXAZgV {
    private final DxDJysLV5r lock = new Object();
    /* access modifiers changed from: private */
    public final C1332Wja3o2vx62 resultCache = new C1332Wja3o2vx62();

    public final DxDJysLV5r Wja3o2vx62() {
        return this.lock;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        r5 = (oOOO0O0O.o0000oOo.C1356OooOo0) r5.invoke(new androidx.compose.ui.text.font.TypefaceRequestCache$runCached$currentTypefaceResult$1(r3, r4));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002c, code lost:
        r0 = r3.lock;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002e, code lost:
        monitor-enter(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0035, code lost:
        if (r3.resultCache.HISPj7KHQ7(r4) != null) goto L_0x0045;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003b, code lost:
        if (r5.HISPj7KHQ7() == false) goto L_0x0045;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x003d, code lost:
        r3.resultCache.Wja3o2vx62(r4, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0043, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0045, code lost:
        r4 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0047, code lost:
        monitor-exit(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0048, code lost:
        return r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x004a, code lost:
        throw r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x004b, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0053, code lost:
        throw new java.lang.IllegalStateException("Could not load font", r4);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0000oOo.C1356OooOo0 eyd3OXAZgV(oOOO0O0O.o0000oOo.C1355OooOOoo r4, kotlin.jvm.functions.Function1 r5) {
        /*
            r3 = this;
            oOOO0O0O.o000.DxDJysLV5r r0 = r3.lock
            monitor-enter(r0)
            oOOO0O0O.o0000oOO.Wja3o2vx62 r1 = r3.resultCache     // Catch:{ all -> 0x001e }
            java.lang.Object r1 = r1.HISPj7KHQ7(r4)     // Catch:{ all -> 0x001e }
            oOOO0O0O.o0000oOo.OooOo0 r1 = (oOOO0O0O.o0000oOo.C1356OooOo0) r1     // Catch:{ all -> 0x001e }
            if (r1 == 0) goto L_0x0020
            boolean r2 = r1.HISPj7KHQ7()     // Catch:{ all -> 0x001e }
            if (r2 == 0) goto L_0x0015
            monitor-exit(r0)
            return r1
        L_0x0015:
            oOOO0O0O.o0000oOO.Wja3o2vx62 r1 = r3.resultCache     // Catch:{ all -> 0x001e }
            java.lang.Object r1 = r1.eyd3OXAZgV(r4)     // Catch:{ all -> 0x001e }
            oOOO0O0O.o0000oOo.OooOo0 r1 = (oOOO0O0O.o0000oOo.C1356OooOo0) r1     // Catch:{ all -> 0x001e }
            goto L_0x0020
        L_0x001e:
            r4 = move-exception
            goto L_0x0054
        L_0x0020:
            monitor-exit(r0)
            androidx.compose.ui.text.font.TypefaceRequestCache$runCached$currentTypefaceResult$1 r0 = new androidx.compose.ui.text.font.TypefaceRequestCache$runCached$currentTypefaceResult$1     // Catch:{ Exception -> 0x004b }
            r0.<init>(r3, r4)     // Catch:{ Exception -> 0x004b }
            java.lang.Object r5 = r5.invoke(r0)     // Catch:{ Exception -> 0x004b }
            oOOO0O0O.o0000oOo.OooOo0 r5 = (oOOO0O0O.o0000oOo.C1356OooOo0) r5     // Catch:{ Exception -> 0x004b }
            oOOO0O0O.o000.DxDJysLV5r r0 = r3.lock
            monitor-enter(r0)
            oOOO0O0O.o0000oOO.Wja3o2vx62 r1 = r3.resultCache     // Catch:{ all -> 0x0043 }
            java.lang.Object r1 = r1.HISPj7KHQ7(r4)     // Catch:{ all -> 0x0043 }
            if (r1 != 0) goto L_0x0045
            boolean r1 = r5.HISPj7KHQ7()     // Catch:{ all -> 0x0043 }
            if (r1 == 0) goto L_0x0045
            oOOO0O0O.o0000oOO.Wja3o2vx62 r1 = r3.resultCache     // Catch:{ all -> 0x0043 }
            r1.Wja3o2vx62(r4, r5)     // Catch:{ all -> 0x0043 }
            goto L_0x0045
        L_0x0043:
            r4 = move-exception
            goto L_0x0049
        L_0x0045:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0043 }
            monitor-exit(r0)
            return r5
        L_0x0049:
            monitor-exit(r0)
            throw r4
        L_0x004b:
            r4 = move-exception
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Could not load font"
            r5.<init>(r0, r4)
            throw r5
        L_0x0054:
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.font.eyd3OXAZgV.eyd3OXAZgV(oOOO0O0O.o0000oOo.OooOOoo, kotlin.jvm.functions.Function1):oOOO0O0O.o0000oOo.OooOo0");
    }
}
