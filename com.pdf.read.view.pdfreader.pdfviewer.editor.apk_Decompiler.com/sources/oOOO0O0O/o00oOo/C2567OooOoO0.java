package oOOO0O0O.o00Ooo;

import androidx.compose.material.C0308OooOOOo;
import androidx.compose.material.C0333OoooO00;
import androidx.compose.material.DrawerValue;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00Ooo.OooOoO0  reason: case insensitive filesystem */
public final class C2567OooOoO0 {
    private final C0333OoooO00 swipeableState;

    public C2567OooOoO0(DrawerValue drawerValue, Function1 function1) {
        C8255OooO0o0.OooOOO0(drawerValue, "initialValue");
        C8255OooO0o0.OooOOO0(function1, "confirmStateChange");
        this.swipeableState = new C0333OoooO00(drawerValue, C0308OooOOOo.AnimationSpec, function1);
    }

    public final C0333OoooO00 DxDJysLV5r() {
        return this.swipeableState;
    }

    public final Object HISPj7KHQ7(C9872eyd3OXAZgV eyd3oxazgv) {
        Object cWbN6pumKk = this.swipeableState.cWbN6pumKk(DrawerValue.Closed, C0308OooOOOo.AnimationSpec, eyd3oxazgv);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (cWbN6pumKk != coroutineSingletons) {
            cWbN6pumKk = Unit.INSTANCE;
        }
        return cWbN6pumKk == coroutineSingletons ? cWbN6pumKk : Unit.INSTANCE;
    }

    public final DrawerValue Wja3o2vx62() {
        return (DrawerValue) this.swipeableState.OooO0Oo();
    }

    public final C3036Oooo0oO eyd3OXAZgV() {
        return this.swipeableState.OooO0oo();
    }
}
