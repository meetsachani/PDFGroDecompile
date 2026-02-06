package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.BsUTWEAMAI;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.OooooOo.C0962OooOOOo;
import oOOO0O0O.OooooOo.C0988Oooo0oo;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000OOO.DxDJysLV5r;
import oOOO0O0O.o0000OOO.Wja3o2vx62;
import oOOO0O0O.o0000OOO.eyd3OXAZgV;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class OyIbF7L6XB extends C1239Oooo implements BsUTWEAMAI, Wja3o2vx62, eyd3OXAZgV {
    private final C3036Oooo0oO consumedInsets$delegate;
    private final C0988Oooo0oo insets;
    private final C3036Oooo0oO unconsumedInsets$delegate;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public OyIbF7L6XB(oOOO0O0O.OooooOo.C0988Oooo0oo r3) {
        /*
            r2 = this;
            boolean r0 = androidx.compose.ui.platform.C0348OooO0Oo.eyd3OXAZgV()
            if (r0 == 0) goto L_0x000c
            androidx.compose.foundation.layout.InsetsPaddingModifier$special$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.layout.InsetsPaddingModifier$special$$inlined$debugInspectorInfo$1
            r0.<init>(r3)
            goto L_0x0010
        L_0x000c:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.C0348OooO0Oo.HISPj7KHQ7()
        L_0x0010:
            java.lang.String r1 = "insets"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r1)
            java.lang.String r1 = "inspectorInfo"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            r2.<init>(r0)
            r2.insets = r3
            oOOO0O0O.o00oO0o.Oooo00o r0 = oOOO0O0O.o00oO0o.C3031Oooo00o.o0000Oo
            androidx.compose.runtime.ParcelableSnapshotMutableState r1 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r3, r0)
            r2.unconsumedInsets$delegate = r1
            androidx.compose.runtime.ParcelableSnapshotMutableState r3 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r3, r0)
            r2.consumedInsets$delegate = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.OyIbF7L6XB.<init>(oOOO0O0O.OooooOo.Oooo0oo):void");
    }

    public final OooOOO HISPj7KHQ7(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
        int Wja3o2vx62 = ((C0988Oooo0oo) this.unconsumedInsets$delegate.getValue()).Wja3o2vx62(oooOOOo, oooOOOo.getLayoutDirection());
        int DxDJysLV5r = ((C0988Oooo0oo) this.unconsumedInsets$delegate.getValue()).DxDJysLV5r(oooOOOo);
        int HISPj7KHQ7 = ((C0988Oooo0oo) this.unconsumedInsets$delegate.getValue()).HISPj7KHQ7(oooOOOo, oooOOOo.getLayoutDirection()) + Wja3o2vx62;
        int eyd3OXAZgV = ((C0988Oooo0oo) this.unconsumedInsets$delegate.getValue()).eyd3OXAZgV(oooOOOo) + DxDJysLV5r;
        C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(C8275HISPj7KHQ7.Oooo(-HISPj7KHQ7, -eyd3OXAZgV, j));
        return oooOOOo.OooOooo(C8275HISPj7KHQ7.OooOOo(cWbN6pumKk.OooOoOO() + HISPj7KHQ7, j), C8275HISPj7KHQ7.OooOOo0(cWbN6pumKk.OooO0oO() + eyd3OXAZgV, j), HISPj7KHQ7.BsUTWEAMAI(), new InsetsPaddingModifier$measure$1(cWbN6pumKk, Wja3o2vx62, DxDJysLV5r));
    }

    public final void OoooOO0(DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "scope");
        C0988Oooo0oo oooo0oo = (C0988Oooo0oo) dxDJysLV5r.R7N8DF4OVS(OooOOO.HISPj7KHQ7());
        C0988Oooo0oo oooo0oo2 = this.insets;
        C8255OooO0o0.OooOOO0(oooo0oo2, "<this>");
        C8255OooO0o0.OooOOO0(oooo0oo, "insets");
        this.unconsumedInsets$delegate.setValue(new C0962OooOOOo(oooo0oo2, oooo0oo));
        this.consumedInsets$delegate.setValue(C6887OooO0oo.OoooOo0(oooo0oo, this.insets));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OyIbF7L6XB)) {
            return false;
        }
        return C8255OooO0o0.OooO0o(((OyIbF7L6XB) obj).insets, this.insets);
    }

    public final oOOO0O0O.o0000OOO.BsUTWEAMAI getKey() {
        return OooOOO.HISPj7KHQ7();
    }

    public final Object getValue() {
        return (C0988Oooo0oo) this.consumedInsets$delegate.getValue();
    }

    public final int hashCode() {
        return this.insets.hashCode();
    }
}
