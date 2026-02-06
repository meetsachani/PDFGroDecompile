package oOOO0O0O.oO0oOo00;

import kotlin.jvm.functions.Function2;

/* renamed from: oOOO0O0O.oO0oOo00.OooOOo  reason: case insensitive filesystem */
public final /* synthetic */ class C8336OooOOo implements Function2 {
    public final /* synthetic */ boolean o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ C8336OooOOo(int i, Object obj, boolean z) {
        this.o0000OO0 = i;
        this.o0000OOO = obj;
        this.o0000OO = z;
    }

    /* JADX WARNING: Removed duplicated region for block: B:67:0x012e  */
    /* JADX WARNING: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke(java.lang.Object r14, java.lang.Object r15) {
        /*
            r13 = this;
            int r0 = r13.o0000OO0
            java.lang.CharSequence r14 = (java.lang.CharSequence) r14
            java.lang.Integer r15 = (java.lang.Integer) r15
            int r15 = r15.intValue()
            switch(r0) {
                case 0: goto L_0x0146;
                default: goto L_0x000d;
            }
        L_0x000d:
            java.lang.String r0 = "$this$DelimitedRangesSequence"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r0)
            java.lang.Object r0 = r13.o0000OOO
            java.util.List r0 = (java.util.List) r0
            java.util.Collection r0 = (java.util.Collection) r0
            r1 = 0
            boolean r8 = r13.o0000OO
            r9 = 0
            r2 = 1
            if (r8 != 0) goto L_0x0085
            int r3 = r0.size()
            if (r3 != r2) goto L_0x0085
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r3 = r0 instanceof java.util.List
            if (r3 == 0) goto L_0x004a
            java.util.List r0 = (java.util.List) r0
            int r3 = r0.size()
            if (r3 == 0) goto L_0x0042
            if (r3 != r2) goto L_0x003a
            java.lang.Object r0 = r0.get(r1)
            goto L_0x005f
        L_0x003a:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r15 = "List has more than one element."
            r14.<init>(r15)
            throw r14
        L_0x0042:
            java.util.NoSuchElementException r14 = new java.util.NoSuchElementException
            java.lang.String r15 = "List is empty."
            r14.<init>(r15)
            throw r14
        L_0x004a:
            java.util.Iterator r0 = r0.iterator()
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x007d
            java.lang.Object r2 = r0.next()
            boolean r0 = r0.hasNext()
            if (r0 != 0) goto L_0x0075
            r0 = r2
        L_0x005f:
            java.lang.String r0 = (java.lang.String) r0
            r2 = 4
            int r14 = oOOO0O0O.oO0oOo00.OooOO0.o00000Oo(r14, r0, r15, r1, r2)
            if (r14 >= 0) goto L_0x006a
            goto L_0x012b
        L_0x006a:
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            kotlin.Pair r15 = new kotlin.Pair
            r15.<init>(r14, r0)
            goto L_0x012c
        L_0x0075:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r15 = "Collection has more than one element."
            r14.<init>(r15)
            throw r14
        L_0x007d:
            java.util.NoSuchElementException r14 = new java.util.NoSuchElementException
            java.lang.String r15 = "Collection is empty."
            r14.<init>(r15)
            throw r14
        L_0x0085:
            oOOO0O0O.oO0oOOoO.SJowARcXwM r3 = new oOOO0O0O.oO0oOOoO.SJowARcXwM
            if (r15 >= 0) goto L_0x008a
            r15 = r1
        L_0x008a:
            int r1 = r14.length()
            r3.<init>(r15, r1, r2)
            boolean r15 = r14 instanceof java.lang.String
            if (r15 == 0) goto L_0x00e1
            int r15 = r3.HISPj7KHQ7()
            int r1 = r3.DxDJysLV5r()
            int r10 = r3.BsUTWEAMAI()
            if (r10 <= 0) goto L_0x00a5
            if (r15 <= r1) goto L_0x00a9
        L_0x00a5:
            if (r10 >= 0) goto L_0x012b
            if (r1 > r15) goto L_0x012b
        L_0x00a9:
            r2 = r0
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r11 = r2.iterator()
        L_0x00b0:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto L_0x00ce
            java.lang.Object r12 = r11.next()
            r2 = r12
            java.lang.String r2 = (java.lang.String) r2
            r4 = r14
            java.lang.String r4 = (java.lang.String) r4
            int r6 = r2.length()
            r3 = 0
            r5 = r15
            r7 = r8
            boolean r2 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00ooo(r2, r3, r4, r5, r6, r7)
            if (r2 == 0) goto L_0x00b0
            goto L_0x00cf
        L_0x00ce:
            r12 = r9
        L_0x00cf:
            java.lang.String r12 = (java.lang.String) r12
            if (r12 == 0) goto L_0x00dd
            java.lang.Integer r14 = java.lang.Integer.valueOf(r15)
            kotlin.Pair r15 = new kotlin.Pair
            r15.<init>(r14, r12)
            goto L_0x012c
        L_0x00dd:
            if (r15 == r1) goto L_0x012b
            int r15 = r15 + r10
            goto L_0x00a9
        L_0x00e1:
            int r15 = r3.HISPj7KHQ7()
            int r7 = r3.DxDJysLV5r()
            int r10 = r3.BsUTWEAMAI()
            if (r10 <= 0) goto L_0x00f1
            if (r15 <= r7) goto L_0x00f5
        L_0x00f1:
            if (r10 >= 0) goto L_0x012b
            if (r7 > r15) goto L_0x012b
        L_0x00f5:
            r1 = r0
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r11 = r1.iterator()
        L_0x00fc:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L_0x0118
            java.lang.Object r12 = r11.next()
            r1 = r12
            java.lang.String r1 = (java.lang.String) r1
            int r5 = r1.length()
            r2 = 0
            r3 = r14
            r4 = r15
            r6 = r8
            boolean r1 = oOOO0O0O.oO0oOo00.OooOO0.o0000oo(r1, r2, r3, r4, r5, r6)
            if (r1 == 0) goto L_0x00fc
            goto L_0x0119
        L_0x0118:
            r12 = r9
        L_0x0119:
            java.lang.String r12 = (java.lang.String) r12
            if (r12 == 0) goto L_0x0127
            java.lang.Integer r14 = java.lang.Integer.valueOf(r15)
            kotlin.Pair r15 = new kotlin.Pair
            r15.<init>(r14, r12)
            goto L_0x012c
        L_0x0127:
            if (r15 == r7) goto L_0x012b
            int r15 = r15 + r10
            goto L_0x00f5
        L_0x012b:
            r15 = r9
        L_0x012c:
            if (r15 == 0) goto L_0x0145
            java.lang.Object r14 = r15.getFirst()
            java.lang.Object r15 = r15.getSecond()
            java.lang.String r15 = (java.lang.String) r15
            int r15 = r15.length()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r14, r15)
        L_0x0145:
            return r9
        L_0x0146:
            java.lang.String r0 = "$this$DelimitedRangesSequence"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r0)
            java.lang.Object r0 = r13.o0000OOO
            char[] r0 = (char[]) r0
            boolean r1 = r13.o0000OO
            int r14 = oOOO0O0O.oO0oOo00.OooOO0.o00000o0(r14, r0, r15, r1)
            if (r14 >= 0) goto L_0x0159
            r14 = 0
            goto L_0x0168
        L_0x0159:
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            r15 = 1
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r14, r15)
            r14 = r0
        L_0x0168:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOo00.C8336OooOOo.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
