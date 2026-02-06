package androidx.compose.foundation.text;

import androidx.compose.ui.layout.BsUTWEAMAI;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000oo0.C1385OooOOOo;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o00O0O.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OyIbF7L6XB implements BsUTWEAMAI {
    private final int cursorOffset;
    private final C0300OooO0o0 scrollerPosition;
    private final Function0<OooO> textLayoutResultProvider;
    private final C1385OooOOOo transformedText;

    public OyIbF7L6XB(C0300OooO0o0 oooO0o0, int i, C1385OooOOOo oooOOOo, Function0 function0) {
        C8255OooO0o0.OooOOO0(oooO0o0, "scrollerPosition");
        this.scrollerPosition = oooO0o0;
        this.cursorOffset = i;
        this.transformedText = oooOOOo;
        this.textLayoutResultProvider = function0;
    }

    public final OooOOO HISPj7KHQ7(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
        C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(oooOO0o.BsUTWEAMAI(C1483HISPj7KHQ7.SJowARcXwM(j)) < C1483HISPj7KHQ7.OyIbF7L6XB(j) ? j : C1483HISPj7KHQ7.Wja3o2vx62(j, 0, Integer.MAX_VALUE, 0, 0, 13));
        int min = Math.min(cWbN6pumKk.OooOoOO(), C1483HISPj7KHQ7.OyIbF7L6XB(j));
        return oooOOOo.OooOooo(min, cWbN6pumKk.OooO0oO(), HISPj7KHQ7.BsUTWEAMAI(), new HorizontalScrollLayoutModifier$measure$1(oooOOOo, this, cWbN6pumKk, min));
    }

    public final Function0 OooO0O0() {
        return this.textLayoutResultProvider;
    }

    public final C1385OooOOOo OooO0Oo() {
        return this.transformedText;
    }

    public final int R7N8DF4OVS() {
        return this.cursorOffset;
    }

    public final C0300OooO0o0 SJowARcXwM() {
        return this.scrollerPosition;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OyIbF7L6XB)) {
            return false;
        }
        OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) obj;
        return C8255OooO0o0.OooO0o(this.scrollerPosition, oyIbF7L6XB.scrollerPosition) && this.cursorOffset == oyIbF7L6XB.cursorOffset && C8255OooO0o0.OooO0o(this.transformedText, oyIbF7L6XB.transformedText) && C8255OooO0o0.OooO0o(this.textLayoutResultProvider, oyIbF7L6XB.textLayoutResultProvider);
    }

    public final int hashCode() {
        int Wja3o2vx62 = C0810OooO0o.Wja3o2vx62(this.cursorOffset, this.scrollerPosition.hashCode() * 31, 31);
        return this.textLayoutResultProvider.hashCode() + ((this.transformedText.hashCode() + Wja3o2vx62) * 31);
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.scrollerPosition + ", cursorOffset=" + this.cursorOffset + ", transformedText=" + this.transformedText + ", textLayoutResultProvider=" + this.textLayoutResultProvider + ')';
    }
}
