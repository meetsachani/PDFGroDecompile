package oOOO0O0O.oO0oOoo0;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.DxDJysLV5r;
import oOOO0O0O.oO0oOoo.C8440Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoo0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C8442BsUTWEAMAI implements C8507R7N8DF4OVS {
    public final Function2 o0000OO;
    public final Function1 o0000OO0;
    @NotNull
    private final C8507R7N8DF4OVS upstream;

    public C8442BsUTWEAMAI(C8507R7N8DF4OVS r7n8df4ovs, Function1 function1, Function2 function2) {
        this.upstream = r7n8df4ovs;
        this.o0000OO0 = function1;
        this.o0000OO = function2;
    }

    public final Object collect(C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV eyd3oxazgv) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = C8440Wja3o2vx62.Wja3o2vx62;
        Object collect = this.upstream.collect(new DxDJysLV5r(this, ref$ObjectRef, cwbn6pumkk), eyd3oxazgv);
        return collect == CoroutineSingletons.COROUTINE_SUSPENDED ? collect : Unit.INSTANCE;
    }
}
