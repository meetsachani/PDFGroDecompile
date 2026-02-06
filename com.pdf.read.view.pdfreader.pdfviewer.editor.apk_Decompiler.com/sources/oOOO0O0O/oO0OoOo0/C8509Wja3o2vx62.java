package oOOO0O0O.oO0oOoo0;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.R7N8DF4OVS;
import kotlinx.coroutines.flow.eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoo0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C8509Wja3o2vx62 implements C8444HISPj7KHQ7 {
    @NotNull
    private final C8507R7N8DF4OVS flow;

    public C8509Wja3o2vx62(R7N8DF4OVS r7n8df4ovs) {
        this.flow = r7n8df4ovs;
    }

    public final Object collect(C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV eyd3oxazgv) {
        Object collect = this.flow.collect(new eyd3OXAZgV(cwbn6pumkk), eyd3oxazgv);
        return collect == CoroutineSingletons.COROUTINE_SUSPENDED ? collect : Unit.INSTANCE;
    }
}
