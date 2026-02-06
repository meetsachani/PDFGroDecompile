package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.internal.SJowARcXwM;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: kotlinx.coroutines.flow.OooOOo  reason: case insensitive filesystem */
public final class C7026OooOOo implements C8507R7N8DF4OVS {
    public final /* synthetic */ C8507R7N8DF4OVS o0000OO;
    public final /* synthetic */ C8507R7N8DF4OVS o0000OO0;
    public final /* synthetic */ Function3 o0000OOO;

    public C7026OooOOo(C8507R7N8DF4OVS r7n8df4ovs, C8507R7N8DF4OVS r7n8df4ovs2, Function3 function3) {
        this.o0000OO0 = r7n8df4ovs;
        this.o0000OO = r7n8df4ovs2;
        this.o0000OOO = function3;
    }

    public final Object collect(C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV eyd3oxazgv) {
        Object HISPj7KHQ7 = SJowARcXwM.HISPj7KHQ7(new C8507R7N8DF4OVS[]{this.o0000OO0, this.o0000OO}, FlowKt__ZipKt$nullArrayFactory$1.INSTANCE, new FlowKt__ZipKt$combine$1$1(this.o0000OOO, (C9872eyd3OXAZgV<? super FlowKt__ZipKt$combine$1$1>) null), cwbn6pumkk, eyd3oxazgv);
        return HISPj7KHQ7 == CoroutineSingletons.COROUTINE_SUSPENDED ? HISPj7KHQ7 : Unit.INSTANCE;
    }
}
