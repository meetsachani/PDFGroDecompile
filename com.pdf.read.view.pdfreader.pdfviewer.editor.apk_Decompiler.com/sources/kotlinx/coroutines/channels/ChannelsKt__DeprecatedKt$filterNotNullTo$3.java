package kotlinx.coroutines.channels;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOooo.C8526OooO0oo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {517, 272}, m = "filterNotNullTo")
final class ChannelsKt__DeprecatedKt$filterNotNullTo$3<E, C extends C8526OooO0oo> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$filterNotNullTo$3(C9872eyd3OXAZgV<? super ChannelsKt__DeprecatedKt$filterNotNullTo$3> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0058 A[Catch:{ all -> 0x0036 }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x007b A[Catch:{ all -> 0x0036 }] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x007c A[Catch:{ all -> 0x0036 }] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
        /*
            r8 = this;
            r8.result = r9
            int r9 = r8.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r9 = r9 | r0
            r8.label = r9
            r1 = r9 & r0
            if (r1 == 0) goto L_0x0012
            int r9 = r9 - r0
            r8.label = r9
            r9 = r8
            goto L_0x0017
        L_0x0012:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$3 r9 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$3
            r9.<init>(r8)
        L_0x0017:
            java.lang.Object r0 = r9.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r9.label
            r3 = 0
            if (r2 == 0) goto L_0x0083
            r4 = 2
            r5 = 1
            if (r2 == r5) goto L_0x0041
            if (r2 != r4) goto L_0x0039
            java.lang.Object r2 = r9.L$2
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r2 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r2
            java.lang.Object r6 = r9.L$1
            oOOO0O0O.oO0oOooo.OooO0oO r6 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r6
            java.lang.Object r7 = r9.L$0
            oOOO0O0O.oO0oOooo.OooO0oo r7 = (oOOO0O0O.oO0oOooo.C8526OooO0oo) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x0036 }
            goto L_0x006d
        L_0x0036:
            r9 = move-exception
            r3 = r6
            goto L_0x0088
        L_0x0039:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x0041:
            java.lang.Object r2 = r9.L$2
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r2 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r2
            java.lang.Object r6 = r9.L$1
            oOOO0O0O.oO0oOooo.OooO0oO r6 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r6
            java.lang.Object r7 = r9.L$0
            oOOO0O0O.oO0oOooo.OooO0oo r7 = (oOOO0O0O.oO0oOooo.C8526OooO0oo) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x0036 }
        L_0x0050:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0036 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0036 }
            if (r0 == 0) goto L_0x007c
            java.lang.Object r0 = r2.eyd3OXAZgV()     // Catch:{ all -> 0x0036 }
            if (r0 == 0) goto L_0x006d
            r9.L$0 = r7     // Catch:{ all -> 0x0036 }
            r9.L$1 = r6     // Catch:{ all -> 0x0036 }
            r9.L$2 = r2     // Catch:{ all -> 0x0036 }
            r9.label = r4     // Catch:{ all -> 0x0036 }
            java.lang.Object r0 = r7.OooO0Oo(r0, r9)     // Catch:{ all -> 0x0036 }
            if (r0 != r1) goto L_0x006d
            goto L_0x0082
        L_0x006d:
            r9.L$0 = r7     // Catch:{ all -> 0x0036 }
            r9.L$1 = r6     // Catch:{ all -> 0x0036 }
            r9.L$2 = r2     // Catch:{ all -> 0x0036 }
            r9.label = r5     // Catch:{ all -> 0x0036 }
            java.lang.Object r0 = r2.Wja3o2vx62(r9)     // Catch:{ all -> 0x0036 }
            if (r0 != r1) goto L_0x0050
            goto L_0x0082
        L_0x007c:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0036 }
            r6.Wja3o2vx62(r3)
            r1 = r7
        L_0x0082:
            return r1
        L_0x0083:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            throw r3     // Catch:{ all -> 0x0087 }
        L_0x0087:
            r9 = move-exception
        L_0x0088:
            throw r9     // Catch:{ all -> 0x0089 }
        L_0x0089:
            r0 = move-exception
            kotlinx.coroutines.channels.Wja3o2vx62.DxDJysLV5r(r3, r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
