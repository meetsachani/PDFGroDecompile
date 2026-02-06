package androidx.compose.ui;

import com.ironsource.d9;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 implements OooO0O0 {
    private final OooO0O0 inner;
    private final OooO0O0 outer;

    public HISPj7KHQ7(OooO0O0 oooO0O0, OooO0O0 oooO0O02) {
        C8255OooO0o0.OooOOO0(oooO0O0, "outer");
        C8255OooO0o0.OooOOO0(oooO0O02, "inner");
        this.outer = oooO0O0;
        this.inner = oooO0O02;
    }

    public final boolean DxDJysLV5r(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "predicate");
        return this.outer.DxDJysLV5r(function1) && this.inner.DxDJysLV5r(function1);
    }

    public final Object OooO00o(Object obj, Function2 function2) {
        return this.outer.OooO00o(this.inner.OooO00o(obj, function2), function2);
    }

    public final Object Wja3o2vx62(Object obj, Function2 function2) {
        C8255OooO0o0.OooOOO0(function2, "operation");
        return this.inner.Wja3o2vx62(this.outer.Wja3o2vx62(obj, function2), function2);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof HISPj7KHQ7) {
            HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
            return C8255OooO0o0.OooO0o(this.outer, hISPj7KHQ7.outer) && C8255OooO0o0.OooO0o(this.inner, hISPj7KHQ7.inner);
        }
    }

    public final int hashCode() {
        return (this.inner.hashCode() * 31) + this.outer.hashCode();
    }

    public final String toString() {
        return OooOOO0.OooO0OO(new StringBuilder(d9.i.d), (String) Wja3o2vx62("", CombinedModifier$toString$1.INSTANCE), ']');
    }
}
