package coil.compose;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.AdaptedFunctionReference;
import oOOO0O0O.o0ooOO.C3467BsUTWEAMAI;
import oOOO0O0O.oO0oO00o.C8217R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8250OooO00o;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final /* synthetic */ class eyd3OXAZgV implements C8510cWbN6pumKk, C8250OooO00o {
    public final /* synthetic */ BsUTWEAMAI o0000OO0;

    public eyd3OXAZgV(BsUTWEAMAI bsUTWEAMAI) {
        this.o0000OO0 = bsUTWEAMAI;
    }

    public final Object emit(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        Object access$invokeSuspend$updateState = AsyncImagePainter$onRemembered$1.invokeSuspend$updateState(this.o0000OO0, (C3467BsUTWEAMAI) obj, eyd3oxazgv);
        return access$invokeSuspend$updateState == CoroutineSingletons.COROUTINE_SUSPENDED ? access$invokeSuspend$updateState : Unit.INSTANCE;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8510cWbN6pumKk) || !(obj instanceof C8250OooO00o)) {
            return false;
        }
        return getFunctionDelegate().equals(((C8250OooO00o) obj).getFunctionDelegate());
    }

    public final C8217R7N8DF4OVS getFunctionDelegate() {
        return new AdaptedFunctionReference(2, this.o0000OO0, BsUTWEAMAI.class, "updateState", "updateState(Lcoil/compose/AsyncImagePainter$State;)V", 4);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
