package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oO0oo00O.C8567OooOOO0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class SJowARcXwM {
    public static final Object HISPj7KHQ7(C8507R7N8DF4OVS[] r7n8df4ovsArr, Function0 function0, Function3 function3, C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV eyd3oxazgv) {
        CombineKt$combineInternal$2 combineKt$combineInternal$2 = new CombineKt$combineInternal$2(r7n8df4ovsArr, function0, function3, cwbn6pumkk, (C9872eyd3OXAZgV<? super CombineKt$combineInternal$2>) null);
        C8567OooOOO0 oooOOO0 = new C8567OooOOO0(eyd3oxazgv, eyd3oxazgv.getContext());
        Object OoooOo0 = C8255OooO0o0.OoooOo0(oooOOO0, oooOOO0, combineKt$combineInternal$2);
        return OoooOo0 == CoroutineSingletons.COROUTINE_SUSPENDED ? OoooOo0 : Unit.INSTANCE;
    }
}
