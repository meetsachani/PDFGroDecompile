package oOOO0O0O.Ooooo00;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo00.OooOOo  reason: case insensitive filesystem */
public final class C0850OooOOo {
    private C0842OooO0oo easing;
    private final Object value;

    public C0850OooOOo(Float f) {
        C0842OooO0oo Wja3o2vx62 = C0843OooOO0.Wja3o2vx62();
        C8255OooO0o0.OooOOO0(Wja3o2vx62, "easing");
        this.value = f;
        this.easing = Wja3o2vx62;
    }

    public final void HISPj7KHQ7(C0837OooO0OO oooO0OO) {
        C8255OooO0o0.OooOOO0(oooO0OO, "<set-?>");
        this.easing = oooO0OO;
    }

    public final Pair Wja3o2vx62(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "convertToVector");
        return new Pair(function1.invoke(this.value), this.easing);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0850OooOOo) {
            C0850OooOOo oooOOo = (C0850OooOOo) obj;
            return C8255OooO0o0.OooO0o(oooOOo.value, this.value) && C8255OooO0o0.OooO0o(oooOOo.easing, this.easing);
        }
    }

    public final int hashCode() {
        Object obj = this.value;
        return this.easing.hashCode() + ((obj != null ? obj.hashCode() : 0) * 31);
    }
}
