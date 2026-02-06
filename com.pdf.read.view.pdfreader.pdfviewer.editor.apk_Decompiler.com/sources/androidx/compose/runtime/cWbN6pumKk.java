package androidx.compose.runtime;

import android.view.Choreographer;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.C1231OooOo0o;
import oOOO0O0O.o00oO0o.Oooo0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9871cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class cWbN6pumKk implements Oooo0 {
    /* access modifiers changed from: private */
    public static final Choreographer choreographer = ((Choreographer) HISPj7KHQ7.OyIbF7L6XB(C8562OooO0oo.HISPj7KHQ7.OooO0O0(), new DefaultChoreographerFrameClock$choreographer$1((C9872eyd3OXAZgV<? super DefaultChoreographerFrameClock$choreographer$1>) null)));
    public static final cWbN6pumKk o0000OO0 = new Object();

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.compose.runtime.cWbN6pumKk, java.lang.Object] */
    static {
        int i = C8374OooOooO.HISPj7KHQ7;
    }

    public final Object fold(Object obj, Function2 function2) {
        return oOOO0O0O.o00O00O.HISPj7KHQ7.OooOOO0(this, obj, function2);
    }

    public final C9868R7N8DF4OVS get(C9871cWbN6pumKk cwbn6pumkk) {
        return oOOO0O0O.o00O00O.HISPj7KHQ7.OooOOO(this, cwbn6pumkk);
    }

    public final C9869SJowARcXwM minusKey(C9871cWbN6pumKk cwbn6pumkk) {
        return oOOO0O0O.o00O00O.HISPj7KHQ7.OooOo0O(this, cwbn6pumkk);
    }

    public final Object o0Oo0oo(Function1 function1, C9872eyd3OXAZgV eyd3oxazgv) {
        C8347OooO0O0 oooO0O0 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
        oooO0O0.OooOO0();
        C1231OooOo0o oooOo0o = new C1231OooOo0o(function1, oooO0O0);
        choreographer.postFrameCallback(oooOo0o);
        oooO0O0.cWbN6pumKk(new DefaultChoreographerFrameClock$withFrameNanos$2$1(oooOo0o));
        Object OooO = oooO0O0.OooO();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return OooO;
    }

    public final C9869SJowARcXwM plus(C9869SJowARcXwM sJowARcXwM) {
        return oOOO0O0O.o00O00O.HISPj7KHQ7.OooOo0o(sJowARcXwM, this);
    }
}
