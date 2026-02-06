package io.ktor.utils.io;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.LookAheadSessionKt", f = "LookAheadSession.kt", l = {54, 59}, m = "consumeEachRemaining")
final class LookAheadSessionKt$consumeEachRemaining$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public LookAheadSessionKt$consumeEachRemaining$1(C9872eyd3OXAZgV<? super LookAheadSessionKt$consumeEachRemaining$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x008a, code lost:
        if (r0 == false) goto L_0x008d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006b  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
        /*
            r7 = this;
            r7.result = r8
            int r8 = r7.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r8 | r0
            r7.label = r8
            r1 = r8 & r0
            if (r1 == 0) goto L_0x0012
            int r8 = r8 - r0
            r7.label = r8
            r8 = r7
            goto L_0x0017
        L_0x0012:
            io.ktor.utils.io.LookAheadSessionKt$consumeEachRemaining$1 r8 = new io.ktor.utils.io.LookAheadSessionKt$consumeEachRemaining$1
            r8.<init>(r7)
        L_0x0017:
            java.lang.Object r0 = r8.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r8.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0047
            if (r2 == r4) goto L_0x003b
            if (r2 != r3) goto L_0x0033
            int r2 = r8.I$0
            java.lang.Object r5 = r8.L$1
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r6 = r8.L$0
            oOOO0O0O.oO0O0oo0.OooO0oO r6 = (oOOO0O0O.oO0O0oo0.C7734OooO0oO) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            goto L_0x0081
        L_0x0033:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x003b:
            java.lang.Object r2 = r8.L$1
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            java.lang.Object r5 = r8.L$0
            oOOO0O0O.oO0O0oo0.OooO0oO r5 = (oOOO0O0O.oO0O0oo0.C7734OooO0oO) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            goto L_0x0063
        L_0x0047:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            r0 = 0
            r5 = r0
            r6 = r5
        L_0x004d:
            r0 = 0
            java.nio.ByteBuffer r0 = r6.eyd3OXAZgV(r0, r4)
            if (r0 != 0) goto L_0x006e
            r8.L$0 = r6
            r8.L$1 = r5
            r8.label = r4
            java.lang.Object r0 = r6.OooO(r4, r8)
            if (r0 != r1) goto L_0x0061
            goto L_0x008f
        L_0x0061:
            r2 = r5
            r5 = r6
        L_0x0063:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x008d
            r6 = r5
            r5 = r2
            goto L_0x004d
        L_0x006e:
            int r2 = r0.remaining()
            r8.L$0 = r6
            r8.L$1 = r5
            r8.I$0 = r2
            r8.label = r3
            java.lang.Object r0 = r5.invoke(r0, r8)
            if (r0 != r1) goto L_0x0081
            goto L_0x008f
        L_0x0081:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r6.OooOOoo(r2)
            if (r0 == 0) goto L_0x008d
            goto L_0x004d
        L_0x008d:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x008f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.LookAheadSessionKt$consumeEachRemaining$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
