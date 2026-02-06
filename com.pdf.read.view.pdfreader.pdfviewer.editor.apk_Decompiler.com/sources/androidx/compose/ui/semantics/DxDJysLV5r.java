package androidx.compose.ui.semantics;

import androidx.compose.ui.node.BsUTWEAMAI;
import androidx.compose.ui.node.R7N8DF4OVS;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000o0.C1292BsUTWEAMAI;
import oOOO0O0O.o0000o0.OooO00o;
import oOOO0O0O.o0000o0.OyIbF7L6XB;
import oOOO0O0O.o0000o0.SJowARcXwM;
import oOOO0O0O.o0000o0.cWbN6pumKk;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import okhttp3.internal.http2.Http2Connection;

public final class DxDJysLV5r {
    private DxDJysLV5r fakeNodeParent;
    private final int id;
    private boolean isFake;
    private final BsUTWEAMAI layoutNode;
    private final boolean mergingEnabled;
    private final SJowARcXwM outerSemanticsEntity;
    private final cWbN6pumKk unmergedConfig;

    public DxDJysLV5r(SJowARcXwM sJowARcXwM, boolean z) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "outerSemanticsEntity");
        this.outerSemanticsEntity = sJowARcXwM;
        this.mergingEnabled = z;
        this.unmergedConfig = sJowARcXwM.OooO00o();
        this.id = ((OooO00o) ((OyIbF7L6XB) sJowARcXwM.eyd3OXAZgV())).SJowARcXwM();
        this.layoutNode = sJowARcXwM.HISPj7KHQ7();
    }

    public static List Wja3o2vx62(DxDJysLV5r dxDJysLV5r, List list, boolean z, int i) {
        if ((i & 1) != 0) {
            list = new ArrayList();
        }
        if ((i & 2) != 0) {
            z = false;
        }
        dxDJysLV5r.getClass();
        List OooO = dxDJysLV5r.OooO(z, false);
        int size = OooO.size();
        for (int i2 = 0; i2 < size; i2++) {
            DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) OooO.get(i2);
            if (dxDJysLV5r2.OooO0oO()) {
                list.add(dxDJysLV5r2);
            } else if (!dxDJysLV5r2.unmergedConfig.OooO00o()) {
                Wja3o2vx62(dxDJysLV5r2, list, false, 2);
            }
        }
        return list;
    }

    public final List BsUTWEAMAI(boolean z) {
        return this.unmergedConfig.OooO00o() ? EmptyList.INSTANCE : OooO0oO() ? Wja3o2vx62(this, (List) null, z, 1) : OooO(z, true);
    }

    public final oOOO0O0O.o00000OO.DxDJysLV5r DxDJysLV5r() {
        return !this.layoutNode.OooooO0() ? oOOO0O0O.o00000OO.DxDJysLV5r.Zero : Wja3o2vx62.OooO0OO(eyd3OXAZgV());
    }

    public final DxDJysLV5r HISPj7KHQ7(C1292BsUTWEAMAI bsUTWEAMAI, Function1 function1) {
        int i;
        int i2;
        R7N8DF4OVS OooOoO0 = new BsUTWEAMAI(true).OooOoO0();
        if (bsUTWEAMAI != null) {
            i = this.id;
            i2 = Http2Connection.DEGRADED_PONG_TIMEOUT_NS;
        } else {
            i = this.id;
            i2 = 2000000000;
        }
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(new SJowARcXwM(OooOoO0, new OooO00o(i + i2, false, false, function1)), false);
        dxDJysLV5r.isFake = true;
        dxDJysLV5r.fakeNodeParent = this;
        return dxDJysLV5r;
    }

    public final List OooO(boolean z, boolean z2) {
        ArrayList arrayList;
        if (this.isFake) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList2 = new ArrayList();
        if (z) {
            BsUTWEAMAI bsUTWEAMAI = this.layoutNode;
            arrayList = new ArrayList();
            C8258OooOO0.OooOOoo(bsUTWEAMAI, arrayList);
        } else {
            BsUTWEAMAI bsUTWEAMAI2 = this.layoutNode;
            arrayList = new ArrayList();
            C8255OooO0o0.OooOoO(bsUTWEAMAI2, arrayList);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList2.add(new DxDJysLV5r((SJowARcXwM) arrayList.get(i), this.mergingEnabled));
        }
        if (z2) {
            C1292BsUTWEAMAI bsUTWEAMAI3 = (C1292BsUTWEAMAI) eyd3OXAZgV.HISPj7KHQ7(this.unmergedConfig, BsUTWEAMAI.OooOO0());
            if (bsUTWEAMAI3 != null && this.unmergedConfig.OooO0O0() && (!arrayList2.isEmpty())) {
                arrayList2.add(HISPj7KHQ7(bsUTWEAMAI3, new SemanticsNode$emitFakeNodes$fakeNode$1(bsUTWEAMAI3)));
            }
            if (this.unmergedConfig.DxDJysLV5r(BsUTWEAMAI.eyd3OXAZgV()) && (!arrayList2.isEmpty()) && this.unmergedConfig.OooO0O0()) {
                List list = (List) eyd3OXAZgV.HISPj7KHQ7(this.unmergedConfig, BsUTWEAMAI.eyd3OXAZgV());
                String str = list != null ? (String) OooOO0.o0000(list) : null;
                if (str != null) {
                    arrayList2.add(0, HISPj7KHQ7((C1292BsUTWEAMAI) null, new SemanticsNode$emitFakeNodes$fakeNode$2(str)));
                }
            }
        }
        return arrayList2;
    }

    public final SJowARcXwM OooO00o() {
        return this.outerSemanticsEntity;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0029  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0050 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0051  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.compose.ui.semantics.DxDJysLV5r OooO0O0() {
        /*
            r4 = this;
            androidx.compose.ui.semantics.DxDJysLV5r r0 = r4.fakeNodeParent
            if (r0 == 0) goto L_0x0005
            return r0
        L_0x0005:
            boolean r0 = r4.mergingEnabled
            r1 = 0
            if (r0 == 0) goto L_0x0026
            androidx.compose.ui.node.BsUTWEAMAI r0 = r4.layoutNode
            androidx.compose.ui.semantics.SemanticsNode$parent$1 r2 = androidx.compose.ui.semantics.SemanticsNode$parent$1.INSTANCE
            androidx.compose.ui.node.BsUTWEAMAI r0 = r0.Oooo()
        L_0x0012:
            if (r0 == 0) goto L_0x0026
            java.lang.Object r3 = r2.invoke(r0)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L_0x0021
            goto L_0x0027
        L_0x0021:
            androidx.compose.ui.node.BsUTWEAMAI r0 = r0.Oooo()
            goto L_0x0012
        L_0x0026:
            r0 = r1
        L_0x0027:
            if (r0 != 0) goto L_0x0046
            androidx.compose.ui.node.BsUTWEAMAI r0 = r4.layoutNode
            androidx.compose.ui.semantics.SemanticsNode$parent$2 r2 = androidx.compose.ui.semantics.SemanticsNode$parent$2.INSTANCE
            androidx.compose.ui.node.BsUTWEAMAI r0 = r0.Oooo()
        L_0x0031:
            if (r0 == 0) goto L_0x0045
            java.lang.Object r3 = r2.invoke(r0)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L_0x0040
            goto L_0x0046
        L_0x0040:
            androidx.compose.ui.node.BsUTWEAMAI r0 = r0.Oooo()
            goto L_0x0031
        L_0x0045:
            r0 = r1
        L_0x0046:
            if (r0 == 0) goto L_0x004d
            oOOO0O0O.o0000o0.SJowARcXwM r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.Oooo0(r0)
            goto L_0x004e
        L_0x004d:
            r0 = r1
        L_0x004e:
            if (r0 != 0) goto L_0x0051
            return r1
        L_0x0051:
            androidx.compose.ui.semantics.DxDJysLV5r r1 = new androidx.compose.ui.semantics.DxDJysLV5r
            boolean r2 = r4.mergingEnabled
            r1.<init>(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.semantics.DxDJysLV5r.OooO0O0():androidx.compose.ui.semantics.DxDJysLV5r");
    }

    public final long OooO0OO() {
        if (this.layoutNode.OooooO0()) {
            return Wja3o2vx62.Oooo0OO(eyd3OXAZgV());
        }
        int i = eyd3OXAZgV.HISPj7KHQ7;
        return eyd3OXAZgV.Zero;
    }

    public final oOOO0O0O.o00000OO.DxDJysLV5r OooO0Oo() {
        SJowARcXwM sJowARcXwM;
        if (this.unmergedConfig.OooO0O0()) {
            sJowARcXwM = C8255OooO0o0.Oooo00o(this.layoutNode);
            if (sJowARcXwM == null) {
                sJowARcXwM = this.outerSemanticsEntity;
            }
        } else {
            sJowARcXwM = this.outerSemanticsEntity;
        }
        return !sJowARcXwM.R7N8DF4OVS() ? oOOO0O0O.o00000OO.DxDJysLV5r.Zero : eyd3OXAZgV.HISPj7KHQ7(((OooO00o) ((OyIbF7L6XB) sJowARcXwM.eyd3OXAZgV())).OooO0O0(), Wja3o2vx62.SJowARcXwM()) != null ? sJowARcXwM.Wja3o2vx62().o0000o0() : Wja3o2vx62.OooO0OO(sJowARcXwM.Wja3o2vx62());
    }

    public final boolean OooO0o() {
        return this.isFake;
    }

    public final cWbN6pumKk OooO0o0() {
        return this.unmergedConfig;
    }

    public final boolean OooO0oO() {
        return this.mergingEnabled && this.unmergedConfig.OooO0O0();
    }

    public final void OooO0oo(cWbN6pumKk cwbn6pumkk) {
        if (!this.unmergedConfig.OooO00o()) {
            List OooO = OooO(false, false);
            int size = OooO.size();
            for (int i = 0; i < size; i++) {
                DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) OooO.get(i);
                if (!dxDJysLV5r.OooO0oO()) {
                    cwbn6pumkk.OooO0OO(dxDJysLV5r.unmergedConfig);
                    dxDJysLV5r.OooO0oo(cwbn6pumkk);
                }
            }
        }
    }

    public final BsUTWEAMAI OyIbF7L6XB() {
        return this.layoutNode;
    }

    public final cWbN6pumKk R7N8DF4OVS() {
        if (!OooO0oO()) {
            return this.unmergedConfig;
        }
        cWbN6pumKk BsUTWEAMAI = this.unmergedConfig.BsUTWEAMAI();
        OooO0oo(BsUTWEAMAI);
        return BsUTWEAMAI;
    }

    public final BsUTWEAMAI SJowARcXwM() {
        return this.layoutNode;
    }

    public final int cWbN6pumKk() {
        return this.id;
    }

    public final R7N8DF4OVS eyd3OXAZgV() {
        if (!this.unmergedConfig.OooO0O0()) {
            return this.outerSemanticsEntity.Wja3o2vx62();
        }
        SJowARcXwM Oooo00o = C8255OooO0o0.Oooo00o(this.layoutNode);
        if (Oooo00o == null) {
            Oooo00o = this.outerSemanticsEntity;
        }
        return Oooo00o.Wja3o2vx62();
    }
}
