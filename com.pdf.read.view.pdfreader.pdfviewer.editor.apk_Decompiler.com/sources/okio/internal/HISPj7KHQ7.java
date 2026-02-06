package okio.internal;

public abstract class HISPj7KHQ7 {
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00f1, code lost:
        if (r0 != false) goto L_0x00f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00f3, code lost:
        if (r14 != 0) goto L_0x0141;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00f5, code lost:
        r6.addLast(r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00fc, code lost:
        r7 = r6;
        r6 = r1;
        r1 = r0;
        r0 = r2;
        r2 = r3.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0135, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0136, code lost:
        r7 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0137, code lost:
        r7.removeLast();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x013a, code lost:
        throw r0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00b8  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0107 A[Catch:{ all -> 0x005c }] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0143  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x015a  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x012f A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object HISPj7KHQ7(oOOO0O0O.oO0oOOoo.C8312OooO0OO r21, oOOO0O0O.oO0oooOO.C8768OooO r22, oOOO0O0O.oO0oO0.OooO0o r23, oOOO0O0O.oO0oooOO.C8787OooOo r24, boolean r25, boolean r26, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r27) {
        /*
            r0 = r21
            r1 = r24
            r2 = r26
            r3 = r27
            boolean r4 = r3 instanceof okio.internal.FileSystem$collectRecursively$1
            if (r4 == 0) goto L_0x001b
            r4 = r3
            okio.internal.-FileSystem$collectRecursively$1 r4 = (okio.internal.FileSystem$collectRecursively$1) r4
            int r5 = r4.label
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L_0x001b
            int r5 = r5 - r6
            r4.label = r5
            goto L_0x0020
        L_0x001b:
            okio.internal.-FileSystem$collectRecursively$1 r4 = new okio.internal.-FileSystem$collectRecursively$1
            r4.<init>(r3)
        L_0x0020:
            java.lang.Object r3 = r4.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r5 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r6 = r4.label
            r7 = 1
            r8 = 3
            r9 = 2
            r10 = 0
            if (r6 == 0) goto L_0x007d
            if (r6 == r7) goto L_0x005f
            if (r6 == r9) goto L_0x003f
            if (r6 != r8) goto L_0x0037
            kotlin.Wja3o2vx62.Wja3o2vx62(r3)
            goto L_0x0157
        L_0x0037:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x003f:
            boolean r0 = r4.Z$1
            boolean r1 = r4.Z$0
            java.lang.Object r2 = r4.L$4
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r6 = r4.L$3
            oOOO0O0O.oO0oooOO.OooOo r6 = (oOOO0O0O.oO0oooOO.C8787OooOo) r6
            java.lang.Object r7 = r4.L$2
            oOOO0O0O.oO0oO0.OooO0o r7 = (oOOO0O0O.oO0oO0.OooO0o) r7
            java.lang.Object r11 = r4.L$1
            oOOO0O0O.oO0oooOO.OooO r11 = (oOOO0O0O.oO0oooOO.C8768OooO) r11
            java.lang.Object r12 = r4.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r12 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r12
            kotlin.Wja3o2vx62.Wja3o2vx62(r3)     // Catch:{ all -> 0x005c }
            goto L_0x0101
        L_0x005c:
            r0 = move-exception
            goto L_0x0137
        L_0x005f:
            boolean r0 = r4.Z$1
            boolean r1 = r4.Z$0
            java.lang.Object r2 = r4.L$3
            oOOO0O0O.oO0oooOO.OooOo r2 = (oOOO0O0O.oO0oooOO.C8787OooOo) r2
            java.lang.Object r6 = r4.L$2
            oOOO0O0O.oO0oO0.OooO0o r6 = (oOOO0O0O.oO0oO0.OooO0o) r6
            java.lang.Object r11 = r4.L$1
            oOOO0O0O.oO0oooOO.OooO r11 = (oOOO0O0O.oO0oooOO.C8768OooO) r11
            java.lang.Object r12 = r4.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r12 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r12
            kotlin.Wja3o2vx62.Wja3o2vx62(r3)
            r20 = r2
            r2 = r0
            r0 = r1
            r1 = r20
            goto L_0x00a6
        L_0x007d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r3)
            if (r2 != 0) goto L_0x009d
            r4.L$0 = r0
            r3 = r22
            r4.L$1 = r3
            r6 = r23
            r4.L$2 = r6
            r4.L$3 = r1
            r11 = r25
            r4.Z$0 = r11
            r4.Z$1 = r2
            r4.label = r7
            kotlin.coroutines.intrinsics.CoroutineSingletons r12 = r0.HISPj7KHQ7(r1, r4)
            if (r12 != r5) goto L_0x00a3
            return r5
        L_0x009d:
            r3 = r22
            r6 = r23
            r11 = r25
        L_0x00a3:
            r12 = r0
            r0 = r11
            r11 = r3
        L_0x00a6:
            java.util.List r3 = r11.OyIbF7L6XB(r1)
            if (r3 != 0) goto L_0x00ae
            kotlin.collections.EmptyList r3 = kotlin.collections.EmptyList.INSTANCE
        L_0x00ae:
            r13 = r3
            java.util.Collection r13 = (java.util.Collection) r13
            boolean r13 = r13.isEmpty()
            r7 = r7 ^ r13
            if (r7 == 0) goto L_0x0141
            r7 = 0
            r13 = r1
            r14 = r7
        L_0x00bb:
            if (r0 == 0) goto L_0x00d8
            boolean r15 = r6.contains(r13)
            if (r15 != 0) goto L_0x00c4
            goto L_0x00d8
        L_0x00c4:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "symlink cycle at "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x00d8:
            oOOO0O0O.oO0oooOO.OooO0oo r15 = r11.OooO00o(r13)
            oOOO0O0O.oO0oooOO.OooOo r15 = r15.DxDJysLV5r()
            if (r15 != 0) goto L_0x00e4
            r8 = r10
            goto L_0x00ef
        L_0x00e4:
            oOOO0O0O.oO0oooOO.OooOo r8 = r13.BsUTWEAMAI()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r8)
            oOOO0O0O.oO0oooOO.OooOo r8 = oOOO0O0O.oOo00oo0.C9913eyd3OXAZgV.SJowARcXwM(r8, r15, r7)
        L_0x00ef:
            if (r8 != 0) goto L_0x013b
            if (r0 != 0) goto L_0x00f5
            if (r14 != 0) goto L_0x0141
        L_0x00f5:
            r6.addLast(r13)
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x0135 }
            r7 = r6
            r6 = r1
            r1 = r0
            r0 = r2
            r2 = r3
        L_0x0101:
            boolean r3 = r2.hasNext()     // Catch:{ all -> 0x005c }
            if (r3 == 0) goto L_0x012f
            java.lang.Object r3 = r2.next()     // Catch:{ all -> 0x005c }
            r16 = r3
            oOOO0O0O.oO0oooOO.OooOo r16 = (oOOO0O0O.oO0oooOO.C8787OooOo) r16     // Catch:{ all -> 0x005c }
            r4.L$0 = r12     // Catch:{ all -> 0x005c }
            r4.L$1 = r11     // Catch:{ all -> 0x005c }
            r4.L$2 = r7     // Catch:{ all -> 0x005c }
            r4.L$3 = r6     // Catch:{ all -> 0x005c }
            r4.L$4 = r2     // Catch:{ all -> 0x005c }
            r4.Z$0 = r1     // Catch:{ all -> 0x005c }
            r4.Z$1 = r0     // Catch:{ all -> 0x005c }
            r4.label = r9     // Catch:{ all -> 0x005c }
            r13 = r12
            r14 = r11
            r15 = r7
            r17 = r1
            r18 = r0
            r19 = r4
            java.lang.Object r3 = HISPj7KHQ7(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x005c }
            if (r3 != r5) goto L_0x0101
            return r5
        L_0x012f:
            r7.removeLast()
            r2 = r0
            r1 = r6
            goto L_0x0141
        L_0x0135:
            r0 = move-exception
            r7 = r6
        L_0x0137:
            r7.removeLast()
            throw r0
        L_0x013b:
            int r14 = r14 + 1
            r13 = r8
            r8 = 3
            goto L_0x00bb
        L_0x0141:
            if (r2 == 0) goto L_0x015a
            r4.L$0 = r10
            r4.L$1 = r10
            r4.L$2 = r10
            r4.L$3 = r10
            r4.L$4 = r10
            r0 = 3
            r4.label = r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = r12.HISPj7KHQ7(r1, r4)
            if (r0 != r5) goto L_0x0157
            return r5
        L_0x0157:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L_0x015a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.HISPj7KHQ7.HISPj7KHQ7(oOOO0O0O.oO0oOOoo.OooO0OO, oOOO0O0O.oO0oooOO.OooO, oOOO0O0O.oO0oO0.OooO0o, oOOO0O0O.oO0oooOO.OooOo, boolean, boolean, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
