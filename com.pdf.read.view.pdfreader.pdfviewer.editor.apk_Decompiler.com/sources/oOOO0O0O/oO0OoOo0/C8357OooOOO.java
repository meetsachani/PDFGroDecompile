package oOOO0O0O.oO0oOoO0;

import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0oOoO0.OooOOO  reason: case insensitive filesystem */
public final class C8357OooOOO {
    public final Object HISPj7KHQ7;
    public final Function1 Wja3o2vx62;

    public C8357OooOOO(Function1 function1, Object obj) {
        this.HISPj7KHQ7 = obj;
        this.Wja3o2vx62 = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8357OooOOO)) {
            return false;
        }
        C8357OooOOO oooOOO = (C8357OooOOO) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, oooOOO.HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.Wja3o2vx62, oooOOO.Wja3o2vx62);
    }

    public final int hashCode() {
        Object obj = this.HISPj7KHQ7;
        return this.Wja3o2vx62.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "CompletedWithCancellation(result=" + this.HISPj7KHQ7 + ", onCancellation=" + this.Wja3o2vx62 + ')';
    }
}
