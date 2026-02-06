package io.ktor.utils.io.internal;

public abstract class Wja3o2vx62 {
    /* JADX WARNING: Removed duplicated region for block: B:16:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object HISPj7KHQ7(io.ktor.utils.io.Wja3o2vx62 r18, io.ktor.utils.io.Wja3o2vx62 r19, long r20, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r22) {
        /*
            r0 = r19
            r1 = r22
            boolean r2 = r1 instanceof io.ktor.utils.io.internal.SequentialCopyToKt$copyToSequentialImpl$1
            if (r2 == 0) goto L_0x0017
            r2 = r1
            io.ktor.utils.io.internal.SequentialCopyToKt$copyToSequentialImpl$1 r2 = (io.ktor.utils.io.internal.SequentialCopyToKt$copyToSequentialImpl$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.label = r3
            goto L_0x001c
        L_0x0017:
            io.ktor.utils.io.internal.SequentialCopyToKt$copyToSequentialImpl$1 r2 = new io.ktor.utils.io.internal.SequentialCopyToKt$copyToSequentialImpl$1
            r2.<init>(r1)
        L_0x001c:
            java.lang.Object r1 = r2.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r2.label
            r5 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r4 == 0) goto L_0x006d
            if (r4 == r7) goto L_0x005b
            if (r4 == r6) goto L_0x004a
            if (r4 != r5) goto L_0x0042
            long r10 = r2.J$2
            long r12 = r2.J$1
            long r14 = r2.J$0
            java.lang.Object r0 = r2.L$1
            io.ktor.utils.io.Wja3o2vx62 r0 = (io.ktor.utils.io.Wja3o2vx62) r0
            java.lang.Object r4 = r2.L$0
            io.ktor.utils.io.Wja3o2vx62 r4 = (io.ktor.utils.io.Wja3o2vx62) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            goto L_0x00f2
        L_0x0042:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x004a:
            long r10 = r2.J$1
            long r12 = r2.J$0
            java.lang.Object r0 = r2.L$1
            io.ktor.utils.io.Wja3o2vx62 r0 = (io.ktor.utils.io.Wja3o2vx62) r0
            java.lang.Object r4 = r2.L$0
            io.ktor.utils.io.Wja3o2vx62 r4 = (io.ktor.utils.io.Wja3o2vx62) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            goto L_0x00cc
        L_0x005b:
            long r10 = r2.J$1
            long r12 = r2.J$0
            java.lang.Object r0 = r2.L$1
            io.ktor.utils.io.Wja3o2vx62 r0 = (io.ktor.utils.io.Wja3o2vx62) r0
            java.lang.Object r4 = r2.L$0
            io.ktor.utils.io.Wja3o2vx62 r4 = (io.ktor.utils.io.Wja3o2vx62) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            r14 = r12
            r12 = r10
            goto L_0x00a6
        L_0x006d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            r1 = r18
            if (r1 == r0) goto L_0x0109
            java.lang.Throwable r4 = r18.HISPj7KHQ7()
            if (r4 == 0) goto L_0x0087
            java.lang.Throwable r1 = r18.HISPj7KHQ7()
            r0.BsUTWEAMAI(r1)
            java.lang.Long r0 = new java.lang.Long
            r0.<init>(r8)
            return r0
        L_0x0087:
            r10 = r20
            r12 = r10
        L_0x008a:
            int r4 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r4 <= 0) goto L_0x0102
            r2.L$0 = r1
            r2.L$1 = r0
            r2.J$0 = r12
            r2.J$1 = r10
            r2.label = r7
            java.lang.Object r4 = r1.OooOoo0(r2)
            if (r4 != r3) goto L_0x009f
            return r3
        L_0x009f:
            r14 = r12
            r12 = r10
            r16 = r4
            r4 = r1
            r1 = r16
        L_0x00a6:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L_0x00b1
            r10 = r12
            r12 = r14
            goto L_0x0102
        L_0x00b1:
            long r10 = r4.OooooOO(r0, r12)
            int r1 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r1 != 0) goto L_0x00d9
            r2.L$0 = r4
            r2.L$1 = r0
            r2.J$0 = r14
            r2.J$1 = r12
            r2.label = r6
            java.lang.Object r1 = Wja3o2vx62(r4, r0, r12, r2)
            if (r1 != r3) goto L_0x00ca
            return r3
        L_0x00ca:
            r10 = r12
            r12 = r14
        L_0x00cc:
            java.lang.Number r1 = (java.lang.Number) r1
            long r14 = r1.longValue()
            int r1 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r1 != 0) goto L_0x00d7
            goto L_0x0102
        L_0x00d7:
            r1 = r4
            goto L_0x00f9
        L_0x00d9:
            int r1 = r0.Oooo0()
            if (r1 != 0) goto L_0x00f2
            r2.L$0 = r4
            r2.L$1 = r0
            r2.J$0 = r14
            r2.J$1 = r12
            r2.J$2 = r10
            r2.label = r5
            java.lang.Object r1 = r0.OooOoOO(r7, r2)
            if (r1 != r3) goto L_0x00f2
            return r3
        L_0x00f2:
            r1 = r4
            r16 = r12
            r12 = r14
            r14 = r10
            r10 = r16
        L_0x00f9:
            long r10 = r10 - r14
            int r4 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r4 <= 0) goto L_0x008a
            r0.Oooo00o()
            goto L_0x008a
        L_0x0102:
            long r12 = r12 - r10
            java.lang.Long r0 = new java.lang.Long
            r0.<init>(r12)
            return r0
        L_0x0109:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Failed requirement."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.internal.Wja3o2vx62.HISPj7KHQ7(io.ktor.utils.io.Wja3o2vx62, io.ktor.utils.io.Wja3o2vx62, long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v13, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v10, resolved type: oOOO0O0O.oO0O0ooo.eyd3OXAZgV} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x007f A[Catch:{ all -> 0x0099 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x009b A[SYNTHETIC, Splitter:B:32:0x009b] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object Wja3o2vx62(io.ktor.utils.io.Wja3o2vx62 r8, io.ktor.utils.io.Wja3o2vx62 r9, long r10, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r12) {
        /*
            boolean r0 = r12 instanceof io.ktor.utils.io.internal.SequentialCopyToKt$copyToTail$1
            if (r0 == 0) goto L_0x0013
            r0 = r12
            io.ktor.utils.io.internal.SequentialCopyToKt$copyToTail$1 r0 = (io.ktor.utils.io.internal.SequentialCopyToKt$copyToTail$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.internal.SequentialCopyToKt$copyToTail$1 r0 = new io.ktor.utils.io.internal.SequentialCopyToKt$copyToTail$1
            r0.<init>(r12)
        L_0x0018:
            java.lang.Object r12 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x004d
            if (r2 == r4) goto L_0x003c
            if (r2 != r3) goto L_0x0034
            int r8 = r0.I$0
            java.lang.Object r9 = r0.L$0
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r9 = (oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)     // Catch:{ all -> 0x0031 }
            goto L_0x00af
        L_0x0031:
            r8 = move-exception
            goto L_0x00bf
        L_0x0034:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x003c:
            java.lang.Object r8 = r0.L$1
            r9 = r8
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r9 = (oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV) r9
            java.lang.Object r8 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r8 = (io.ktor.utils.io.Wja3o2vx62) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)     // Catch:{ all -> 0x0031 }
            r7 = r9
            r9 = r8
            r8 = r12
            r12 = r7
            goto L_0x0076
        L_0x004d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            int r12 = oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV.HISPj7KHQ7
            oOOO0O0O.oO0OO00.BsUTWEAMAI r12 = oOOO0O0O.oO0O0ooO.C7744Wja3o2vx62.HISPj7KHQ7()
            java.lang.Object r12 = r12.OooooO0()
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r12 = (oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV) r12
            int r2 = r12.R7N8DF4OVS()     // Catch:{ all -> 0x0099 }
            long r5 = (long) r2     // Catch:{ all -> 0x0099 }
            long r10 = oOOO0O0O.o0ooO00o.C6676OooO0o.Oooo0oO(r10, r5)     // Catch:{ all -> 0x0099 }
            int r10 = (int) r10     // Catch:{ all -> 0x0099 }
            r12.OooOO0O(r10)     // Catch:{ all -> 0x0099 }
            r0.L$0 = r9     // Catch:{ all -> 0x0099 }
            r0.L$1 = r12     // Catch:{ all -> 0x0099 }
            r0.label = r4     // Catch:{ all -> 0x0099 }
            java.lang.Object r8 = r8.Oooo0oO(r12, r0)     // Catch:{ all -> 0x0099 }
            if (r8 != r1) goto L_0x0076
            return r1
        L_0x0076:
            java.lang.Number r8 = (java.lang.Number) r8     // Catch:{ all -> 0x0099 }
            int r8 = r8.intValue()     // Catch:{ all -> 0x0099 }
            r10 = -1
            if (r8 != r10) goto L_0x009b
            int r8 = oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV.HISPj7KHQ7     // Catch:{ all -> 0x0099 }
            oOOO0O0O.oO0OO00.BsUTWEAMAI r8 = oOOO0O0O.oO0O0ooO.C7744Wja3o2vx62.HISPj7KHQ7()     // Catch:{ all -> 0x0099 }
            r12.OooOo00(r8)     // Catch:{ all -> 0x0099 }
            java.lang.Long r8 = new java.lang.Long     // Catch:{ all -> 0x0099 }
            r9 = 0
            r8.<init>(r9)     // Catch:{ all -> 0x0099 }
            oOOO0O0O.oO0OO00.BsUTWEAMAI r9 = oOOO0O0O.oO0O0ooO.C7744Wja3o2vx62.HISPj7KHQ7()
            r12.OooOo00(r9)
            return r8
        L_0x0097:
            r9 = r12
            goto L_0x00bf
        L_0x0099:
            r8 = move-exception
            goto L_0x0097
        L_0x009b:
            r0.L$0 = r12     // Catch:{ all -> 0x0099 }
            r10 = 0
            r0.L$1 = r10     // Catch:{ all -> 0x0099 }
            r0.I$0 = r8     // Catch:{ all -> 0x0099 }
            r0.label = r3     // Catch:{ all -> 0x0099 }
            r9.getClass()     // Catch:{ all -> 0x0099 }
            java.lang.Object r9 = io.ktor.utils.io.Wja3o2vx62.o0OoOo0(r9, r12, r0)     // Catch:{ all -> 0x0099 }
            if (r9 != r1) goto L_0x00ae
            return r1
        L_0x00ae:
            r9 = r12
        L_0x00af:
            long r10 = (long) r8
            java.lang.Long r8 = new java.lang.Long     // Catch:{ all -> 0x0031 }
            r8.<init>(r10)     // Catch:{ all -> 0x0031 }
            int r10 = oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV.HISPj7KHQ7
            oOOO0O0O.oO0OO00.BsUTWEAMAI r10 = oOOO0O0O.oO0O0ooO.C7744Wja3o2vx62.HISPj7KHQ7()
            r9.OooOo00(r10)
            return r8
        L_0x00bf:
            int r10 = oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV.HISPj7KHQ7
            oOOO0O0O.oO0OO00.BsUTWEAMAI r10 = oOOO0O0O.oO0O0ooO.C7744Wja3o2vx62.HISPj7KHQ7()
            r9.OooOo00(r10)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.internal.Wja3o2vx62.Wja3o2vx62(io.ktor.utils.io.Wja3o2vx62, io.ktor.utils.io.Wja3o2vx62, long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
