package oOOO0O0O.o0000OO;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.o0000OO.OooOo0O  reason: case insensitive filesystem */
public final class C1184OooOo0O extends C1239Oooo implements C1183OooOo0 {
    private final Function1<C1488OyIbF7L6XB, Unit> onSizeChanged;
    private long previousSize = C9591OooOO0o.eyd3OXAZgV(Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1184OooOo0O(Function1 function1, Function1 function12) {
        super(function12);
        C8255OooO0o0.OooOOO0(function1, "onSizeChanged");
        C8255OooO0o0.OooOOO0(function12, "inspectorInfo");
        this.onSizeChanged = function1;
    }

    public final void OooO0OO(long j) {
        if (!C1488OyIbF7L6XB.Wja3o2vx62(this.previousSize, j)) {
            this.onSizeChanged.invoke(new C1488OyIbF7L6XB(j));
            this.previousSize = j;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1184OooOo0O)) {
            return false;
        }
        return C8255OooO0o0.OooO0o(this.onSizeChanged, ((C1184OooOo0O) obj).onSizeChanged);
    }

    public final int hashCode() {
        return this.onSizeChanged.hashCode();
    }
}
