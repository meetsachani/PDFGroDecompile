package oOOO0O0O.oO0oOoo;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oO0oOooo.C8526OooO0oo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class OooO0OO implements C8510cWbN6pumKk {
    @NotNull
    private final C8526OooO0oo channel;

    public OooO0OO(C8526OooO0oo oooO0oo) {
        this.channel = oooO0oo;
    }

    public final Object emit(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        Object OooO0Oo = this.channel.OooO0Oo(obj, eyd3oxazgv);
        return OooO0Oo == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO0Oo : Unit.INSTANCE;
    }
}
