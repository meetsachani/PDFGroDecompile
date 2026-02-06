package androidx.compose.ui.graphics;

import androidx.compose.ui.layout.BsUTWEAMAI;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00000Oo.OooOOOO;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 extends C1239Oooo implements BsUTWEAMAI {
    /* access modifiers changed from: private */
    public final Function1<OooOOOO, Unit> layerBlock;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HISPj7KHQ7(Function1 function1, Function1 function12) {
        super(function12);
        C8255OooO0o0.OooOOO0(function1, "layerBlock");
        C8255OooO0o0.OooOOO0(function12, "inspectorInfo");
        this.layerBlock = function1;
    }

    public final OooOOO HISPj7KHQ7(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
        C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(j);
        return oooOOOo.OooOooo(cWbN6pumKk.OooOoOO(), cWbN6pumKk.OooO0oO(), kotlin.collections.HISPj7KHQ7.BsUTWEAMAI(), new BlockGraphicsLayerModifier$measure$1(cWbN6pumKk, this));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof HISPj7KHQ7)) {
            return false;
        }
        return C8255OooO0o0.OooO0o(this.layerBlock, ((HISPj7KHQ7) obj).layerBlock);
    }

    public final int hashCode() {
        return this.layerBlock.hashCode();
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.layerBlock + ')';
    }
}
