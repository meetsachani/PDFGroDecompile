package io.ktor.util;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.util.NonceKt$nonceGeneratorJob$1", f = "Nonce.kt", l = {76}, m = "invokeSuspend")
final class NonceKt$nonceGeneratorJob$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;

    public NonceKt$nonceGeneratorJob$1(C9872eyd3OXAZgV<? super NonceKt$nonceGeneratorJob$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new NonceKt$nonceGeneratorJob$1(eyd3oxazgv);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x007c A[Catch:{ all -> 0x003f, all -> 0x0148 }, LOOP:0: B:13:0x007a->B:14:0x007c, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0091 A[Catch:{ all -> 0x003f, all -> 0x0148 }] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x009f A[Catch:{ all -> 0x003f, all -> 0x0148 }] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00b5 A[Catch:{ all -> 0x003f, all -> 0x0148 }] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00b7 A[Catch:{ all -> 0x003f, all -> 0x0148 }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00c1 A[ADDED_TO_REGION, Catch:{ all -> 0x003f, all -> 0x0148 }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00c7 A[Catch:{ all -> 0x003f, all -> 0x0148 }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00fc A[Catch:{ all -> 0x003f, all -> 0x0148 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x011d A[Catch:{ all -> 0x003f, all -> 0x0148 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0120 A[Catch:{ all -> 0x003f, all -> 0x0148 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0130 A[Catch:{ all -> 0x003f, all -> 0x0148 }] */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r24) {
        /*
            r23 = this;
            r1 = r23
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r1.label
            r3 = 1
            if (r2 == 0) goto L_0x004a
            if (r2 != r3) goto L_0x0042
            int r2 = r1.I$1
            int r4 = r1.I$0
            long r5 = r1.J$0
            java.lang.Object r7 = r1.L$6
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r8 = r1.L$5
            byte[] r8 = (byte[]) r8
            java.lang.Object r9 = r1.L$4
            byte[] r9 = (byte[]) r9
            java.lang.Object r10 = r1.L$3
            java.security.SecureRandom r10 = (java.security.SecureRandom) r10
            java.lang.Object r11 = r1.L$2
            java.security.SecureRandom r11 = (java.security.SecureRandom) r11
            java.lang.Object r12 = r1.L$1
            java.util.ArrayList r12 = (java.util.ArrayList) r12
            java.lang.Object r13 = r1.L$0
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r13 = (oOOO0O0O.oO0oOooo.C8515BsUTWEAMAI) r13
            kotlin.Wja3o2vx62.Wja3o2vx62(r24)     // Catch:{ all -> 0x003f }
            r14 = r3
            r3 = r12
            r20 = r9
            r9 = r8
            r8 = r20
            r21 = r5
            r6 = r10
            r5 = r11
            r10 = r21
            goto L_0x011e
        L_0x003f:
            r0 = move-exception
            goto L_0x013e
        L_0x0042:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x004a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r24)
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r2 = io.ktor.util.R7N8DF4OVS.DxDJysLV5r()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.security.SecureRandom r5 = io.ktor.util.R7N8DF4OVS.HISPj7KHQ7()
            java.lang.String r6 = "SHA1PRNG"
            java.security.SecureRandom r6 = java.security.SecureRandom.getInstance(r6)
            r7 = 128(0x80, float:1.794E-43)
            byte[] r8 = new byte[r7]
            r9 = 512(0x200, float:7.175E-43)
            byte[] r9 = new byte[r9]
            byte[] r7 = r5.generateSeed(r7)
            r6.setSeed(r7)
            r10 = 0
            r13 = r2
        L_0x0072:
            r5.nextBytes(r8)     // Catch:{ all -> 0x003f }
            r6.nextBytes(r9)     // Catch:{ all -> 0x003f }
            int r2 = r8.length     // Catch:{ all -> 0x003f }
            r12 = 0
        L_0x007a:
            if (r12 >= r2) goto L_0x0085
            int r14 = r12 * 4
            byte r15 = r8[r12]     // Catch:{ all -> 0x003f }
            r9[r14] = r15     // Catch:{ all -> 0x003f }
            int r12 = r12 + 1
            goto L_0x007a
        L_0x0085:
            long r14 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x003f }
            long r16 = r14 - r10
            r18 = 30000(0x7530, double:1.4822E-319)
            int r2 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r2 <= 0) goto L_0x009f
            long r10 = r10 - r14
            r6.setSeed(r10)     // Catch:{ all -> 0x003f }
            int r2 = r8.length     // Catch:{ all -> 0x003f }
            byte[] r2 = r5.generateSeed(r2)     // Catch:{ all -> 0x003f }
            r6.setSeed(r2)     // Catch:{ all -> 0x003f }
            r10 = r14
            goto L_0x00a2
        L_0x009f:
            r6.setSeed(r8)     // Catch:{ all -> 0x003f }
        L_0x00a2:
            java.lang.String r2 = oOOO0O0O.oO0O0o0O.R7N8DF4OVS.HISPj7KHQ7(r9)     // Catch:{ all -> 0x003f }
            r12 = 16
            oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooO0OO(r12, r12)     // Catch:{ all -> 0x003f }
            int r12 = r2.length()     // Catch:{ all -> 0x003f }
            int r14 = r12 / 16
            int r15 = r12 % 16
            if (r15 != 0) goto L_0x00b7
            r15 = 0
            goto L_0x00b8
        L_0x00b7:
            r15 = r3
        L_0x00b8:
            int r14 = r14 + r15
            java.util.ArrayList r15 = new java.util.ArrayList     // Catch:{ all -> 0x003f }
            r15.<init>(r14)     // Catch:{ all -> 0x003f }
            r14 = 0
        L_0x00bf:
            if (r14 < 0) goto L_0x00e2
            if (r14 >= r12) goto L_0x00e2
            int r7 = r14 + 16
            if (r7 < 0) goto L_0x00cc
            if (r7 <= r12) goto L_0x00ca
            goto L_0x00cc
        L_0x00ca:
            r3 = r7
            goto L_0x00cd
        L_0x00cc:
            r3 = r12
        L_0x00cd:
            java.lang.CharSequence r3 = r2.subSequence(r14, r3)     // Catch:{ all -> 0x003f }
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch:{ all -> 0x003f }
            java.lang.String r14 = "it"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r14)     // Catch:{ all -> 0x003f }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x003f }
            r15.add(r3)     // Catch:{ all -> 0x003f }
            r14 = r7
            r3 = 1
            goto L_0x00bf
        L_0x00e2:
            java.util.ArrayList r2 = oOOO0O0O.oO0oO0.OooOO0.o0000OOo(r4, r15)     // Catch:{ all -> 0x003f }
            java.util.List r2 = oOOO0O0O.oO0oO0.OooOO0.o000(r2)     // Catch:{ all -> 0x003f }
            java.util.Collections.shuffle(r2, r6)     // Catch:{ all -> 0x003f }
            r3 = r2
            java.util.ArrayList r3 = (java.util.ArrayList) r3     // Catch:{ all -> 0x003f }
            int r3 = r3.size()     // Catch:{ all -> 0x003f }
            int r3 = r3 / 2
            r7 = r2
            r2 = r3
            r3 = r4
            r4 = 0
        L_0x00fa:
            if (r4 >= r2) goto L_0x0120
            java.lang.Object r12 = r7.get(r4)     // Catch:{ all -> 0x003f }
            r1.L$0 = r13     // Catch:{ all -> 0x003f }
            r1.L$1 = r3     // Catch:{ all -> 0x003f }
            r1.L$2 = r5     // Catch:{ all -> 0x003f }
            r1.L$3 = r6     // Catch:{ all -> 0x003f }
            r1.L$4 = r8     // Catch:{ all -> 0x003f }
            r1.L$5 = r9     // Catch:{ all -> 0x003f }
            r1.L$6 = r7     // Catch:{ all -> 0x003f }
            r1.J$0 = r10     // Catch:{ all -> 0x003f }
            r1.I$0 = r4     // Catch:{ all -> 0x003f }
            r1.I$1 = r2     // Catch:{ all -> 0x003f }
            r14 = 1
            r1.label = r14     // Catch:{ all -> 0x003f }
            java.lang.Object r12 = r13.OooO0Oo(r12, r1)     // Catch:{ all -> 0x003f }
            if (r12 != r0) goto L_0x011e
            return r0
        L_0x011e:
            int r4 = r4 + r14
            goto L_0x00fa
        L_0x0120:
            r14 = 1
            r3.clear()     // Catch:{ all -> 0x003f }
            int r2 = r7.size()     // Catch:{ all -> 0x003f }
            int r2 = r2 / 2
            int r4 = r7.size()     // Catch:{ all -> 0x003f }
        L_0x012e:
            if (r2 >= r4) goto L_0x013a
            java.lang.Object r12 = r7.get(r2)     // Catch:{ all -> 0x003f }
            r3.add(r12)     // Catch:{ all -> 0x003f }
            int r2 = r2 + 1
            goto L_0x012e
        L_0x013a:
            r4 = r3
            r3 = r14
            goto L_0x0072
        L_0x013e:
            r2 = 0
            r13.BsUTWEAMAI(r0)     // Catch:{ all -> 0x0148 }
            r13.BsUTWEAMAI(r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L_0x0148:
            r0 = move-exception
            r3 = r0
            r13.BsUTWEAMAI(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.NonceKt$nonceGeneratorJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((NonceKt$nonceGeneratorJob$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
