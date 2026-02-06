package kotlinx.coroutines;

import kotlin.coroutines.EmptyCoroutineContext;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8360OooOOOo;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0oo00O.C8553HISPj7KHQ7;
import oOOO0O0O.oO0oo00O.C8556OooO0O0;
import oOOO0O0O.oO0oo00O.C8578SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9863BsUTWEAMAI;
import oOOO0O0O.oOo00OoO.C9864DxDJysLV5r;
import oOOO0O0O.oOo00OoO.C9865HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9870Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9871cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class eyd3OXAZgV extends C9865HISPj7KHQ7 implements C9863BsUTWEAMAI {
    @NotNull
    public static final C8360OooOOOo Key = new C9870Wja3o2vx62(C9864DxDJysLV5r.o0000OO0, CoroutineDispatcher$Key$1.INSTANCE);

    public eyd3OXAZgV() {
        super(C9864DxDJysLV5r.o0000OO0);
    }

    public abstract void dispatch(C9869SJowARcXwM sJowARcXwM, Runnable runnable);

    public void dispatchYield(@NotNull C9869SJowARcXwM sJowARcXwM, @NotNull Runnable runnable) {
        dispatch(sJowARcXwM, runnable);
    }

    @Nullable
    public <E extends C9868R7N8DF4OVS> E get(@NotNull C9871cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "key");
        if (cwbn6pumkk instanceof C9870Wja3o2vx62) {
            C9870Wja3o2vx62 wja3o2vx62 = (C9870Wja3o2vx62) cwbn6pumkk;
            if (!wja3o2vx62.HISPj7KHQ7(getKey())) {
                return null;
            }
            E Wja3o2vx62 = wja3o2vx62.Wja3o2vx62(this);
            if (Wja3o2vx62 instanceof C9868R7N8DF4OVS) {
                return Wja3o2vx62;
            }
            return null;
        } else if (C9864DxDJysLV5r.o0000OO0 == cwbn6pumkk) {
            return this;
        } else {
            return null;
        }
    }

    @NotNull
    public final <T> C9872eyd3OXAZgV<T> interceptContinuation(@NotNull C9872eyd3OXAZgV<? super T> eyd3oxazgv) {
        return new C8578SJowARcXwM(this, eyd3oxazgv);
    }

    public boolean isDispatchNeeded(C9869SJowARcXwM sJowARcXwM) {
        return !(this instanceof OooO00o);
    }

    @NotNull
    public eyd3OXAZgV limitedParallelism(int i) {
        C8553HISPj7KHQ7.HISPj7KHQ7(i);
        return new C8556OooO0O0(this, i);
    }

    @NotNull
    public C9869SJowARcXwM minusKey(@NotNull C9871cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "key");
        if (cwbn6pumkk instanceof C9870Wja3o2vx62) {
            C9870Wja3o2vx62 wja3o2vx62 = (C9870Wja3o2vx62) cwbn6pumkk;
            if (wja3o2vx62.HISPj7KHQ7(getKey()) && wja3o2vx62.Wja3o2vx62(this) != null) {
                return EmptyCoroutineContext.INSTANCE;
            }
        } else if (C9864DxDJysLV5r.o0000OO0 == cwbn6pumkk) {
            return EmptyCoroutineContext.INSTANCE;
        }
        return this;
    }

    @C8197BsUTWEAMAI
    @NotNull
    public final eyd3OXAZgV plus(@NotNull eyd3OXAZgV eyd3oxazgv) {
        return eyd3oxazgv;
    }

    public final void releaseInterceptedContinuation(@NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        C8255OooO0o0.OooOO0O(eyd3oxazgv, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((C8578SJowARcXwM) eyd3oxazgv).OooO0o();
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + '@' + C8368OooOo0o.OooOooo(this);
    }
}
