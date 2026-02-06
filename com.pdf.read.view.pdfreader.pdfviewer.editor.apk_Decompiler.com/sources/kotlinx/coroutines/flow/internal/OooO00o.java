package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.internal.eyd3OXAZgV;
import oOOO0O0O.oO0oOoo.C8440Wja3o2vx62;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class OooO00o implements C8510cWbN6pumKk {
    @NotNull
    private final Object countOrElement;
    @NotNull
    private final C9869SJowARcXwM emitContext;
    @NotNull
    private final Function2<Object, C9872eyd3OXAZgV<? super Unit>, Object> emitRef;

    public OooO00o(C8510cWbN6pumKk cwbn6pumkk, C9869SJowARcXwM sJowARcXwM) {
        this.emitContext = sJowARcXwM;
        this.countOrElement = eyd3OXAZgV.Wja3o2vx62(sJowARcXwM);
        this.emitRef = new UndispatchedContextCollector$emitRef$1(cwbn6pumkk, (C9872eyd3OXAZgV<? super UndispatchedContextCollector$emitRef$1>) null);
    }

    public final Object emit(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        Object Wja3o2vx62 = C8440Wja3o2vx62.Wja3o2vx62(this.emitContext, obj, this.countOrElement, this.emitRef, eyd3oxazgv);
        return Wja3o2vx62 == CoroutineSingletons.COROUTINE_SUSPENDED ? Wja3o2vx62 : Unit.INSTANCE;
    }
}
