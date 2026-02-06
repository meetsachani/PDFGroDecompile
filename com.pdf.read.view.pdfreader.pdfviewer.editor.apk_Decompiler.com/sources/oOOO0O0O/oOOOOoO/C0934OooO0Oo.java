package oOOO0O0O.OooooOO;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;
import oOOO0O0O.oO0oOoo0.C8487OoooO;
import oOOO0O0O.oO0oOoo0.C8497Ooooo00;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: oOOO0O0O.OooooOO.OooO0Oo  reason: case insensitive filesystem */
public final class C0934OooO0Oo implements C0933OooO0OO {
    private final C8487OoooO interactions = C8497Ooooo00.Wja3o2vx62(0, 16, BufferOverflow.DROP_OLDEST, 1);

    public final Object HISPj7KHQ7(C0931OooO00o oooO00o, C9872eyd3OXAZgV eyd3oxazgv) {
        Object emit = this.interactions.emit(oooO00o, eyd3oxazgv);
        return emit == CoroutineSingletons.COROUTINE_SUSPENDED ? emit : Unit.INSTANCE;
    }

    public final C8487OoooO Wja3o2vx62() {
        return this.interactions;
    }

    public final boolean eyd3OXAZgV(C0931OooO00o oooO00o) {
        return this.interactions.HISPj7KHQ7(oooO00o);
    }
}
