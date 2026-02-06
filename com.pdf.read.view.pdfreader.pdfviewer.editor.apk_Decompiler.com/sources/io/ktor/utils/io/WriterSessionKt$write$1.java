package io.ktor.utils.io;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.WriterSessionKt", f = "WriterSession.kt", l = {22, 29, 29}, m = "write")
final class WriterSessionKt$write$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public WriterSessionKt$write$1(C9872eyd3OXAZgV<? super WriterSessionKt$write$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
        /*
            r12 = this;
            r12.result = r13
            int r0 = r12.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 | r1
            int r0 = r0 - r1
            r12.label = r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            r2 = 0
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r0 == 0) goto L_0x0040
            if (r0 == r6) goto L_0x0034
            if (r0 == r5) goto L_0x002a
            if (r0 == r4) goto L_0x0021
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x0021:
            java.lang.Object r0 = r12.L$0
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x00a4
        L_0x002a:
            java.lang.Object r0 = r12.L$0
            java.lang.Integer r0 = (java.lang.Integer) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
        L_0x0031:
            r1 = r0
            goto L_0x00a3
        L_0x0034:
            java.lang.Object r0 = r12.L$1
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            java.lang.Object r6 = r12.L$0
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r6 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x0052
        L_0x0040:
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            r12.L$0 = r2
            r12.L$1 = r2
            r12.label = r6
            java.lang.Object r13 = io.ktor.utils.io.DxDJysLV5r.OooO0O0(r2, r3, r12)
            if (r13 != r1) goto L_0x0050
            goto L_0x00a3
        L_0x0050:
            r0 = r2
            r6 = r0
        L_0x0052:
            oOOO0O0O.oO0O0ooO.HISPj7KHQ7 r13 = (oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7) r13
            if (r13 != 0) goto L_0x005a
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r13 = oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV.Empty
        L_0x005a:
            java.nio.ByteBuffer r7 = r13.SJowARcXwM()     // Catch:{ all -> 0x0096 }
            oOOO0O0O.oOo00OOO.eyd3OXAZgV r8 = new oOOO0O0O.oOo00OOO.eyd3OXAZgV     // Catch:{ all -> 0x0096 }
            r8.<init>(r7)     // Catch:{ all -> 0x0096 }
            int r7 = r13.OooO0O0()     // Catch:{ all -> 0x0096 }
            long r9 = (long) r7     // Catch:{ all -> 0x0096 }
            java.lang.Long r7 = new java.lang.Long     // Catch:{ all -> 0x0096 }
            r7.<init>(r9)     // Catch:{ all -> 0x0096 }
            int r9 = r13.cWbN6pumKk()     // Catch:{ all -> 0x0096 }
            long r9 = (long) r9     // Catch:{ all -> 0x0096 }
            java.lang.Long r11 = new java.lang.Long     // Catch:{ all -> 0x0096 }
            r11.<init>(r9)     // Catch:{ all -> 0x0096 }
            java.lang.Object r0 = r0.invoke(r8, r7, r11)     // Catch:{ all -> 0x0096 }
            java.lang.Number r0 = (java.lang.Number) r0     // Catch:{ all -> 0x0096 }
            int r3 = r0.intValue()     // Catch:{ all -> 0x0096 }
            r13.HISPj7KHQ7(r3)     // Catch:{ all -> 0x0096 }
            java.lang.Integer r0 = new java.lang.Integer     // Catch:{ all -> 0x0096 }
            r0.<init>(r3)     // Catch:{ all -> 0x0096 }
            r12.L$0 = r0
            r12.L$1 = r2
            r12.label = r5
            java.lang.Object r13 = io.ktor.utils.io.DxDJysLV5r.Wja3o2vx62(r6, r13, r3, r12)
            if (r13 != r1) goto L_0x0031
            goto L_0x00a3
        L_0x0096:
            r0 = move-exception
            r12.L$0 = r0
            r12.L$1 = r2
            r12.label = r4
            java.lang.Object r13 = io.ktor.utils.io.DxDJysLV5r.Wja3o2vx62(r6, r13, r3, r12)
            if (r13 != r1) goto L_0x00a4
        L_0x00a3:
            return r1
        L_0x00a4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.WriterSessionKt$write$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
