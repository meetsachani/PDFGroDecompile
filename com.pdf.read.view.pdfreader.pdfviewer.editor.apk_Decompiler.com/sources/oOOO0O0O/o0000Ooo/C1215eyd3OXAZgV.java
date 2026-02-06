package oOOO0O0O.o0000OOo;

import androidx.compose.ui.node.R7N8DF4OVS;
import androidx.compose.ui.node.eyd3OXAZgV;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o0000OO.C1183OooOo0;
import oOOO0O0O.o0000OO.C1185OooOo0o;
import oOOO0O0O.o0000OO.OooOo00;
import oOOO0O0O.o0000o0.OyIbF7L6XB;
import oOOO0O0O.o0000o0.SJowARcXwM;
import oOOO0O0O.o000OO.OooOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000OOo.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C1215eyd3OXAZgV {
    /* access modifiers changed from: private */
    public static final int DrawEntityType = 0;
    /* access modifiers changed from: private */
    public static final int OnPlacedEntityType = 4;
    /* access modifiers changed from: private */
    public static final int ParentDataEntityType = 3;
    /* access modifiers changed from: private */
    public static final int PointerInputEntityType = 1;
    /* access modifiers changed from: private */
    public static final int RemeasureEntityType = 5;
    /* access modifiers changed from: private */
    public static final int SemanticsEntityType = 2;
    private static final int TypeCount = 6;

    public static final boolean OooO00o(C1201OooO0oo[] oooO0ooArr, int i) {
        return oooO0ooArr[i] != null;
    }

    public static final void OyIbF7L6XB(C1201OooO0oo[] oooO0ooArr, R7N8DF4OVS r7n8df4ovs, OooO0O0 oooO0O0) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "layoutNodeWrapper");
        C8255OooO0o0.OooOOO0(oooO0O0, "modifier");
        if (oooO0O0 instanceof oOOO0O0O.o00000O0.R7N8DF4OVS) {
            cWbN6pumKk(oooO0ooArr, new eyd3OXAZgV(r7n8df4ovs, (oOOO0O0O.o00000O0.R7N8DF4OVS) oooO0O0), DrawEntityType);
        }
        if (oooO0O0 instanceof OooOOO) {
            cWbN6pumKk(oooO0ooArr, new C1201OooO0oo(r7n8df4ovs, (OooOOO) oooO0O0), PointerInputEntityType);
        }
        if (oooO0O0 instanceof OyIbF7L6XB) {
            cWbN6pumKk(oooO0ooArr, new SJowARcXwM(r7n8df4ovs, (OyIbF7L6XB) oooO0O0), SemanticsEntityType);
        }
        if (oooO0O0 instanceof C1185OooOo0o) {
            cWbN6pumKk(oooO0ooArr, new C1212OooOoOO(r7n8df4ovs, oooO0O0), ParentDataEntityType);
        }
    }

    public static final void SJowARcXwM(C1201OooO0oo[] oooO0ooArr, R7N8DF4OVS r7n8df4ovs, OooO0O0 oooO0O0) {
        C8255OooO0o0.OooOOO0(oooO0O0, "modifier");
        if (oooO0O0 instanceof OooOo00) {
            cWbN6pumKk(oooO0ooArr, new C1212OooOoOO(r7n8df4ovs, oooO0O0), OnPlacedEntityType);
        }
        if (oooO0O0 instanceof C1183OooOo0) {
            cWbN6pumKk(oooO0ooArr, new C1212OooOoOO(r7n8df4ovs, oooO0O0), RemeasureEntityType);
        }
    }

    public static final void cWbN6pumKk(C1201OooO0oo[] oooO0ooArr, C1201OooO0oo oooO0oo, int i) {
        oooO0oo.OyIbF7L6XB(oooO0ooArr[i]);
        oooO0ooArr[i] = oooO0oo;
    }
}
