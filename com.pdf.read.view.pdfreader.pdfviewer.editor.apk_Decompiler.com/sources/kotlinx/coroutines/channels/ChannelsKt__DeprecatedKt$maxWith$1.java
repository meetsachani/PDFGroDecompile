package kotlinx.coroutines.channels;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {450, 452}, m = "maxWith")
final class ChannelsKt__DeprecatedKt$maxWith$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$maxWith$1(C9872eyd3OXAZgV<? super ChannelsKt__DeprecatedKt$maxWith$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0088, code lost:
        if (r7.compare(r2, r0) < 0) goto L_0x0066;
     */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0080 A[Catch:{ all -> 0x0038 }] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
        /*
            r9 = this;
            r9.result = r10
            int r10 = r9.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r10 = r10 | r0
            r9.label = r10
            r1 = r10 & r0
            if (r1 == 0) goto L_0x0012
            int r10 = r10 - r0
            r9.label = r10
            r10 = r9
            goto L_0x0017
        L_0x0012:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$maxWith$1 r10 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$maxWith$1
            r10.<init>(r9)
        L_0x0017:
            java.lang.Object r0 = r10.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r10.label
            r3 = 0
            if (r2 == 0) goto L_0x0094
            r4 = 2
            r5 = 1
            if (r2 == r5) goto L_0x0043
            if (r2 != r4) goto L_0x003b
            java.lang.Object r2 = r10.L$3
            java.lang.Object r5 = r10.L$2
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r5 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r5
            java.lang.Object r6 = r10.L$1
            oOOO0O0O.oO0oOooo.OooO0oO r6 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r6
            java.lang.Object r7 = r10.L$0
            java.util.Comparator r7 = (java.util.Comparator) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x0038 }
            goto L_0x0078
        L_0x0038:
            r10 = move-exception
            r3 = r6
            goto L_0x0099
        L_0x003b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x0043:
            java.lang.Object r2 = r10.L$2
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r2 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r2
            java.lang.Object r5 = r10.L$1
            oOOO0O0O.oO0oOooo.OooO0oO r5 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r5
            java.lang.Object r6 = r10.L$0
            java.util.Comparator r6 = (java.util.Comparator) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x0092 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0092 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0092 }
            if (r0 != 0) goto L_0x005f
            r5.Wja3o2vx62(r3)
            r1 = r3
            goto L_0x008f
        L_0x005f:
            java.lang.Object r0 = r2.eyd3OXAZgV()     // Catch:{ all -> 0x0092 }
            r7 = r6
            r6 = r5
            r5 = r2
        L_0x0066:
            r2 = r0
        L_0x0067:
            r10.L$0 = r7     // Catch:{ all -> 0x0038 }
            r10.L$1 = r6     // Catch:{ all -> 0x0038 }
            r10.L$2 = r5     // Catch:{ all -> 0x0038 }
            r10.L$3 = r2     // Catch:{ all -> 0x0038 }
            r10.label = r4     // Catch:{ all -> 0x0038 }
            java.lang.Object r0 = r5.Wja3o2vx62(r10)     // Catch:{ all -> 0x0038 }
            if (r0 != r1) goto L_0x0078
            goto L_0x008f
        L_0x0078:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0038 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0038 }
            if (r0 == 0) goto L_0x008b
            java.lang.Object r0 = r5.eyd3OXAZgV()     // Catch:{ all -> 0x0038 }
            int r8 = r7.compare(r2, r0)     // Catch:{ all -> 0x0038 }
            if (r8 >= 0) goto L_0x0067
            goto L_0x0066
        L_0x008b:
            r6.Wja3o2vx62(r3)
            r1 = r2
        L_0x008f:
            return r1
        L_0x0090:
            r3 = r5
            goto L_0x0099
        L_0x0092:
            r10 = move-exception
            goto L_0x0090
        L_0x0094:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            throw r3     // Catch:{ all -> 0x0098 }
        L_0x0098:
            r10 = move-exception
        L_0x0099:
            throw r10     // Catch:{ all -> 0x009a }
        L_0x009a:
            r0 = move-exception
            kotlinx.coroutines.channels.Wja3o2vx62.DxDJysLV5r(r3, r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$maxWith$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
