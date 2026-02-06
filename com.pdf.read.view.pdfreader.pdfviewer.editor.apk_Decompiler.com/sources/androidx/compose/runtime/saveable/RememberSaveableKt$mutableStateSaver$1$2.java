package androidx.compose.runtime.saveable;

import androidx.compose.runtime.BsUTWEAMAI;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000.C1068OooO0o0;
import oOOO0O0O.o000OOo.C1439BsUTWEAMAI;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.oo0o0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class RememberSaveableKt$mutableStateSaver$1$2 extends Lambda implements Function1<C3036Oooo0oO, C3036Oooo0oO> {
    final /* synthetic */ C1439BsUTWEAMAI $this_with;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RememberSaveableKt$mutableStateSaver$1$2(C1439BsUTWEAMAI bsUTWEAMAI) {
        super(1);
        this.$this_with = bsUTWEAMAI;
    }

    public final C3036Oooo0oO invoke(C3036Oooo0oO oooo0oO) {
        Object obj;
        if (oooo0oO instanceof C1068OooO0o0) {
            if (oooo0oO.getValue() != null) {
                C1439BsUTWEAMAI bsUTWEAMAI = this.$this_with;
                Object value = oooo0oO.getValue();
                C8255OooO0o0.OooOO0(value);
                obj = ((Function1) ((Wja3o2vx62) bsUTWEAMAI).o0000OOO).invoke(value);
            } else {
                obj = null;
            }
            oo0o0Oo SJowARcXwM = ((C1068OooO0o0) oooo0oO).SJowARcXwM();
            C8255OooO0o0.OooOO0O(SJowARcXwM, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver$lambda$3?>");
            return BsUTWEAMAI.cWbN6pumKk(obj, SJowARcXwM);
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }
}
