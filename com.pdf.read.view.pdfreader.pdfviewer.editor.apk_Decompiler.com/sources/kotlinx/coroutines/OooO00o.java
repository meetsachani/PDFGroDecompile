package kotlinx.coroutines;

import oOOO0O0O.oO0oOoO0.o000000O;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

public final class OooO00o extends eyd3OXAZgV {
    public static final OooO00o o0000OO0 = new eyd3OXAZgV();

    public final void dispatch(C9869SJowARcXwM sJowARcXwM, Runnable runnable) {
        o000000O o000000o = (o000000O) sJowARcXwM.get(o000000O.o0000OO);
        if (o000000o != null) {
            o000000o.o0000OO0 = true;
            return;
        }
        throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
    }

    public final eyd3OXAZgV limitedParallelism(int i) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
