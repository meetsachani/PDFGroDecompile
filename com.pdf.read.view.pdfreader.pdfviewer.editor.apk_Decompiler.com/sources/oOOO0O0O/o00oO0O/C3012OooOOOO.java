package oOOO0O0O.o00oO0o;

import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oO0o.OooOOOO  reason: case insensitive filesystem */
public final class C3012OooOOOO implements C3065o00000o0 {
    private final Function1<C3007OooOO0, Object> compute;

    public C3012OooOOOO(Function1 function1) {
        this.compute = function1;
    }

    public final Object HISPj7KHQ7(C3041OoooO0O ooooO0O) {
        return this.compute.invoke(ooooO0O);
    }

    public final Function1 Wja3o2vx62() {
        return this.compute;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3012OooOOOO) && C8255OooO0o0.OooO0o(this.compute, ((C3012OooOOOO) obj).compute);
    }

    public final int hashCode() {
        return this.compute.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + this.compute + ')';
    }
}
