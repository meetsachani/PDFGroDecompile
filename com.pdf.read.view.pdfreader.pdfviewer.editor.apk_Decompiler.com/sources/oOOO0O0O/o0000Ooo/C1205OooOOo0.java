package oOOO0O0O.o0000OOo;

import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000OOo.OooOOo0  reason: case insensitive filesystem */
public final class C1205OooOOo0 {
    private final BsUTWEAMAI layoutNodes = new BsUTWEAMAI(new androidx.compose.ui.node.BsUTWEAMAI[16]);

    public static void Wja3o2vx62(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI) {
        bsUTWEAMAI.OooOOO();
        int i = 0;
        bsUTWEAMAI.o00000O(false);
        BsUTWEAMAI o000oOoO = bsUTWEAMAI.o000oOoO();
        int OooO0Oo = o000oOoO.OooO0Oo();
        if (OooO0Oo > 0) {
            Object[] OooO0OO = o000oOoO.OooO0OO();
            do {
                Wja3o2vx62((androidx.compose.ui.node.BsUTWEAMAI) OooO0OO[i]);
                i++;
            } while (i < OooO0Oo);
        }
    }

    public final void DxDJysLV5r(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "rootNode");
        this.layoutNodes.SJowARcXwM();
        this.layoutNodes.Wja3o2vx62(bsUTWEAMAI);
        bsUTWEAMAI.o00000O(true);
    }

    public final void HISPj7KHQ7() {
        this.layoutNodes.OooOOo0(C1203OooOOOo.o0000OO);
        BsUTWEAMAI bsUTWEAMAI = this.layoutNodes;
        int OooO0Oo = bsUTWEAMAI.OooO0Oo();
        if (OooO0Oo > 0) {
            int i = OooO0Oo - 1;
            Object[] OooO0OO = bsUTWEAMAI.OooO0OO();
            do {
                androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI2 = (androidx.compose.ui.node.BsUTWEAMAI) OooO0OO[i];
                if (bsUTWEAMAI2.Oooo0o0()) {
                    Wja3o2vx62(bsUTWEAMAI2);
                }
                i--;
            } while (i >= 0);
        }
        this.layoutNodes.SJowARcXwM();
    }

    public final void eyd3OXAZgV(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "node");
        this.layoutNodes.Wja3o2vx62(bsUTWEAMAI);
        bsUTWEAMAI.o00000O(true);
    }
}
