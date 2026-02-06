package io.ktor.utils.io.jvm.javaio;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.jvm.javaio.ReadingKt", f = "Reading.kt", l = {29}, m = "copyTo")
final class ReadingKt$copyTo$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    long J$1;
    long J$2;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public ReadingKt$copyTo$1(C9872eyd3OXAZgV<? super ReadingKt$copyTo$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v3, resolved type: byte[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0061 A[Catch:{ all -> 0x003d }] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r16) {
        /*
            r15 = this;
            r1 = r15
            r0 = r16
            r1.result = r0
            int r0 = r1.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 | r2
            r1.label = r0
            r3 = r0 & r2
            if (r3 == 0) goto L_0x0015
            int r0 = r0 - r2
            r1.label = r0
            r0 = r1
            goto L_0x001a
        L_0x0015:
            io.ktor.utils.io.jvm.javaio.ReadingKt$copyTo$1 r0 = new io.ktor.utils.io.jvm.javaio.ReadingKt$copyTo$1
            r0.<init>(r15)
        L_0x001a:
            java.lang.Object r2 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r0.label
            r5 = 1
            if (r4 == 0) goto L_0x0047
            if (r4 != r5) goto L_0x003f
            int r4 = r0.I$0
            long r6 = r0.J$2
            long r8 = r0.J$1
            long r10 = r0.J$0
            java.lang.Object r12 = r0.L$2
            byte[] r12 = (byte[]) r12
            java.lang.Object r13 = r0.L$1
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r13 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r13
            java.lang.Object r14 = r0.L$0
            java.io.InputStream r14 = (java.io.InputStream) r14
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)     // Catch:{ all -> 0x003d }
            goto L_0x008a
        L_0x003d:
            r0 = move-exception
            goto L_0x009b
        L_0x003f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0047:
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            oOOO0O0O.oO0OO00.BsUTWEAMAI r2 = oOOO0O0O.oO0OO00.Wja3o2vx62.HISPj7KHQ7()
            java.lang.Object r2 = r2.OooooO0()
            r12 = r2
            byte[] r12 = (byte[]) r12
            int r2 = r12.length     // Catch:{ all -> 0x003d }
            long r6 = (long) r2     // Catch:{ all -> 0x003d }
            r2 = 0
            r8 = 0
            r13 = r2
            r14 = r13
            r10 = r8
        L_0x005d:
            int r2 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r2 >= 0) goto L_0x008e
            long r1 = r10 - r8
            long r1 = java.lang.Math.min(r1, r6)     // Catch:{ all -> 0x003d }
            int r1 = (int) r1     // Catch:{ all -> 0x003d }
            r2 = 0
            int r4 = r14.read(r12, r2, r1)     // Catch:{ all -> 0x003d }
            r1 = -1
            if (r4 != r1) goto L_0x0071
            goto L_0x008e
        L_0x0071:
            if (r4 <= 0) goto L_0x008c
            r0.L$0 = r14     // Catch:{ all -> 0x003d }
            r0.L$1 = r13     // Catch:{ all -> 0x003d }
            r0.L$2 = r12     // Catch:{ all -> 0x003d }
            r0.J$0 = r10     // Catch:{ all -> 0x003d }
            r0.J$1 = r8     // Catch:{ all -> 0x003d }
            r0.J$2 = r6     // Catch:{ all -> 0x003d }
            r0.I$0 = r4     // Catch:{ all -> 0x003d }
            r0.label = r5     // Catch:{ all -> 0x003d }
            java.lang.Object r1 = r13.OooO0o0(r12, r2, r4, r0)     // Catch:{ all -> 0x003d }
            if (r1 != r3) goto L_0x008a
            goto L_0x009a
        L_0x008a:
            long r1 = (long) r4     // Catch:{ all -> 0x003d }
            long r8 = r8 + r1
        L_0x008c:
            r1 = r15
            goto L_0x005d
        L_0x008e:
            java.lang.Long r3 = new java.lang.Long     // Catch:{ all -> 0x003d }
            r3.<init>(r8)     // Catch:{ all -> 0x003d }
            oOOO0O0O.oO0OO00.BsUTWEAMAI r0 = oOOO0O0O.oO0OO00.Wja3o2vx62.HISPj7KHQ7()
            r0.o00000O0(r12)
        L_0x009a:
            return r3
        L_0x009b:
            oOOO0O0O.oO0OO00.BsUTWEAMAI r1 = oOOO0O0O.oO0OO00.Wja3o2vx62.HISPj7KHQ7()
            r1.o00000O0(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.jvm.javaio.ReadingKt$copyTo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
