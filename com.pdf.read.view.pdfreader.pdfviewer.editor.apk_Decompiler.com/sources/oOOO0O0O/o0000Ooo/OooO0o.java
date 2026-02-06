package oOOO0O0O.o0000OOo;

import androidx.compose.ui.node.BsUTWEAMAI;
import androidx.compose.ui.node.R7N8DF4OVS;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000OO.HISPj7KHQ7;
import oOOO0O0O.o0000OO.OooO00o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class OooO0o {
    private final Map<HISPj7KHQ7, Integer> alignmentLines = new HashMap();
    private boolean dirty = true;
    private final BsUTWEAMAI layoutNode;
    private boolean previousUsedDuringParentLayout;
    private BsUTWEAMAI queryOwner;
    private boolean usedByModifierLayout;
    private boolean usedByModifierMeasurement;
    private boolean usedDuringParentLayout;
    private boolean usedDuringParentMeasurement;

    public OooO0o(BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "layoutNode");
        this.layoutNode = bsUTWEAMAI;
    }

    public static final void OooO0O0(OooO0o oooO0o, HISPj7KHQ7 hISPj7KHQ7, int i, R7N8DF4OVS r7n8df4ovs) {
        float f = (float) i;
        long BsUTWEAMAI = Wja3o2vx62.BsUTWEAMAI(f, f);
        while (true) {
            BsUTWEAMAI = r7n8df4ovs.o0000OoO(BsUTWEAMAI);
            r7n8df4ovs = r7n8df4ovs.o000000O();
            C8255OooO0o0.OooOO0(r7n8df4ovs);
            if (r7n8df4ovs.equals(oooO0o.layoutNode.OooOoO0())) {
                break;
            } else if (r7n8df4ovs.o0OOO0o().DxDJysLV5r().containsKey(hISPj7KHQ7)) {
                float OooO00o = (float) r7n8df4ovs.OooO00o(hISPj7KHQ7);
                BsUTWEAMAI = Wja3o2vx62.BsUTWEAMAI(OooO00o, OooO00o);
            }
        }
        int OoooOO0 = hISPj7KHQ7 instanceof OooO00o ? C8275HISPj7KHQ7.OoooOO0(eyd3OXAZgV.cWbN6pumKk(BsUTWEAMAI)) : C8275HISPj7KHQ7.OoooOO0(eyd3OXAZgV.R7N8DF4OVS(BsUTWEAMAI));
        Map<HISPj7KHQ7, Integer> map = oooO0o.alignmentLines;
        if (map.containsKey(hISPj7KHQ7)) {
            int intValue = ((Number) kotlin.collections.HISPj7KHQ7.R7N8DF4OVS(hISPj7KHQ7, oooO0o.alignmentLines)).intValue();
            int i2 = androidx.compose.ui.layout.HISPj7KHQ7.HISPj7KHQ7;
            C8255OooO0o0.OooOOO0(hISPj7KHQ7, "<this>");
            OoooOO0 = ((Number) hISPj7KHQ7.HISPj7KHQ7().invoke(Integer.valueOf(intValue), Integer.valueOf(OoooOO0))).intValue();
        }
        map.put(hISPj7KHQ7, Integer.valueOf(OoooOO0));
    }

    public final boolean BsUTWEAMAI() {
        OooO0OO();
        return this.queryOwner != null;
    }

    public final boolean DxDJysLV5r() {
        return this.usedDuringParentMeasurement || this.previousUsedDuringParentLayout || this.usedByModifierMeasurement || this.usedByModifierLayout;
    }

    public final boolean HISPj7KHQ7() {
        return this.dirty;
    }

    public final void OooO(boolean z) {
        this.usedDuringParentLayout = z;
    }

    public final void OooO00o() {
        this.alignmentLines.clear();
        oOOO0O0O.o0ooOO0.BsUTWEAMAI o000oOoO = this.layoutNode.o000oOoO();
        int OooO0Oo = o000oOoO.OooO0Oo();
        if (OooO0Oo > 0) {
            Object[] OooO0OO = o000oOoO.OooO0OO();
            int i = 0;
            do {
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) OooO0OO[i];
                if (bsUTWEAMAI.OooooOO()) {
                    if (bsUTWEAMAI.OooOOo0().dirty) {
                        bsUTWEAMAI.OooooOo();
                    }
                    for (Map.Entry next : bsUTWEAMAI.OooOOo0().alignmentLines.entrySet()) {
                        OooO0O0(this, (HISPj7KHQ7) next.getKey(), ((Number) next.getValue()).intValue(), bsUTWEAMAI.OooOoO0());
                    }
                    R7N8DF4OVS o000000O = bsUTWEAMAI.OooOoO0().o000000O();
                    C8255OooO0o0.OooOO0(o000000O);
                    while (!o000000O.equals(this.layoutNode.OooOoO0())) {
                        for (HISPj7KHQ7 hISPj7KHQ7 : o000000O.o0OOO0o().DxDJysLV5r().keySet()) {
                            OooO0O0(this, hISPj7KHQ7, o000000O.OooO00o(hISPj7KHQ7), o000000O);
                        }
                        o000000O = o000000O.o000000O();
                        C8255OooO0o0.OooOO0(o000000O);
                    }
                }
                i++;
            } while (i < OooO0Oo);
        }
        this.alignmentLines.putAll(this.layoutNode.OooOoO0().o0OOO0o().DxDJysLV5r());
        this.dirty = false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0049, code lost:
        r0 = r0.OooOOo0();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0OO() {
        /*
            r2 = this;
            boolean r0 = r2.DxDJysLV5r()
            if (r0 == 0) goto L_0x0009
            androidx.compose.ui.node.BsUTWEAMAI r0 = r2.layoutNode
            goto L_0x0053
        L_0x0009:
            androidx.compose.ui.node.BsUTWEAMAI r0 = r2.layoutNode
            androidx.compose.ui.node.BsUTWEAMAI r0 = r0.Oooo()
            if (r0 != 0) goto L_0x0012
            return
        L_0x0012:
            oOOO0O0O.o0000OOo.OooO0o r0 = r0.OooOOo0()
            androidx.compose.ui.node.BsUTWEAMAI r0 = r0.queryOwner
            if (r0 == 0) goto L_0x0025
            oOOO0O0O.o0000OOo.OooO0o r1 = r0.OooOOo0()
            boolean r1 = r1.DxDJysLV5r()
            if (r1 == 0) goto L_0x0025
            goto L_0x0053
        L_0x0025:
            androidx.compose.ui.node.BsUTWEAMAI r0 = r2.queryOwner
            if (r0 == 0) goto L_0x0055
            oOOO0O0O.o0000OOo.OooO0o r1 = r0.OooOOo0()
            boolean r1 = r1.DxDJysLV5r()
            if (r1 == 0) goto L_0x0034
            goto L_0x0055
        L_0x0034:
            androidx.compose.ui.node.BsUTWEAMAI r1 = r0.Oooo()
            if (r1 == 0) goto L_0x0043
            oOOO0O0O.o0000OOo.OooO0o r1 = r1.OooOOo0()
            if (r1 == 0) goto L_0x0043
            r1.OooO0OO()
        L_0x0043:
            androidx.compose.ui.node.BsUTWEAMAI r0 = r0.Oooo()
            if (r0 == 0) goto L_0x0052
            oOOO0O0O.o0000OOo.OooO0o r0 = r0.OooOOo0()
            if (r0 == 0) goto L_0x0052
            androidx.compose.ui.node.BsUTWEAMAI r0 = r0.queryOwner
            goto L_0x0053
        L_0x0052:
            r0 = 0
        L_0x0053:
            r2.queryOwner = r0
        L_0x0055:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0000OOo.OooO0o.OooO0OO():void");
    }

    public final void OooO0Oo() {
        this.dirty = true;
        this.usedDuringParentMeasurement = false;
        this.previousUsedDuringParentLayout = false;
        this.usedDuringParentLayout = false;
        this.usedByModifierMeasurement = false;
        this.usedByModifierLayout = false;
        this.queryOwner = null;
    }

    public final void OooO0o(boolean z) {
        this.previousUsedDuringParentLayout = z;
    }

    public final void OooO0o0() {
        this.dirty = true;
    }

    public final void OooO0oO(boolean z) {
        this.usedByModifierLayout = z;
    }

    public final void OooO0oo(boolean z) {
        this.usedByModifierMeasurement = z;
    }

    public final void OooOO0(boolean z) {
        this.usedDuringParentMeasurement = z;
    }

    public final boolean OyIbF7L6XB() {
        return this.usedDuringParentMeasurement;
    }

    public final boolean R7N8DF4OVS() {
        return this.usedByModifierLayout;
    }

    public final boolean SJowARcXwM() {
        return this.usedDuringParentLayout;
    }

    public final Map Wja3o2vx62() {
        return this.alignmentLines;
    }

    public final boolean cWbN6pumKk() {
        return this.usedByModifierMeasurement;
    }

    public final boolean eyd3OXAZgV() {
        return this.previousUsedDuringParentLayout;
    }
}
