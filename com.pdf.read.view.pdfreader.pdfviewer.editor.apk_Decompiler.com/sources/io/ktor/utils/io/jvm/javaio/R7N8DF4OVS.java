package io.ktor.utils.io.jvm.javaio;

import io.ktor.utils.io.DxDJysLV5r;
import java.io.BufferedInputStream;
import java.io.InputStream;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.oO0O0oo0.C7736Wja3o2vx62;
import oOOO0O0O.oO0OO00.BsUTWEAMAI;
import oOOO0O0O.oO0OO00.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.C8390OoooO0O;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class R7N8DF4OVS {
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v14, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v8, resolved type: byte[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x009d A[Catch:{ all -> 0x00ab }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object HISPj7KHQ7(oOOO0O0O.oO0O0oo0.R7N8DF4OVS r18, java.io.OutputStream r19, long r20, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r22) {
        /*
            r0 = r20
            r2 = r22
            boolean r3 = r2 instanceof io.ktor.utils.io.jvm.javaio.WritingKt$copyTo$1
            if (r3 == 0) goto L_0x0017
            r3 = r2
            io.ktor.utils.io.jvm.javaio.WritingKt$copyTo$1 r3 = (io.ktor.utils.io.jvm.javaio.WritingKt$copyTo$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0017
            int r4 = r4 - r5
            r3.label = r4
            goto L_0x001c
        L_0x0017:
            io.ktor.utils.io.jvm.javaio.WritingKt$copyTo$1 r3 = new io.ktor.utils.io.jvm.javaio.WritingKt$copyTo$1
            r3.<init>(r2)
        L_0x001c:
            java.lang.Object r2 = r3.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r3.label
            r6 = 0
            r7 = 1
            if (r5 == 0) goto L_0x0052
            if (r5 != r7) goto L_0x004a
            long r0 = r3.J$2
            long r8 = r3.J$1
            long r10 = r3.J$0
            java.lang.Object r5 = r3.L$2
            byte[] r5 = (byte[]) r5
            java.lang.Object r12 = r3.L$1
            java.io.OutputStream r12 = (java.io.OutputStream) r12
            java.lang.Object r13 = r3.L$0
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r13 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r13
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)     // Catch:{ all -> 0x0047 }
            r14 = r8
            r8 = r5
            r5 = r3
            r16 = r0
            r1 = r12
            r0 = r13
            r12 = r16
            goto L_0x0094
        L_0x0047:
            r0 = move-exception
            goto L_0x00c3
        L_0x004a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0052:
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            r8 = 0
            int r2 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r2 < 0) goto L_0x00cb
            oOOO0O0O.oO0OO00.BsUTWEAMAI r2 = oOOO0O0O.oO0OO00.Wja3o2vx62.HISPj7KHQ7()
            java.lang.Object r2 = r2.OooooO0()
            r5 = r2
            byte[] r5 = (byte[]) r5
            int r2 = r5.length     // Catch:{ all -> 0x0047 }
            long r10 = (long) r2
            r12 = r8
            r8 = r5
            r5 = r3
            r2 = r0
            r0 = r18
            r1 = r19
        L_0x0070:
            int r9 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r9 >= 0) goto L_0x00b5
            long r14 = r2 - r12
            long r14 = java.lang.Math.min(r14, r10)     // Catch:{ all -> 0x00ab }
            int r9 = (int) r14     // Catch:{ all -> 0x00ab }
            r5.L$0 = r0     // Catch:{ all -> 0x00ab }
            r5.L$1 = r1     // Catch:{ all -> 0x00ab }
            r5.L$2 = r8     // Catch:{ all -> 0x00ab }
            r5.J$0 = r2     // Catch:{ all -> 0x00ab }
            r5.J$1 = r12     // Catch:{ all -> 0x00ab }
            r5.J$2 = r10     // Catch:{ all -> 0x00ab }
            r5.label = r7     // Catch:{ all -> 0x00ab }
            java.lang.Object r9 = r0.OooOOOO(r8, r6, r9, r5)     // Catch:{ all -> 0x00ab }
            if (r9 != r4) goto L_0x0090
            return r4
        L_0x0090:
            r14 = r12
            r12 = r10
            r10 = r2
            r2 = r9
        L_0x0094:
            java.lang.Number r2 = (java.lang.Number) r2     // Catch:{ all -> 0x00ab }
            int r2 = r2.intValue()     // Catch:{ all -> 0x00ab }
            r3 = -1
            if (r2 == r3) goto L_0x00b2
            if (r2 <= 0) goto L_0x00ae
            r1.write(r8, r6, r2)     // Catch:{ all -> 0x00ab }
            long r2 = (long) r2
            long r2 = r2 + r14
            r16 = r10
            r10 = r12
            r12 = r2
            r2 = r16
            goto L_0x0070
        L_0x00ab:
            r0 = move-exception
            r5 = r8
            goto L_0x00c3
        L_0x00ae:
            r2 = r10
            r10 = r12
            r12 = r14
            goto L_0x0070
        L_0x00b2:
            r5 = r8
            r12 = r14
            goto L_0x00b6
        L_0x00b5:
            r5 = r8
        L_0x00b6:
            java.lang.Long r0 = new java.lang.Long     // Catch:{ all -> 0x0047 }
            r0.<init>(r12)     // Catch:{ all -> 0x0047 }
            oOOO0O0O.oO0OO00.BsUTWEAMAI r1 = oOOO0O0O.oO0OO00.Wja3o2vx62.HISPj7KHQ7()
            r1.o00000O0(r5)
            return r0
        L_0x00c3:
            oOOO0O0O.oO0OO00.BsUTWEAMAI r1 = oOOO0O0O.oO0OO00.Wja3o2vx62.HISPj7KHQ7()
            r1.o00000O0(r5)
            throw r0
        L_0x00cb:
            java.lang.String r2 = "Limit shouldn't be negative: "
            java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.BsUTWEAMAI(r0, r2)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.jvm.javaio.R7N8DF4OVS.HISPj7KHQ7(oOOO0O0O.oO0O0oo0.R7N8DF4OVS, java.io.OutputStream, long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static final C7736Wja3o2vx62 Wja3o2vx62(BufferedInputStream bufferedInputStream, C9869SJowARcXwM sJowARcXwM, BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "context");
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "pool");
        return DxDJysLV5r.OooO0Oo(C8390OoooO0O.o0000OO0, sJowARcXwM, true, new ReadingKt$toByteReadChannel$1(bsUTWEAMAI, bufferedInputStream, (C9872eyd3OXAZgV<? super ReadingKt$toByteReadChannel$1>) null)).eyd3OXAZgV();
    }

    public static C7736Wja3o2vx62 eyd3OXAZgV(InputStream inputStream) {
        eyd3OXAZgV Wja3o2vx62 = C8374OooOooO.Wja3o2vx62();
        BsUTWEAMAI HISPj7KHQ7 = Wja3o2vx62.HISPj7KHQ7();
        C8255OooO0o0.OooOOO0(inputStream, "<this>");
        C8255OooO0o0.OooOOO0(Wja3o2vx62, "context");
        C8255OooO0o0.OooOOO0(HISPj7KHQ7, "pool");
        return DxDJysLV5r.OooO0Oo(C8390OoooO0O.o0000OO0, Wja3o2vx62, true, new ReadingKt$toByteReadChannel$2(HISPj7KHQ7, inputStream, (C9872eyd3OXAZgV<? super ReadingKt$toByteReadChannel$2>) null)).eyd3OXAZgV();
    }
}
