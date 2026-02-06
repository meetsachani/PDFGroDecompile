package androidx.compose.ui.platform;

import android.view.Choreographer;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0000Oo0.C1231OooOo0o;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00oO0o.Oooo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oOo00OoO.C9864DxDJysLV5r;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9871cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class SJowARcXwM implements Oooo0 {
    private final Choreographer choreographer;

    public SJowARcXwM(Choreographer choreographer2) {
        this.choreographer = choreographer2;
    }

    public final Choreographer HISPj7KHQ7() {
        return this.choreographer;
    }

    public final Object fold(Object obj, Function2 function2) {
        return HISPj7KHQ7.OooOOO0(this, obj, function2);
    }

    public final C9868R7N8DF4OVS get(C9871cWbN6pumKk cwbn6pumkk) {
        return HISPj7KHQ7.OooOOO(this, cwbn6pumkk);
    }

    public final C9869SJowARcXwM minusKey(C9871cWbN6pumKk cwbn6pumkk) {
        return HISPj7KHQ7.OooOo0O(this, cwbn6pumkk);
    }

    public final Object o0Oo0oo(Function1 function1, C9872eyd3OXAZgV eyd3oxazgv) {
        C9868R7N8DF4OVS r7n8df4ovs = eyd3oxazgv.getContext().get(C9864DxDJysLV5r.o0000OO0);
        cWbN6pumKk cwbn6pumkk = r7n8df4ovs instanceof cWbN6pumKk ? (cWbN6pumKk) r7n8df4ovs : null;
        C8347OooO0O0 oooO0O0 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
        oooO0O0.OooOO0();
        C1231OooOo0o oooOo0o = new C1231OooOo0o(oooO0O0, this, function1);
        if (cwbn6pumkk == null || !C8255OooO0o0.OooO0o(cwbn6pumkk.o000000(), this.choreographer)) {
            this.choreographer.postFrameCallback(oooOo0o);
            oooO0O0.cWbN6pumKk(new AndroidUiFrameClock$withFrameNanos$2$2(this, oooOo0o));
        } else {
            cwbn6pumkk.o0000O0(oooOo0o);
            oooO0O0.cWbN6pumKk(new AndroidUiFrameClock$withFrameNanos$2$1(cwbn6pumkk, oooOo0o));
        }
        Object OooO = oooO0O0.OooO();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return OooO;
    }

    public final C9869SJowARcXwM plus(C9869SJowARcXwM sJowARcXwM) {
        return HISPj7KHQ7.OooOo0o(sJowARcXwM, this);
    }
}
