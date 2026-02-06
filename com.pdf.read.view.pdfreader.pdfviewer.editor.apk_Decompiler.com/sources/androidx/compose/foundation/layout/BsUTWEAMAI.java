package androidx.compose.foundation.layout;

import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.ui.node.HISPj7KHQ7;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.OooooOo.C0951OooO0Oo;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.cWbN6pumKk;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public abstract class BsUTWEAMAI {
    private static final OooOOO0 DefaultBoxMeasurePolicy;
    private static final OooOOO0 EmptyBoxMeasurePolicy = eyd3OXAZgV.Wja3o2vx62;

    static {
        DxDJysLV5r OooO0o = C1079HISPj7KHQ7.OooO0o();
        C8255OooO0o0.OooOOO0(OooO0o, "alignment");
        DefaultBoxMeasurePolicy = new DxDJysLV5r(OooO0o, false);
    }

    public static final void HISPj7KHQ7(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        C8255OooO0o0.OooOOO0(oooO0O0, "modifier");
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-211209833);
        if ((i & 14) == 0) {
            i2 = (dxDJysLV5r.OooO0oO(oooO0O0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) != 2 || !dxDJysLV5r.OoooO0()) {
            OooOOO0 oooOOO0 = EmptyBoxMeasurePolicy;
            C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) C2371HISPj7KHQ7.R7N8DF4OVS(dxDJysLV5r, -1323940314);
            LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
            o00O0O o00o0o = (o00O0O) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
            C1197HISPj7KHQ7.cWbN6pumKk.getClass();
            Function0 HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7();
            androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(oooO0O0);
            if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
                dxDJysLV5r.o0OOO0o();
                if (dxDJysLV5r.Oooo()) {
                    dxDJysLV5r.OooOOOo(HISPj7KHQ7);
                } else {
                    dxDJysLV5r.o00000();
                }
                androidx.compose.runtime.BsUTWEAMAI.OooO00o(layoutDirection, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r, dxDJysLV5r, oooOOO0, dxDJysLV5r, wja3o2vx62), dxDJysLV5r);
                androidx.compose.runtime.BsUTWEAMAI.OooO00o(o00o0o, HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
                dxDJysLV5r.OooOo0o();
                C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
                dxDJysLV5r.o0ooOO0(1021196736);
                dxDJysLV5r.OooOo(false);
                dxDJysLV5r.OooOo(false);
                dxDJysLV5r.OooOo(true);
                dxDJysLV5r.OooOo(false);
            } else {
                eyd3OXAZgV.OooOO0();
                throw null;
            }
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new BoxKt$Box$3(oooO0O0, i));
        }
    }

    public static final void Wja3o2vx62(C1187OooOoO0 oooOoO0, C1186OooOoO oooOoO, C1178OooOO0o oooOO0o, LayoutDirection layoutDirection, int i, int i2, DxDJysLV5r dxDJysLV5r) {
        DxDJysLV5r R7N8DF4OVS;
        Object Wja3o2vx62 = oooOO0o.Wja3o2vx62();
        C0951OooO0Oo oooO0Oo = Wja3o2vx62 instanceof C0951OooO0Oo ? (C0951OooO0Oo) Wja3o2vx62 : null;
        if (!(oooO0Oo == null || (R7N8DF4OVS = oooO0Oo.R7N8DF4OVS()) == null)) {
            dxDJysLV5r = R7N8DF4OVS;
        }
        C1187OooOoO0.OyIbF7L6XB(oooOoO0, oooOoO, ((cWbN6pumKk) dxDJysLV5r).HISPj7KHQ7(C9591OooOO0o.eyd3OXAZgV(oooOoO.OooOoOO(), oooOoO.OooO0oO()), C9591OooOO0o.eyd3OXAZgV(i, i2), layoutDirection));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: oOOO0O0O.o0000OO.OooOOO0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final oOOO0O0O.o0000OO.OooOOO0 eyd3OXAZgV(oOOO0O0O.o000000o.DxDJysLV5r r3, boolean r4, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r5) {
        /*
            java.lang.String r0 = "alignment"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            androidx.compose.runtime.DxDJysLV5r r5 = (androidx.compose.runtime.DxDJysLV5r) r5
            r0 = 56522820(0x35e7844, float:6.5377995E-37)
            r5.o0ooOO0(r0)
            oOOO0O0O.o000000o.DxDJysLV5r r0 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.OooO0o()
            boolean r0 = r3.equals(r0)
            r1 = 0
            if (r0 == 0) goto L_0x001d
            if (r4 != 0) goto L_0x001d
            oOOO0O0O.o0000OO.OooOOO0 r3 = DefaultBoxMeasurePolicy
            goto L_0x004a
        L_0x001d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            r2 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r5.o0ooOO0(r2)
            boolean r2 = r5.OooO0oO(r3)
            boolean r0 = r5.OooO0oO(r0)
            r0 = r0 | r2
            java.lang.Object r2 = r5.OooooOo()
            if (r0 != 0) goto L_0x003c
            java.lang.Object r0 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r2 != r0) goto L_0x0044
        L_0x003c:
            androidx.compose.foundation.layout.DxDJysLV5r r2 = new androidx.compose.foundation.layout.DxDJysLV5r
            r2.<init>(r3, r4)
            r5.o000000(r2)
        L_0x0044:
            r5.OooOo(r1)
            r3 = r2
            oOOO0O0O.o0000OO.OooOOO0 r3 = (oOOO0O0O.o0000OO.OooOOO0) r3
        L_0x004a:
            r5.OooOo(r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.BsUTWEAMAI.eyd3OXAZgV(oOOO0O0O.o000000o.DxDJysLV5r, boolean, oOOO0O0O.o00oO0o.cWbN6pumKk):oOOO0O0O.o0000OO.OooOOO0");
    }
}
