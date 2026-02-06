package oOOO0O0O.oO0oo00O;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.o0OOO0o;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9871cWbN6pumKk;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oo00O.OooOOo  reason: case insensitive filesystem */
public final class C8570OooOOo implements o0OOO0o {
    @NotNull
    private final C9871cWbN6pumKk key;
    @NotNull
    private final ThreadLocal<Object> threadLocal;
    private final Object value;

    public C8570OooOOo(Object obj, ThreadLocal threadLocal2) {
        this.value = obj;
        this.threadLocal = threadLocal2;
        this.key = new C8572OooOOoo(threadLocal2);
    }

    public final Object OooOOO(C9869SJowARcXwM sJowARcXwM) {
        Object obj = this.threadLocal.get();
        this.threadLocal.set(this.value);
        return obj;
    }

    public final void Oooo0o0(Object obj) {
        this.threadLocal.set(obj);
    }

    public final Object fold(Object obj, Function2 function2) {
        return HISPj7KHQ7.OooOOO0(this, obj, function2);
    }

    public final C9868R7N8DF4OVS get(C9871cWbN6pumKk cwbn6pumkk) {
        if (C8255OooO0o0.OooO0o(this.key, cwbn6pumkk)) {
            return this;
        }
        return null;
    }

    public final C9871cWbN6pumKk getKey() {
        return this.key;
    }

    public final C9869SJowARcXwM minusKey(C9871cWbN6pumKk cwbn6pumkk) {
        return C8255OooO0o0.OooO0o(this.key, cwbn6pumkk) ? EmptyCoroutineContext.INSTANCE : this;
    }

    public final C9869SJowARcXwM plus(C9869SJowARcXwM sJowARcXwM) {
        return HISPj7KHQ7.OooOo0o(sJowARcXwM, this);
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.value + ", threadLocal = " + this.threadLocal + ')';
    }
}
