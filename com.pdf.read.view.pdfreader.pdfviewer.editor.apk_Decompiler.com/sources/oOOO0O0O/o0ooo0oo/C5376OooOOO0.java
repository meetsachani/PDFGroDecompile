package oOOO0O0O.o0Ooo0oO;

/* renamed from: oOOO0O0O.o0Ooo0oO.OooOOO0  reason: case insensitive filesystem */
public final class C5376OooOOO0 {
    private final String className;
    private final C5374OooOO0o holderHead;
    private C5374OooOO0o holderTail;
    private boolean omitEmptyValues = false;
    private boolean omitNullValues = false;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o0Ooo0oO.OooOO0o, java.lang.Object] */
    public C5376OooOOO0(String str) {
        ? obj = new Object();
        this.holderHead = obj;
        this.holderTail = obj;
        this.className = str;
    }

    public final void BsUTWEAMAI(String str, boolean z) {
        cWbN6pumKk(str, String.valueOf(z));
    }

    public final void DxDJysLV5r(String str, double d) {
        cWbN6pumKk(str, String.valueOf(d));
    }

    public final void HISPj7KHQ7(int i, String str) {
        cWbN6pumKk(str, String.valueOf(i));
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o0Ooo0oO.OooOO0o, java.lang.Object] */
    public final C5374OooOO0o R7N8DF4OVS() {
        ? obj = new Object();
        this.holderTail.eyd3OXAZgV = obj;
        this.holderTail = obj;
        return obj;
    }

    public final void SJowARcXwM() {
        this.omitNullValues = true;
    }

    public final void Wja3o2vx62(long j, String str) {
        cWbN6pumKk(str, String.valueOf(j));
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o0Ooo0oO.OooOO0o, java.lang.Object] */
    public final void cWbN6pumKk(String str, String str2) {
        ? obj = new Object();
        this.holderTail.eyd3OXAZgV = obj;
        this.holderTail = obj;
        obj.Wja3o2vx62 = str2;
        obj.HISPj7KHQ7 = str;
    }

    public final void eyd3OXAZgV(Object obj, String str) {
        C5374OooOO0o R7N8DF4OVS = R7N8DF4OVS();
        R7N8DF4OVS.Wja3o2vx62 = obj;
        R7N8DF4OVS.HISPj7KHQ7 = str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0037, code lost:
        if (((java.lang.CharSequence) r5).length() == 0) goto L_0x0039;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006f, code lost:
        if (java.lang.reflect.Array.getLength(r5) == 0) goto L_0x0039;
     */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00a5 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String toString() {
        /*
            r9 = this;
            boolean r0 = r9.omitNullValues
            boolean r1 = r9.omitEmptyValues
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r3 = 32
            r2.<init>(r3)
            java.lang.String r3 = r9.className
            r2.append(r3)
            r3 = 123(0x7b, float:1.72E-43)
            r2.append(r3)
            oOOO0O0O.o0Ooo0oO.OooOO0o r3 = r9.holderHead
            oOOO0O0O.o0Ooo0oO.OooOO0o r3 = r3.eyd3OXAZgV
            java.lang.String r4 = ""
        L_0x001b:
            if (r3 == 0) goto L_0x00a9
            java.lang.Object r5 = r3.Wja3o2vx62
            boolean r6 = r3 instanceof oOOO0O0O.o0Ooo0oO.C5373OooOO0O
            r7 = 1
            if (r6 != 0) goto L_0x0074
            if (r5 != 0) goto L_0x0029
            if (r0 != 0) goto L_0x00a5
            goto L_0x0074
        L_0x0029:
            if (r1 == 0) goto L_0x0074
            boolean r6 = r5 instanceof java.lang.CharSequence
            r8 = 0
            if (r6 == 0) goto L_0x003b
            r6 = r5
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            int r6 = r6.length()
            if (r6 != 0) goto L_0x0072
        L_0x0039:
            r8 = r7
            goto L_0x0072
        L_0x003b:
            boolean r6 = r5 instanceof java.util.Collection
            if (r6 == 0) goto L_0x0047
            r6 = r5
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r8 = r6.isEmpty()
            goto L_0x0072
        L_0x0047:
            boolean r6 = r5 instanceof java.util.Map
            if (r6 == 0) goto L_0x0053
            r6 = r5
            java.util.Map r6 = (java.util.Map) r6
            boolean r8 = r6.isEmpty()
            goto L_0x0072
        L_0x0053:
            boolean r6 = r5 instanceof com.google.common.base.Optional
            if (r6 == 0) goto L_0x0061
            r6 = r5
            com.google.common.base.Optional r6 = (com.google.common.base.Optional) r6
            boolean r6 = r6.isPresent()
            r8 = r6 ^ 1
            goto L_0x0072
        L_0x0061:
            java.lang.Class r6 = r5.getClass()
            boolean r6 = r6.isArray()
            if (r6 == 0) goto L_0x0072
            int r6 = java.lang.reflect.Array.getLength(r5)
            if (r6 != 0) goto L_0x0072
            goto L_0x0039
        L_0x0072:
            if (r8 != 0) goto L_0x00a5
        L_0x0074:
            r2.append(r4)
            java.lang.String r4 = r3.HISPj7KHQ7
            if (r4 == 0) goto L_0x0083
            r2.append(r4)
            r4 = 61
            r2.append(r4)
        L_0x0083:
            if (r5 == 0) goto L_0x00a0
            java.lang.Class r4 = r5.getClass()
            boolean r4 = r4.isArray()
            if (r4 == 0) goto L_0x00a0
            java.lang.Object[] r4 = new java.lang.Object[]{r5}
            java.lang.String r4 = java.util.Arrays.deepToString(r4)
            int r5 = r4.length()
            int r5 = r5 - r7
            r2.append(r4, r7, r5)
            goto L_0x00a3
        L_0x00a0:
            r2.append(r5)
        L_0x00a3:
            java.lang.String r4 = ", "
        L_0x00a5:
            oOOO0O0O.o0Ooo0oO.OooOO0o r3 = r3.eyd3OXAZgV
            goto L_0x001b
        L_0x00a9:
            r0 = 125(0x7d, float:1.75E-43)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Ooo0oO.C5376OooOOO0.toString():java.lang.String");
    }
}
