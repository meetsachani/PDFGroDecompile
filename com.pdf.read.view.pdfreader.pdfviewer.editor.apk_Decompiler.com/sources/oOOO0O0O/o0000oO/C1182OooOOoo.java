package oOOO0O0O.o0000OO;

import com.ironsource.e9;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000OO.OooOOoo  reason: case insensitive filesystem */
public final class C1182OooOOoo extends C1239Oooo implements C1180OooOOo {
    private final Function1<C1174OooO0Oo, Unit> callback;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1182OooOOoo(Function1 function1, Function1 function12) {
        super(function12);
        C8255OooO0o0.OooOOO0(function1, "callback");
        C8255OooO0o0.OooOOO0(function12, "inspectorInfo");
        this.callback = function1;
    }

    public final void OooOoOO(C1174OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, e9.f);
        this.callback.invoke(oooO0Oo);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1182OooOOoo)) {
            return false;
        }
        return C8255OooO0o0.OooO0o(this.callback, ((C1182OooOOoo) obj).callback);
    }

    public final int hashCode() {
        return this.callback.hashCode();
    }
}
