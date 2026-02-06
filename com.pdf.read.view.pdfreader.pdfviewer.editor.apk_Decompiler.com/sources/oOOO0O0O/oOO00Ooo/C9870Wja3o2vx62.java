package oOOO0O0O.oOo00OoO;

import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oOo00OoO.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C9870Wja3o2vx62 implements C9871cWbN6pumKk {
    @NotNull
    private final Function1<C9868R7N8DF4OVS, Object> safeCast;
    @NotNull
    private final C9871cWbN6pumKk topmostKey;

    public C9870Wja3o2vx62(C9871cWbN6pumKk cwbn6pumkk, Function1 function1) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "baseKey");
        C8255OooO0o0.OooOOO0(function1, "safeCast");
        this.safeCast = function1;
        this.topmostKey = cwbn6pumkk instanceof C9870Wja3o2vx62 ? ((C9870Wja3o2vx62) cwbn6pumkk).topmostKey : cwbn6pumkk;
    }

    public final boolean HISPj7KHQ7(C9871cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "key");
        return cwbn6pumkk == this || this.topmostKey == cwbn6pumkk;
    }

    public final C9868R7N8DF4OVS Wja3o2vx62(C9868R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "element");
        return (C9868R7N8DF4OVS) this.safeCast.invoke(r7n8df4ovs);
    }
}
