package oOOO0O0O.o0000OOo;

import androidx.compose.ui.node.BsUTWEAMAI;
import androidx.compose.ui.node.LayoutNode$LayoutState;
import androidx.compose.ui.node.Wja3o2vx62;
import com.ironsource.d9;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000OOo.OooOO0o  reason: case insensitive filesystem */
public final class C1202OooOO0o {
    private final List<BsUTWEAMAI> postponedMeasureRequests;
    private final Wja3o2vx62 relayoutNodes;
    private final BsUTWEAMAI root;

    public C1202OooOO0o(BsUTWEAMAI bsUTWEAMAI, Wja3o2vx62 wja3o2vx62, ArrayList arrayList) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "root");
        this.root = bsUTWEAMAI;
        this.relayoutNodes = wja3o2vx62;
        this.postponedMeasureRequests = arrayList;
    }

    public static final void DxDJysLV5r(C1202OooOO0o oooOO0o, StringBuilder sb, BsUTWEAMAI bsUTWEAMAI, int i) {
        oooOO0o.getClass();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(bsUTWEAMAI);
        sb2.append(d9.i.d + bsUTWEAMAI.OooOooo() + ']');
        if (!bsUTWEAMAI.OooooOO()) {
            sb2.append("[!isPlaced]");
        }
        sb2.append("[measuredByParent=" + bsUTWEAMAI.Oooo0() + ']');
        if (!oooOO0o.Wja3o2vx62(bsUTWEAMAI)) {
            sb2.append("[INCONSISTENT]");
        }
        String sb3 = sb2.toString();
        C8255OooO0o0.OooOO0o(sb3, "with(StringBuilder()) {\n…     toString()\n        }");
        if (sb3.length() > 0) {
            for (int i2 = 0; i2 < i; i2++) {
                sb.append("..");
            }
            sb.append(sb3);
            sb.append(10);
            i++;
        }
        List OooOOoo = bsUTWEAMAI.OooOOoo();
        int size = OooOOoo.size();
        for (int i3 = 0; i3 < size; i3++) {
            DxDJysLV5r(oooOO0o, sb, (BsUTWEAMAI) OooOOoo.get(i3), i);
        }
    }

    public final void HISPj7KHQ7() {
        if (!eyd3OXAZgV(this.root)) {
            StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O("Tree state:\n");
            DxDJysLV5r(this, OooOO0O, this.root, 0);
            String sb = OooOO0O.toString();
            C8255OooO0o0.OooOO0o(sb, "stringBuilder.toString()");
            System.out.println(sb);
            throw new IllegalStateException("Inconsistency found!");
        }
    }

    public final boolean Wja3o2vx62(BsUTWEAMAI bsUTWEAMAI) {
        BsUTWEAMAI Oooo = bsUTWEAMAI.Oooo();
        if (!bsUTWEAMAI.OooooOO() && (bsUTWEAMAI.OoooO00() == Integer.MAX_VALUE || Oooo == null || !Oooo.OooooOO())) {
            return true;
        }
        if (bsUTWEAMAI.Oooo000() && this.postponedMeasureRequests.contains(bsUTWEAMAI)) {
            return true;
        }
        LayoutNode$LayoutState OooOooo = Oooo != null ? Oooo.OooOooo() : null;
        if (bsUTWEAMAI.Oooo000()) {
            if (!this.relayoutNodes.Wja3o2vx62(bsUTWEAMAI)) {
                return (Oooo != null && Oooo.Oooo000()) || OooOooo == LayoutNode$LayoutState.Measuring;
            }
            return true;
        } else if (!bsUTWEAMAI.OooOooO() || this.relayoutNodes.Wja3o2vx62(bsUTWEAMAI)) {
            return true;
        } else {
            if (Oooo == null || !Oooo.Oooo000()) {
                return (Oooo != null && Oooo.OooOooO()) || OooOooo == LayoutNode$LayoutState.Measuring || OooOooo == LayoutNode$LayoutState.LayingOut;
            }
            return true;
        }
    }

    public final boolean eyd3OXAZgV(BsUTWEAMAI bsUTWEAMAI) {
        if (!Wja3o2vx62(bsUTWEAMAI)) {
            return false;
        }
        List OooOOoo = bsUTWEAMAI.OooOOoo();
        int size = OooOOoo.size();
        for (int i = 0; i < size; i++) {
            if (!eyd3OXAZgV((BsUTWEAMAI) OooOOoo.get(i))) {
                return false;
            }
        }
        return true;
    }
}
