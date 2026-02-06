package kotlinx.coroutines.channels;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {127, 130}, m = "last")
final class ChannelsKt__DeprecatedKt$last$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$last$1(C9872eyd3OXAZgV<? super ChannelsKt__DeprecatedKt$last$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0070 A[Catch:{ all -> 0x0034 }] */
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
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$last$1 r8 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$last$1
            r8.<init>(r7)
        L_0x0017:
            java.lang.Object r0 = r8.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r8.label
            r3 = 0
            if (r2 == 0) goto L_0x0086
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
            goto L_0x0068
        L_0x0034:
            r8 = move-exception
            r3 = r6
            goto L_0x008b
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
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x0084 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0084 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0084 }
            if (r0 == 0) goto L_0x007c
            java.lang.Object r0 = r2.eyd3OXAZgV()     // Catch:{ all -> 0x0084 }
            r6 = r5
            r5 = r2
            r2 = r0
        L_0x0059:
            r8.L$0 = r6     // Catch:{ all -> 0x0034 }
            r8.L$1 = r5     // Catch:{ all -> 0x0034 }
            r8.L$2 = r2     // Catch:{ all -> 0x0034 }
            r8.label = r4     // Catch:{ all -> 0x0034 }
            java.lang.Object r0 = r5.Wja3o2vx62(r8)     // Catch:{ all -> 0x0034 }
            if (r0 != r1) goto L_0x0068
            goto L_0x0079
        L_0x0068:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0034 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0034 }
            if (r0 == 0) goto L_0x0075
            java.lang.Object r2 = r5.eyd3OXAZgV()     // Catch:{ all -> 0x0034 }
            goto L_0x0059
        L_0x0075:
            r6.Wja3o2vx62(r3)
            r1 = r2
        L_0x0079:
            return r1
        L_0x007a:
            r3 = r5
            goto L_0x008b
        L_0x007c:
            java.util.NoSuchElementException r8 = new java.util.NoSuchElementException     // Catch:{ all -> 0x0084 }
            java.lang.String r0 = "ReceiveChannel is empty."
            r8.<init>(r0)     // Catch:{ all -> 0x0084 }
            throw r8     // Catch:{ all -> 0x0084 }
        L_0x0084:
            r8 = move-exception
            goto L_0x007a
        L_0x0086:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            throw r3     // Catch:{ all -> 0x008a }
        L_0x008a:
            r8 = move-exception
        L_0x008b:
            throw r8     // Catch:{ all -> 0x008c }
        L_0x008c:
            r0 = move-exception
            kotlinx.coroutines.channels.Wja3o2vx62.DxDJysLV5r(r3, r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$last$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
