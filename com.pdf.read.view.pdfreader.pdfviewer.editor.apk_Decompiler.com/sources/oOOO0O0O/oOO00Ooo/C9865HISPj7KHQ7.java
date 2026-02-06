package oOOO0O0O.oOo00OoO;

import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oOo00OoO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C9865HISPj7KHQ7 implements C9868R7N8DF4OVS {
    @NotNull
    private final C9871cWbN6pumKk key;

    public C9865HISPj7KHQ7(C9871cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "key");
        this.key = cwbn6pumkk;
    }

    public <R> R fold(R r, @NotNull Function2<? super R, ? super C9868R7N8DF4OVS, ? extends R> function2) {
        return HISPj7KHQ7.OooOOO0(this, r, function2);
    }

    public C9868R7N8DF4OVS get(C9871cWbN6pumKk cwbn6pumkk) {
        return HISPj7KHQ7.OooOOO(this, cwbn6pumkk);
    }

    @NotNull
    public C9871cWbN6pumKk getKey() {
        return this.key;
    }

    public C9869SJowARcXwM minusKey(C9871cWbN6pumKk cwbn6pumkk) {
        return HISPj7KHQ7.OooOo0O(this, cwbn6pumkk);
    }

    @NotNull
    public C9869SJowARcXwM plus(@NotNull C9869SJowARcXwM sJowARcXwM) {
        return HISPj7KHQ7.OooOo0o(sJowARcXwM, this);
    }
}
