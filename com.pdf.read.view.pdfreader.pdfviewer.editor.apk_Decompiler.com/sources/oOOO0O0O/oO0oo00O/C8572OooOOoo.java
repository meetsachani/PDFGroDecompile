package oOOO0O0O.oO0oo00O;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9871cWbN6pumKk;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oo00O.OooOOoo  reason: case insensitive filesystem */
public final class C8572OooOOoo implements C9871cWbN6pumKk {
    @NotNull
    private final ThreadLocal<?> threadLocal;

    public C8572OooOOoo(ThreadLocal threadLocal2) {
        this.threadLocal = threadLocal2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8572OooOOoo) && C8255OooO0o0.OooO0o(this.threadLocal, ((C8572OooOOoo) obj).threadLocal);
    }

    public final int hashCode() {
        return this.threadLocal.hashCode();
    }

    public final String toString() {
        return "ThreadLocalKey(threadLocal=" + this.threadLocal + ')';
    }
}
