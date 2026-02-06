package androidx.compose.runtime.saveable;

import androidx.compose.runtime.BsUTWEAMAI;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000.C1068OooO0o0;
import oOOO0O0O.o000OOo.C1439BsUTWEAMAI;
import oOOO0O0O.o000OOo.C1442R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.oo0o0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class RememberSaveableKt$mutableStateSaver$1$1 extends Lambda implements Function2<C1442R7N8DF4OVS, C3036Oooo0oO, C3036Oooo0oO> {
    final /* synthetic */ C1439BsUTWEAMAI $this_with;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RememberSaveableKt$mutableStateSaver$1$1(C1439BsUTWEAMAI bsUTWEAMAI) {
        super(2);
        this.$this_with = bsUTWEAMAI;
    }

    public final C3036Oooo0oO invoke(C1442R7N8DF4OVS r7n8df4ovs, C3036Oooo0oO oooo0oO) {
        if (oooo0oO instanceof C1068OooO0o0) {
            C1439BsUTWEAMAI bsUTWEAMAI = this.$this_with;
            Object invoke = ((Function2) ((Wja3o2vx62) bsUTWEAMAI).o0000OO).invoke(r7n8df4ovs, oooo0oO.getValue());
            if (invoke == null) {
                return null;
            }
            oo0o0Oo SJowARcXwM = ((C1068OooO0o0) oooo0oO).SJowARcXwM();
            C8255OooO0o0.OooOO0O(SJowARcXwM, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<kotlin.Any?>");
            return BsUTWEAMAI.cWbN6pumKk(invoke, SJowARcXwM);
        }
        throw new IllegalArgumentException("If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()".toString());
    }
}
