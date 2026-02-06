package kotlin.coroutines;

import java.io.Serializable;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9871cWbN6pumKk;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class EmptyCoroutineContext implements C9869SJowARcXwM, Serializable {
    @NotNull
    public static final EmptyCoroutineContext INSTANCE = new EmptyCoroutineContext();
    private static final long serialVersionUID = 0;

    private EmptyCoroutineContext() {
    }

    private final Object readResolve() {
        return INSTANCE;
    }

    public <R> R fold(R r, @NotNull Function2<? super R, ? super C9868R7N8DF4OVS, ? extends R> function2) {
        C8255OooO0o0.OooOOO0(function2, "operation");
        return r;
    }

    @Nullable
    public <E extends C9868R7N8DF4OVS> E get(@NotNull C9871cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "key");
        return null;
    }

    public int hashCode() {
        return 0;
    }

    @NotNull
    public C9869SJowARcXwM minusKey(@NotNull C9871cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "key");
        return this;
    }

    @NotNull
    public C9869SJowARcXwM plus(@NotNull C9869SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "context");
        return sJowARcXwM;
    }

    @NotNull
    public String toString() {
        return "EmptyCoroutineContext";
    }
}
