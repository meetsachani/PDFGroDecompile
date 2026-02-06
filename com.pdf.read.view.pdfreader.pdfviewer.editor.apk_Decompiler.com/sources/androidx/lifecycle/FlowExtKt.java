package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class FlowExtKt {
    public static final <T> C8507R7N8DF4OVS flowWithLifecycle(C8507R7N8DF4OVS r7n8df4ovs, Lifecycle lifecycle, Lifecycle.State state) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "<this>");
        C8255OooO0o0.OooOOO0(lifecycle, "lifecycle");
        C8255OooO0o0.OooOOO0(state, "minActiveState");
        return BsUTWEAMAI.BsUTWEAMAI(new FlowExtKt$flowWithLifecycle$1(lifecycle, state, r7n8df4ovs, (C9872eyd3OXAZgV<? super FlowExtKt$flowWithLifecycle$1>) null));
    }

    public static /* synthetic */ C8507R7N8DF4OVS flowWithLifecycle$default(C8507R7N8DF4OVS r7n8df4ovs, Lifecycle lifecycle, Lifecycle.State state, int i, Object obj) {
        if ((i & 2) != 0) {
            state = Lifecycle.State.STARTED;
        }
        return flowWithLifecycle(r7n8df4ovs, lifecycle, state);
    }
}
