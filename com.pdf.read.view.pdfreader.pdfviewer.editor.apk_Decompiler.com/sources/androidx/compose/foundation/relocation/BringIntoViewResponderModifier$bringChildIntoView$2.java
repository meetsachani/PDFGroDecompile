package androidx.compose.foundation.relocation;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.relocation.BringIntoViewResponderModifier$bringChildIntoView$2", f = "BringIntoViewResponder.kt", l = {214, 223, 230}, m = "invokeSuspend")
final class BringIntoViewResponderModifier$bringChildIntoView$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C1174OooO0Oo $childCoordinates;
    final /* synthetic */ DxDJysLV5r $rect;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DxDJysLV5r this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BringIntoViewResponderModifier$bringChildIntoView$2(DxDJysLV5r dxDJysLV5r, C1174OooO0Oo oooO0Oo, DxDJysLV5r dxDJysLV5r2, C9872eyd3OXAZgV<? super BringIntoViewResponderModifier$bringChildIntoView$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = dxDJysLV5r;
        this.$childCoordinates = oooO0Oo;
        this.$rect = dxDJysLV5r2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        BringIntoViewResponderModifier$bringChildIntoView$2 bringIntoViewResponderModifier$bringChildIntoView$2 = new BringIntoViewResponderModifier$bringChildIntoView$2(this.this$0, this.$childCoordinates, this.$rect, eyd3oxazgv);
        bringIntoViewResponderModifier$bringChildIntoView$2.L$0 = obj;
        return bringIntoViewResponderModifier$bringChildIntoView$2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:52:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0113  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x013c  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0149  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L_0x0042
            if (r1 == r4) goto L_0x0039
            if (r1 == r3) goto L_0x0024
            if (r1 != r2) goto L_0x001c
            java.lang.Object r0 = r11.L$0
            kotlin.Pair r0 = (kotlin.Pair) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)     // Catch:{ all -> 0x0019 }
            goto L_0x00f7
        L_0x0019:
            r12 = move-exception
            goto L_0x014f
        L_0x001c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0024:
            java.lang.Object r1 = r11.L$2
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r3 = r11.L$1
            kotlin.Pair r3 = (kotlin.Pair) r3
            java.lang.Object r4 = r11.L$0
            oOOO0O0O.o0000OO.OooO0Oo r4 = (oOOO0O0O.o0000OO.C1174OooO0Oo) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)     // Catch:{ all -> 0x0035 }
            goto L_0x00dd
        L_0x0035:
            r12 = move-exception
            r0 = r3
            goto L_0x014f
        L_0x0039:
            java.lang.Object r0 = r11.L$0
            kotlin.Pair r0 = (kotlin.Pair) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)     // Catch:{ all -> 0x0019 }
            goto L_0x012c
        L_0x0042:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            java.lang.Object r12 = r11.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r12 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r12
            androidx.compose.foundation.relocation.DxDJysLV5r r1 = r11.this$0
            oOOO0O0O.o0000OO.OooO0Oo r1 = r1.SJowARcXwM()
            if (r1 != 0) goto L_0x0054
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        L_0x0054:
            oOOO0O0O.o0000OO.OooO0Oo r6 = r11.$childCoordinates
            androidx.compose.ui.node.R7N8DF4OVS r6 = (androidx.compose.ui.node.R7N8DF4OVS) r6
            boolean r6 = r6.o00000Oo()
            if (r6 != 0) goto L_0x0061
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        L_0x0061:
            oOOO0O0O.o0000OO.OooO0Oo r6 = r11.$childCoordinates
            oOOO0O0O.o00000OO.DxDJysLV5r r7 = r11.$rect
            r8 = 0
            r9 = r1
            androidx.compose.ui.node.R7N8DF4OVS r9 = (androidx.compose.ui.node.R7N8DF4OVS) r9
            oOOO0O0O.o00000OO.DxDJysLV5r r6 = r9.o00000oO(r6, r8)
            long r8 = r6.OooO0OO()
            oOOO0O0O.o00000OO.DxDJysLV5r r6 = r7.OooO(r8)
            oOOO0O0O.oOo00OoO.SJowARcXwM r12 = r12.getCoroutineContext()
            oOOO0O0O.oO0oOoO0.OoooOoO r12 = oOOO0O0O.o00O0O.SJowARcXwM.OooOOOO(r12)
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r6, r12)
            androidx.compose.foundation.relocation.DxDJysLV5r r12 = r11.this$0
            kotlin.Pair r12 = r12.newestReceivedRequest
            androidx.compose.foundation.relocation.DxDJysLV5r r8 = r11.this$0
            r8.newestReceivedRequest = r7
            if (r12 == 0) goto L_0x011e
            java.lang.Object r8 = r12.getFirst()     // Catch:{ all -> 0x011b }
            oOOO0O0O.o00000OO.DxDJysLV5r r8 = (oOOO0O0O.o00000OO.DxDJysLV5r) r8     // Catch:{ all -> 0x011b }
            float r9 = r8.OyIbF7L6XB()     // Catch:{ all -> 0x011b }
            float r10 = r6.OyIbF7L6XB()     // Catch:{ all -> 0x011b }
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 > 0) goto L_0x011e
            float r9 = r8.OooO0O0()     // Catch:{ all -> 0x011b }
            float r10 = r6.OooO0O0()     // Catch:{ all -> 0x011b }
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 > 0) goto L_0x011e
            float r9 = r8.OooO00o()     // Catch:{ all -> 0x011b }
            float r10 = r6.OooO00o()     // Catch:{ all -> 0x011b }
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 < 0) goto L_0x011e
            float r8 = r8.DxDJysLV5r()     // Catch:{ all -> 0x011b }
            float r6 = r6.DxDJysLV5r()     // Catch:{ all -> 0x011b }
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 < 0) goto L_0x011e
            java.lang.Object r4 = r12.getSecond()     // Catch:{ all -> 0x011b }
            oOOO0O0O.oO0oOoO0.OoooOoO r4 = (oOOO0O0O.oO0oOoO0.C8395OoooOoO) r4     // Catch:{ all -> 0x011b }
            r11.L$0 = r1     // Catch:{ all -> 0x011b }
            r11.L$1 = r7     // Catch:{ all -> 0x011b }
            r11.L$2 = r12     // Catch:{ all -> 0x011b }
            r11.label = r3     // Catch:{ all -> 0x011b }
            java.lang.Object r3 = r4.OoooOoO(r11)     // Catch:{ all -> 0x011b }
            if (r3 != r0) goto L_0x00da
            return r0
        L_0x00da:
            r4 = r1
            r3 = r7
            r1 = r12
        L_0x00dd:
            androidx.compose.foundation.relocation.DxDJysLV5r r12 = r11.this$0     // Catch:{ all -> 0x0035 }
            kotlin.Pair r12 = r12.newestDispatchedRequest     // Catch:{ all -> 0x0035 }
            if (r12 != r1) goto L_0x00f8
            androidx.compose.foundation.relocation.DxDJysLV5r r12 = r11.this$0     // Catch:{ all -> 0x0035 }
            r11.L$0 = r3     // Catch:{ all -> 0x0035 }
            r11.L$1 = r5     // Catch:{ all -> 0x0035 }
            r11.L$2 = r5     // Catch:{ all -> 0x0035 }
            r11.label = r2     // Catch:{ all -> 0x0035 }
            java.lang.Object r12 = androidx.compose.foundation.relocation.DxDJysLV5r.OooO0Oo(r12, r3, r4, r11)     // Catch:{ all -> 0x0035 }
            if (r12 != r0) goto L_0x00f6
            return r0
        L_0x00f6:
            r0 = r3
        L_0x00f7:
            r3 = r0
        L_0x00f8:
            androidx.compose.foundation.relocation.DxDJysLV5r r12 = r11.this$0
            kotlin.Pair r12 = r12.newestDispatchedRequest
            androidx.compose.foundation.relocation.DxDJysLV5r r0 = r11.this$0
            kotlin.Pair r0 = r0.newestReceivedRequest
            if (r12 != r0) goto L_0x010b
            androidx.compose.foundation.relocation.DxDJysLV5r r12 = r11.this$0
            r12.newestDispatchedRequest = null
        L_0x010b:
            androidx.compose.foundation.relocation.DxDJysLV5r r12 = r11.this$0
            kotlin.Pair r12 = r12.newestReceivedRequest
            if (r12 != r3) goto L_0x0118
            androidx.compose.foundation.relocation.DxDJysLV5r r12 = r11.this$0
            r12.newestReceivedRequest = r5
        L_0x0118:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        L_0x011b:
            r12 = move-exception
            r0 = r7
            goto L_0x014f
        L_0x011e:
            androidx.compose.foundation.relocation.DxDJysLV5r r12 = r11.this$0     // Catch:{ all -> 0x011b }
            r11.L$0 = r7     // Catch:{ all -> 0x011b }
            r11.label = r4     // Catch:{ all -> 0x011b }
            java.lang.Object r12 = androidx.compose.foundation.relocation.DxDJysLV5r.OooO0Oo(r12, r7, r1, r11)     // Catch:{ all -> 0x011b }
            if (r12 != r0) goto L_0x012b
            return r0
        L_0x012b:
            r0 = r7
        L_0x012c:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0019 }
            androidx.compose.foundation.relocation.DxDJysLV5r r1 = r11.this$0
            kotlin.Pair r1 = r1.newestDispatchedRequest
            androidx.compose.foundation.relocation.DxDJysLV5r r2 = r11.this$0
            kotlin.Pair r2 = r2.newestReceivedRequest
            if (r1 != r2) goto L_0x0141
            androidx.compose.foundation.relocation.DxDJysLV5r r1 = r11.this$0
            r1.newestDispatchedRequest = null
        L_0x0141:
            androidx.compose.foundation.relocation.DxDJysLV5r r1 = r11.this$0
            kotlin.Pair r1 = r1.newestReceivedRequest
            if (r1 != r0) goto L_0x014e
            androidx.compose.foundation.relocation.DxDJysLV5r r0 = r11.this$0
            r0.newestReceivedRequest = r5
        L_0x014e:
            return r12
        L_0x014f:
            androidx.compose.foundation.relocation.DxDJysLV5r r1 = r11.this$0
            kotlin.Pair r1 = r1.newestDispatchedRequest
            androidx.compose.foundation.relocation.DxDJysLV5r r2 = r11.this$0
            kotlin.Pair r2 = r2.newestReceivedRequest
            if (r1 != r2) goto L_0x0162
            androidx.compose.foundation.relocation.DxDJysLV5r r1 = r11.this$0
            r1.newestDispatchedRequest = null
        L_0x0162:
            androidx.compose.foundation.relocation.DxDJysLV5r r1 = r11.this$0
            kotlin.Pair r1 = r1.newestReceivedRequest
            if (r1 != r0) goto L_0x016f
            androidx.compose.foundation.relocation.DxDJysLV5r r0 = r11.this$0
            r0.newestReceivedRequest = r5
        L_0x016f:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.relocation.BringIntoViewResponderModifier$bringChildIntoView$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((BringIntoViewResponderModifier$bringChildIntoView$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
