package io.ktor.client.request.forms;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "io.ktor.client.request.forms.FormDataContentKt", f = "FormDataContent.kt", l = {162, 177, 184, 184}, m = "copyTo")
final class FormDataContentKt$copyTo$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public FormDataContentKt$copyTo$1(C9872eyd3OXAZgV<? super FormDataContentKt$copyTo$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r18) {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            r1.result = r0
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r3
            r1.label = r2
            int r4 = oOOO0O0O.ooOOOoO0.C9954HISPj7KHQ7.HISPj7KHQ7
            int r2 = r2 - r3
            r1.label = r2
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            r5 = 4
            r6 = 3
            r7 = 2
            r8 = 1
            if (r2 == 0) goto L_0x0060
            if (r2 == r8) goto L_0x0059
            if (r2 == r7) goto L_0x0047
            if (r2 == r6) goto L_0x0033
            if (r2 == r5) goto L_0x002a
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x002a:
            java.lang.Object r2 = r1.L$0
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            goto L_0x00e1
        L_0x0033:
            java.lang.Object r2 = r1.L$2
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Object r2 = r1.L$1
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r2 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r2
            java.lang.Object r9 = r1.L$0
            oOOO0O0O.oO0O0ooO.cWbN6pumKk r9 = (oOOO0O0O.oO0O0ooO.C7745cWbN6pumKk) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            r0 = r6
            r7 = r9
            r9 = r1
            goto L_0x00bf
        L_0x0047:
            java.lang.Object r2 = r1.L$2
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r2 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r2
            java.lang.Object r9 = r1.L$1
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r9 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r9
            java.lang.Object r10 = r1.L$0
            oOOO0O0O.oO0O0ooO.cWbN6pumKk r10 = (oOOO0O0O.oO0O0ooO.C7745cWbN6pumKk) r10
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            r15 = r1
            r14 = r10
            goto L_0x0080
        L_0x0059:
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            goto L_0x00e4
        L_0x0060:
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            r9 = r1
            r0 = 0
            r2 = 0
        L_0x0066:
            boolean r10 = r0.OooOOoo()
            if (r10 != 0) goto L_0x00e2
            r9.L$0 = r0
            r9.L$1 = r2
            r9.L$2 = r2
            r9.label = r7
            java.lang.Object r10 = io.ktor.utils.io.DxDJysLV5r.OooO0O0(r2, r8, r9)
            if (r10 != r3) goto L_0x007c
            goto L_0x00e4
        L_0x007c:
            r14 = r0
            r15 = r9
            r0 = r10
            r9 = r2
        L_0x0080:
            oOOO0O0O.oO0O0ooO.HISPj7KHQ7 r0 = (oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7) r0
            if (r0 != 0) goto L_0x0088
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r0 = oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV.Empty
        L_0x0088:
            r12 = r0
            r16 = 0
            java.nio.ByteBuffer r11 = r12.SJowARcXwM()     // Catch:{ all -> 0x00cb }
            int r0 = r12.OooO0O0()     // Catch:{ all -> 0x00cb }
            long r7 = (long) r0     // Catch:{ all -> 0x00cb }
            int r0 = r12.cWbN6pumKk()     // Catch:{ all -> 0x00cb }
            long r4 = (long) r0
            long r4 = r4 - r7
            r10 = r14
            r6 = r12
            r12 = r7
            r7 = r14
            r8 = r15
            r14 = r4
            long r4 = oOOO0O0O.oO0oOO0O.C8258OooOO0.OooOoO(r10, r11, r12, r14)     // Catch:{ all -> 0x00c7 }
            int r4 = (int) r4
            r6.HISPj7KHQ7(r4)     // Catch:{ all -> 0x00c5 }
            java.lang.Integer r5 = new java.lang.Integer     // Catch:{ all -> 0x00c5 }
            r5.<init>(r4)     // Catch:{ all -> 0x00c5 }
            r8.L$0 = r7
            r8.L$1 = r9
            r8.L$2 = r5
            r0 = 3
            r8.label = r0
            java.lang.Object r2 = io.ktor.utils.io.DxDJysLV5r.Wja3o2vx62(r2, r6, r4, r8)
            if (r2 != r3) goto L_0x00bd
            goto L_0x00e4
        L_0x00bd:
            r2 = r9
            r9 = r8
        L_0x00bf:
            r6 = r0
            r0 = r7
            r5 = 4
            r7 = 2
            r8 = 1
            goto L_0x0066
        L_0x00c5:
            r0 = move-exception
            goto L_0x00cf
        L_0x00c7:
            r0 = move-exception
        L_0x00c8:
            r4 = r16
            goto L_0x00cf
        L_0x00cb:
            r0 = move-exception
            r6 = r12
            r8 = r15
            goto L_0x00c8
        L_0x00cf:
            r8.L$0 = r0
            r5 = 0
            r8.L$1 = r5
            r8.L$2 = r5
            r5 = 4
            r8.label = r5
            java.lang.Object r2 = io.ktor.utils.io.DxDJysLV5r.Wja3o2vx62(r2, r6, r4, r8)
            if (r2 != r3) goto L_0x00e0
            goto L_0x00e4
        L_0x00e0:
            r2 = r0
        L_0x00e1:
            throw r2
        L_0x00e2:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
        L_0x00e4:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.request.forms.FormDataContentKt$copyTo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
