package oOOO0O0O.o00OooO0;

import android.database.DatabaseErrorHandler;
import oOOO0O0O.o00Ooo0o.C2630eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00OooO0.BsUTWEAMAI  reason: case insensitive filesystem */
public final /* synthetic */ class C2633BsUTWEAMAI implements DatabaseErrorHandler {
    public final /* synthetic */ C2630eyd3OXAZgV HISPj7KHQ7;
    public final /* synthetic */ C2634DxDJysLV5r Wja3o2vx62;

    public /* synthetic */ C2633BsUTWEAMAI(C2630eyd3OXAZgV eyd3oxazgv, C2634DxDJysLV5r dxDJysLV5r) {
        this.HISPj7KHQ7 = eyd3oxazgv;
        this.Wja3o2vx62 = dxDJysLV5r;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0046, code lost:
        if (r1 != null) goto L_0x0048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0048, code lost:
        r4 = r1.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0052, code lost:
        if (r4.hasNext() != false) goto L_0x0054;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0054, code lost:
        r1 = ((android.util.Pair) r4.next()).second;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, "second");
        oOOO0O0O.o00Ooo0o.C2630eyd3OXAZgV.HISPj7KHQ7((java.lang.String) r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0065, code lost:
        r4 = r4.getPath();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0069, code lost:
        if (r4 != null) goto L_0x006b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x006b, code lost:
        oOOO0O0O.o00Ooo0o.C2630eyd3OXAZgV.HISPj7KHQ7(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x006e, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0040, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0042 */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0040 A[ExcHandler: all (r2v3 'th' java.lang.Throwable A[CUSTOM_DECLARE]), PHI: r1 
      PHI: (r1v11 java.util.List) = (r1v3 java.util.List), (r1v4 java.util.List), (r1v4 java.util.List) binds: [B:6:0x003b, B:9:0x0042, B:10:?] A[DONT_GENERATE, DONT_INLINE], Splitter:B:6:0x003b] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCorruption(android.database.sqlite.SQLiteDatabase r4) {
        /*
            r3 = this;
            int r0 = androidx.sqlite.db.framework.HISPj7KHQ7.o0000OO0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r4)
            oOOO0O0O.o00OooO0.DxDJysLV5r r0 = r3.Wja3o2vx62
            oOOO0O0O.o00OooO0.eyd3OXAZgV r4 = oOOO0O0O.o0000O0.DxDJysLV5r.OooOOO(r0, r4)
            oOOO0O0O.o00Ooo0o.eyd3OXAZgV r0 = r3.HISPj7KHQ7
            r0.getClass()
            java.lang.String r0 = "second"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Corruption reported by sqlite on database: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r2 = ".path"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "SupportSQLite"
            android.util.Log.e(r2, r1)
            boolean r1 = r4.isOpen()
            if (r1 != 0) goto L_0x003a
            java.lang.String r4 = r4.getPath()
            if (r4 == 0) goto L_0x0097
            oOOO0O0O.o00Ooo0o.C2630eyd3OXAZgV.HISPj7KHQ7(r4)
            goto L_0x0097
        L_0x003a:
            r1 = 0
            java.util.List r1 = r4.OooO00o()     // Catch:{ SQLiteException -> 0x0042, all -> 0x0040 }
            goto L_0x0042
        L_0x0040:
            r2 = move-exception
            goto L_0x0046
        L_0x0042:
            r4.close()     // Catch:{ IOException -> 0x006f, all -> 0x0040 }
            goto L_0x006f
        L_0x0046:
            if (r1 == 0) goto L_0x0065
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r4 = r1.iterator()
        L_0x004e:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L_0x006e
            java.lang.Object r1 = r4.next()
            android.util.Pair r1 = (android.util.Pair) r1
            java.lang.Object r1 = r1.second
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r0)
            java.lang.String r1 = (java.lang.String) r1
            oOOO0O0O.o00Ooo0o.C2630eyd3OXAZgV.HISPj7KHQ7(r1)
            goto L_0x004e
        L_0x0065:
            java.lang.String r4 = r4.getPath()
            if (r4 == 0) goto L_0x006e
            oOOO0O0O.o00Ooo0o.C2630eyd3OXAZgV.HISPj7KHQ7(r4)
        L_0x006e:
            throw r2
        L_0x006f:
            if (r1 == 0) goto L_0x008e
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r4 = r1.iterator()
        L_0x0077:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L_0x0097
            java.lang.Object r1 = r4.next()
            android.util.Pair r1 = (android.util.Pair) r1
            java.lang.Object r1 = r1.second
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r0)
            java.lang.String r1 = (java.lang.String) r1
            oOOO0O0O.o00Ooo0o.C2630eyd3OXAZgV.HISPj7KHQ7(r1)
            goto L_0x0077
        L_0x008e:
            java.lang.String r4 = r4.getPath()
            if (r4 == 0) goto L_0x0097
            oOOO0O0O.o00Ooo0o.C2630eyd3OXAZgV.HISPj7KHQ7(r4)
        L_0x0097:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OooO0.C2633BsUTWEAMAI.onCorruption(android.database.sqlite.SQLiteDatabase):void");
    }
}
