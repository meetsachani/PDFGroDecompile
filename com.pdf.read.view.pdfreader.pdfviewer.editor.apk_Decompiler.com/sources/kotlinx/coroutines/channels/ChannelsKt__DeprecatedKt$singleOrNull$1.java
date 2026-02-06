package kotlinx.coroutines.channels;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {179, 182}, m = "singleOrNull")
final class ChannelsKt__DeprecatedKt$singleOrNull$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$singleOrNull$1(C9872eyd3OXAZgV<? super ChannelsKt__DeprecatedKt$singleOrNull$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0073  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            r6.result = r7
            int r7 = r6.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r7 | r0
            r6.label = r7
            r1 = r7 & r0
            if (r1 == 0) goto L_0x0012
            int r7 = r7 - r0
            r6.label = r7
            r7 = r6
            goto L_0x0017
        L_0x0012:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$singleOrNull$1 r7 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$singleOrNull$1
            r7.<init>(r6)
        L_0x0017:
            java.lang.Object r0 = r7.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r7.label
            r3 = 0
            if (r2 == 0) goto L_0x007b
            r4 = 2
            r5 = 1
            if (r2 == r5) goto L_0x003b
            if (r2 != r4) goto L_0x0033
            java.lang.Object r1 = r7.L$1
            java.lang.Object r7 = r7.L$0
            oOOO0O0O.oO0oOooo.OooO0oO r7 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x0030 }
            goto L_0x0067
        L_0x0030:
            r0 = move-exception
            r3 = r7
            goto L_0x0080
        L_0x0033:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x003b:
            java.lang.Object r2 = r7.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r2 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r2
            java.lang.Object r5 = r7.L$0
            oOOO0O0O.oO0oOooo.OooO0oO r5 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x0079 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0079 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0079 }
            if (r0 != 0) goto L_0x0053
            r5.Wja3o2vx62(r3)
        L_0x0051:
            r1 = r3
            goto L_0x0076
        L_0x0053:
            java.lang.Object r0 = r2.eyd3OXAZgV()     // Catch:{ all -> 0x0079 }
            r7.L$0 = r5     // Catch:{ all -> 0x0079 }
            r7.L$1 = r0     // Catch:{ all -> 0x0079 }
            r7.label = r4     // Catch:{ all -> 0x0079 }
            java.lang.Object r7 = r2.Wja3o2vx62(r7)     // Catch:{ all -> 0x0079 }
            if (r7 != r1) goto L_0x0064
            goto L_0x0076
        L_0x0064:
            r1 = r0
            r0 = r7
            r7 = r5
        L_0x0067:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0030 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0030 }
            if (r0 == 0) goto L_0x0073
            r7.Wja3o2vx62(r3)
            goto L_0x0051
        L_0x0073:
            r7.Wja3o2vx62(r3)
        L_0x0076:
            return r1
        L_0x0077:
            r3 = r5
            goto L_0x0080
        L_0x0079:
            r0 = move-exception
            goto L_0x0077
        L_0x007b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            throw r3     // Catch:{ all -> 0x007f }
        L_0x007f:
            r0 = move-exception
        L_0x0080:
            throw r0     // Catch:{ all -> 0x0081 }
        L_0x0081:
            r7 = move-exception
            kotlinx.coroutines.channels.Wja3o2vx62.DxDJysLV5r(r3, r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$singleOrNull$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
