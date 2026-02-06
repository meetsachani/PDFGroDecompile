package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.HISPj7KHQ7;
import oOOO0O0O.oO0oOoo0.C8443DxDJysLV5r;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class Wja3o2vx62 extends C8443DxDJysLV5r {
    @NotNull
    private final Function2<C8524OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> block;

    public Wja3o2vx62(Function2 function2, C9869SJowARcXwM sJowARcXwM, int i, BufferOverflow bufferOverflow) {
        super(function2, sJowARcXwM, i, bufferOverflow);
        this.block = function2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object BsUTWEAMAI(oOOO0O0O.oO0oOooo.C8524OooO0o0 r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.CallbackFlowBuilder$collectTo$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            kotlinx.coroutines.flow.CallbackFlowBuilder$collectTo$1 r0 = (kotlinx.coroutines.flow.CallbackFlowBuilder$collectTo$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.flow.CallbackFlowBuilder$collectTo$1 r0 = new kotlinx.coroutines.flow.CallbackFlowBuilder$collectTo$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            java.lang.Object r5 = r0.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r5 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0041
        L_0x002b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0033:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = super.BsUTWEAMAI(r5, r0)
            if (r6 != r1) goto L_0x0041
            return r1
        L_0x0041:
            oOOO0O0O.oO0oOooo.R7N8DF4OVS r5 = (oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS) r5
            boolean r5 = r5.OooOO0()
            if (r5 == 0) goto L_0x004c
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L_0x004c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Wja3o2vx62.BsUTWEAMAI(oOOO0O0O.oO0oOooo.OooO0o0, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final HISPj7KHQ7 R7N8DF4OVS(C9869SJowARcXwM sJowARcXwM, int i, BufferOverflow bufferOverflow) {
        return new Wja3o2vx62(this.block, sJowARcXwM, i, bufferOverflow);
    }
}
