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

/* renamed from: androidx.compose.foundation.text.OooO0oo  reason: case insensitive filesystem */
public final class C0302OooO0oo implements BsUTWEAMAI {
    private final int cursorOffset;
    private final C0300OooO0o0 scrollerPosition;
    private final Function0<OooO> textLayoutResultProvider;
    private final C1385OooOOOo transformedText;

    public C0302OooO0oo(C0300OooO0o0 oooO0o0, int i, C1385OooOOOo oooOOOo, Function0 function0) {
        C8255OooO0o0.OooOOO0(oooO0o0, "scrollerPosition");
        this.scrollerPosition = oooO0o0;
        this.cursorOffset = i;
        this.transformedText = oooOOOo;
        this.textLayoutResultProvider = function0;
    }

    public final OooOOO HISPj7KHQ7(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
        C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(C1483HISPj7KHQ7.Wja3o2vx62(j, 0, 0, 0, Integer.MAX_VALUE, 7));
        int min = Math.min(cWbN6pumKk.OooO0oO(), C1483HISPj7KHQ7.SJowARcXwM(j));
        return oooOOOo.OooOooo(cWbN6pumKk.OooOoOO(), min, HISPj7KHQ7.BsUTWEAMAI(), new VerticalScrollLayoutModifier$measure$1(oooOOOo, this, cWbN6pumKk, min));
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
        if (!(obj instanceof C0302OooO0oo)) {
            return false;
        }
        C0302OooO0oo oooO0oo = (C0302OooO0oo) obj;
        return C8255OooO0o0.OooO0o(this.scrollerPosition, oooO0oo.scrollerPosition) && this.cursorOffset == oooO0oo.cursorOffset && C8255OooO0o0.OooO0o(this.transformedText, oooO0oo.transformedText) && C8255OooO0o0.OooO0o(this.textLayoutResultProvider, oooO0oo.textLayoutResultProvider);
    }

    public final int hashCode() {
        int Wja3o2vx62 = C0810OooO0o.Wja3o2vx62(this.cursorOffset, this.scrollerPosition.hashCode() * 31, 31);
        return this.textLayoutResultProvider.hashCode() + ((this.transformedText.hashCode() + Wja3o2vx62) * 31);
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.scrollerPosition + ", cursorOffset=" + this.cursorOffset + ", transformedText=" + this.transformedText + ", textLayoutResultProvider=" + this.textLayoutResultProvider + ')';
    }
}
