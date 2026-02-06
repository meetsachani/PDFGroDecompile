package io.ktor.utils.io;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.ConsumeEachKt", f = "ConsumeEach.kt", l = {46, 50, 53}, m = "consumeEachBufferRange")
final class ConsumeEachKt$consumeEachBufferRange$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;

    public ConsumeEachKt$consumeEachBufferRange$1(C9872eyd3OXAZgV<? super ConsumeEachKt$consumeEachBufferRange$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00c4 A[Catch:{ all -> 0x0102 }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00ec A[Catch:{ all -> 0x0102 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0100 A[Catch:{ all -> 0x0102 }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0104 A[Catch:{ all -> 0x0102 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0133  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x014a  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x014d  */
    /* JADX WARNING: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r21) {
        /*
            r20 = this;
            r1 = r20
            r0 = r21
            r1.result = r0
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r3
            int r2 = r2 - r3
            r1.label = r2
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            r4 = 0
            r5 = 3
            r6 = 2
            r7 = 0
            r8 = 1
            if (r2 == 0) goto L_0x0075
            if (r2 == r8) goto L_0x0057
            if (r2 == r6) goto L_0x002e
            if (r2 == r5) goto L_0x0025
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0025:
            java.lang.Object r2 = r1.L$0
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r21)
            goto L_0x016a
        L_0x002e:
            java.lang.Object r2 = r1.L$5
            oOOO0O0O.oO0O0ooO.HISPj7KHQ7 r2 = (oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7) r2
            java.lang.Object r9 = r1.L$4
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r9 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r9
            java.lang.Object r10 = r1.L$3
            kotlin.jvm.internal.Ref$BooleanRef r10 = (kotlin.jvm.internal.Ref$BooleanRef) r10
            java.lang.Object r11 = r1.L$2
            kotlin.jvm.internal.Ref$BooleanRef r11 = (kotlin.jvm.internal.Ref$BooleanRef) r11
            java.lang.Object r12 = r1.L$1
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            java.lang.Object r13 = r1.L$0
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r13 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r13
            kotlin.Wja3o2vx62.Wja3o2vx62(r21)     // Catch:{ all -> 0x0051 }
            r5 = r6
            r2 = r10
            r0 = r11
            r11 = r12
            r9 = r13
            r10 = r1
            goto L_0x013b
        L_0x0051:
            r0 = move-exception
            r14 = r2
            r2 = r0
            r0 = r1
            goto L_0x0153
        L_0x0057:
            java.lang.Object r2 = r1.L$4
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r2 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r2
            java.lang.Object r9 = r1.L$3
            kotlin.jvm.internal.Ref$BooleanRef r9 = (kotlin.jvm.internal.Ref$BooleanRef) r9
            java.lang.Object r10 = r1.L$2
            kotlin.jvm.internal.Ref$BooleanRef r10 = (kotlin.jvm.internal.Ref$BooleanRef) r10
            java.lang.Object r11 = r1.L$1
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            java.lang.Object r12 = r1.L$0
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r12 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r12
            kotlin.Wja3o2vx62.Wja3o2vx62(r21)
            r13 = r12
            r12 = r11
            r11 = r10
            r10 = r9
            r9 = r2
            r2 = r1
            goto L_0x00a9
        L_0x0075:
            kotlin.Wja3o2vx62.Wja3o2vx62(r21)
            kotlin.jvm.internal.Ref$BooleanRef r0 = new kotlin.jvm.internal.Ref$BooleanRef
            r0.<init>()
            kotlin.jvm.internal.Ref$BooleanRef r2 = new kotlin.jvm.internal.Ref$BooleanRef
            r2.<init>()
            r10 = r1
            r9 = r4
            r11 = r9
        L_0x0085:
            r0.element = r7
            r10.L$0 = r9
            r10.L$1 = r11
            r10.L$2 = r0
            r10.L$3 = r2
            r10.L$4 = r9
            r10.L$5 = r4
            r10.label = r8
            java.lang.Object r12 = io.ktor.utils.io.DxDJysLV5r.SJowARcXwM(r9, r8, r10)
            if (r12 != r3) goto L_0x009d
            goto L_0x0169
        L_0x009d:
            r13 = r9
            r18 = r11
            r11 = r0
            r0 = r12
            r12 = r18
            r19 = r10
            r10 = r2
            r2 = r19
        L_0x00a9:
            oOOO0O0O.oO0O0ooO.HISPj7KHQ7 r0 = (oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7) r0
            if (r0 != 0) goto L_0x00b1
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r0 = oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV.Empty
        L_0x00b1:
            r14 = r0
            java.nio.ByteBuffer r0 = r14.SJowARcXwM()     // Catch:{ all -> 0x0102 }
            int r15 = r14.OyIbF7L6XB()     // Catch:{ all -> 0x0102 }
            long r7 = (long) r15     // Catch:{ all -> 0x0102 }
            int r15 = r14.OooO0O0()     // Catch:{ all -> 0x0102 }
            long r5 = (long) r15     // Catch:{ all -> 0x0102 }
            int r15 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r15 <= 0) goto L_0x00ec
            long r5 = r5 - r7
            int r15 = oOOO0O0O.oOo00OOO.C9763eyd3OXAZgV.HISPj7KHQ7     // Catch:{ all -> 0x0102 }
            r16 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r15 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r15 >= 0) goto L_0x00df
            int r7 = (int) r7     // Catch:{ all -> 0x0102 }
            int r8 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r8 >= 0) goto L_0x00d9
            int r5 = (int) r5     // Catch:{ all -> 0x0102 }
            java.nio.ByteBuffer r0 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OoooOOO(r0, r7, r5)     // Catch:{ all -> 0x0102 }
            goto L_0x00f0
        L_0x00d9:
            java.lang.String r0 = "length"
            oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.Wja3o2vx62(r5, r0)     // Catch:{ all -> 0x0102 }
            throw r4     // Catch:{ all -> 0x0102 }
        L_0x00df:
            java.lang.String r0 = "offset"
            oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.Wja3o2vx62(r7, r0)     // Catch:{ all -> 0x0102 }
            throw r4     // Catch:{ all -> 0x0102 }
        L_0x00e5:
            r18 = r2
            r2 = r0
            r0 = r18
            goto L_0x0153
        L_0x00ec:
            java.nio.ByteBuffer r0 = oOOO0O0O.oOo00OOO.C9763eyd3OXAZgV.Empty     // Catch:{ all -> 0x0102 }
        L_0x00f0:
            int r5 = r0.remaining()     // Catch:{ all -> 0x0102 }
            int r6 = r13.OooO00o()     // Catch:{ all -> 0x0102 }
            if (r5 != r6) goto L_0x0104
            boolean r5 = r13.Wja3o2vx62()     // Catch:{ all -> 0x0102 }
            if (r5 == 0) goto L_0x0104
            r5 = 1
            goto L_0x0105
        L_0x0102:
            r0 = move-exception
            goto L_0x00e5
        L_0x0104:
            r5 = 0
        L_0x0105:
            r10.element = r5     // Catch:{ all -> 0x0102 }
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch:{ all -> 0x0102 }
            java.lang.Object r5 = r12.invoke(r0, r5)     // Catch:{ all -> 0x0102 }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x0102 }
            boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x0102 }
            r11.element = r5     // Catch:{ all -> 0x0102 }
            int r0 = r0.position()     // Catch:{ all -> 0x0102 }
            r2.L$0 = r13     // Catch:{ all -> 0x0102 }
            r2.L$1 = r12     // Catch:{ all -> 0x0102 }
            r2.L$2 = r11     // Catch:{ all -> 0x0102 }
            r2.L$3 = r10     // Catch:{ all -> 0x0102 }
            r2.L$4 = r9     // Catch:{ all -> 0x0102 }
            r2.L$5 = r14     // Catch:{ all -> 0x0102 }
            r2.I$0 = r0     // Catch:{ all -> 0x0102 }
            r5 = 2
            r2.label = r5     // Catch:{ all -> 0x0102 }
            java.lang.Object r0 = io.ktor.utils.io.DxDJysLV5r.HISPj7KHQ7(r9, r14, r0, r2)     // Catch:{ all -> 0x0102 }
            if (r0 != r3) goto L_0x0133
            goto L_0x0169
        L_0x0133:
            r0 = r11
            r11 = r12
            r9 = r13
            r18 = r10
            r10 = r2
            r2 = r18
        L_0x013b:
            boolean r6 = r2.element
            if (r6 == 0) goto L_0x0146
            boolean r6 = r9.OooOo0O()
            if (r6 == 0) goto L_0x0146
            goto L_0x014a
        L_0x0146:
            boolean r6 = r0.element
            if (r6 != 0) goto L_0x014d
        L_0x014a:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            goto L_0x0169
        L_0x014d:
            r6 = r5
            r5 = 3
            r7 = 0
            r8 = 1
            goto L_0x0085
        L_0x0153:
            r0.L$0 = r2
            r0.L$1 = r4
            r0.L$2 = r4
            r0.L$3 = r4
            r0.L$4 = r4
            r0.L$5 = r4
            r4 = 3
            r0.label = r4
            r4 = 0
            java.lang.Object r0 = io.ktor.utils.io.DxDJysLV5r.HISPj7KHQ7(r9, r14, r4, r0)
            if (r0 != r3) goto L_0x016a
        L_0x0169:
            return r3
        L_0x016a:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ConsumeEachKt$consumeEachBufferRange$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
