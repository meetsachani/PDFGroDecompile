package oOOO0O0O.o0000OO;

import androidx.compose.ui.layout.BsUTWEAMAI;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000OO.OooO0oO  reason: case insensitive filesystem */
public final class C1176OooO0oO extends C1239Oooo implements BsUTWEAMAI {
    private final Function3<C1179OooOOOo, C1178OooOO0o, C1483HISPj7KHQ7, OooOOO> measureBlock;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1176OooO0oO(Function1 function1, Function3 function3) {
        super(function1);
        C8255OooO0o0.OooOOO0(function3, "measureBlock");
        C8255OooO0o0.OooOOO0(function1, "inspectorInfo");
        this.measureBlock = function3;
    }

    public final OooOOO HISPj7KHQ7(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
        return this.measureBlock.invoke(oooOOOo, oooOO0o, new C1483HISPj7KHQ7(j));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C1176OooO0oO oooO0oO = obj instanceof C1176OooO0oO ? (C1176OooO0oO) obj : null;
        if (oooO0oO == null) {
            return false;
        }
        return C8255OooO0o0.OooO0o(this.measureBlock, oooO0oO.measureBlock);
    }

    public final int hashCode() {
        return this.measureBlock.hashCode();
    }

    public final String toString() {
        return "LayoutModifierImpl(measureBlock=" + this.measureBlock + ')';
    }
}
