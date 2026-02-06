package kotlinx.coroutines.channels;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {153, 156}, m = "lastOrNull")
final class ChannelsKt__DeprecatedKt$lastOrNull$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$lastOrNull$1(C9872eyd3OXAZgV<? super ChannelsKt__DeprecatedKt$lastOrNull$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0075 A[Catch:{ all -> 0x0034 }] */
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
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$lastOrNull$1 r8 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$lastOrNull$1
            r8.<init>(r7)
        L_0x0017:
            java.lang.Object r0 = r8.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r8.label
            r3 = 0
            if (r2 == 0) goto L_0x0083
            r4 = 2
            r5 = 1
            if (r2 == r5) goto L_0x003f
            if (r2 != r4) goto L_0x0037
            java.lang.Object r2 = r8.L$2
            java.lang.Object r5 = r8.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r5 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r5
            java.lang.Object r6 = r8.L$0
            oOOO0O0O.oO0oOooo.OooO0oO r6 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x0034 }
            goto L_0x006d
        L_0x0034:
            r8 = move-exception
            r3 = r6
            goto L_0x0088
        L_0x0037:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x003f:
            java.lang.Object r2 = r8.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r2 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r2
            java.lang.Object r5 = r8.L$0
            oOOO0O0O.oO0oOooo.OooO0oO r5 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x0081 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0081 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0081 }
            if (r0 != 0) goto L_0x0057
            r5.Wja3o2vx62(r3)
            r1 = r3
            goto L_0x007e
        L_0x0057:
            java.lang.Object r0 = r2.eyd3OXAZgV()     // Catch:{ all -> 0x0081 }
            r6 = r5
            r5 = r2
            r2 = r0
        L_0x005e:
            r8.L$0 = r6     // Catch:{ all -> 0x0034 }
            r8.L$1 = r5     // Catch:{ all -> 0x0034 }
            r8.L$2 = r2     // Catch:{ all -> 0x0034 }
            r8.label = r4     // Catch:{ all -> 0x0034 }
            java.lang.Object r0 = r5.Wja3o2vx62(r8)     // Catch:{ all -> 0x0034 }
            if (r0 != r1) goto L_0x006d
            goto L_0x007e
        L_0x006d:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0034 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0034 }
            if (r0 == 0) goto L_0x007a
            java.lang.Object r2 = r5.eyd3OXAZgV()     // Catch:{ all -> 0x0034 }
            goto L_0x005e
        L_0x007a:
            r6.Wja3o2vx62(r3)
            r1 = r2
        L_0x007e:
            return r1
        L_0x007f:
            r3 = r5
            goto L_0x0088
        L_0x0081:
            r8 = move-exception
            goto L_0x007f
        L_0x0083:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            throw r3     // Catch:{ all -> 0x0087 }
        L_0x0087:
            r8 = move-exception
        L_0x0088:
            throw r8     // Catch:{ all -> 0x0089 }
        L_0x0089:
            r0 = move-exception
            kotlinx.coroutines.channels.Wja3o2vx62.DxDJysLV5r(r3, r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$lastOrNull$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
