package oOOO0O0O.o00oO0O;

import androidx.compose.runtime.C0346OooO0Oo;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3000OooO0O0;
import oOOO0O0O.o00oO0o.C3003OooO0o;
import oOOO0O0O.o00oO0o.C3055OoooooO;
import oOOO0O0O.o00oO0o.C3056Ooooooo;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3059SJowARcXwM;
import oOOO0O0O.o00oO0o.C3060Wja3o2vx62;
import oOOO0O0O.o00oO0o.C3066o00o0O;

/* renamed from: oOOO0O0O.o00oO0O.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C2984OyIbF7L6XB extends C2982OooOo0o {
    public static final C2984OyIbF7L6XB HISPj7KHQ7 = new C2982OooOo0o(0, 0, 3);

    public final void HISPj7KHQ7(OooOo oooOo, C2996DxDJysLV5r dxDJysLV5r, C3066o00o0O o00o0o, C3003OooO0o oooO0o) {
        int i;
        int i2;
        int OooOo0o = o00o0o.OooOo0o();
        int OooOo = o00o0o.OooOo();
        while (OooOo0o < OooOo) {
            o00o0o.OoooOO0(OooOo0o);
            int OoooooO = o00o0o.OoooooO(o00o0o.OooOooO(OooOo0o), o00o0o.groups);
            int i3 = OooOo0o + 1;
            int OooOOO = o00o0o.OooOOO(o00o0o.OooOooO(i3), o00o0o.groups);
            for (int i4 = OoooooO; i4 < OooOOO; i4++) {
                int i5 = i4 - OoooooO;
                Object obj = o00o0o.slots[o00o0o.OooOOOO(i4)];
                if (obj instanceof C3056Ooooooo) {
                    C3056Ooooooo ooooooo = (C3056Ooooooo) obj;
                    C3055OoooooO Wja3o2vx62 = ooooooo.Wja3o2vx62();
                    if (Wja3o2vx62 instanceof C3059SJowARcXwM) {
                        continue;
                    } else if (obj == o00o0o.OooooO0(OooOo0o, i5, C3058R7N8DF4OVS.HISPj7KHQ7())) {
                        int OooOoOO = o00o0o.OooOoOO() - i5;
                        C3060Wja3o2vx62 HISPj7KHQ72 = ooooooo.HISPj7KHQ7();
                        if (HISPj7KHQ72 == null || !HISPj7KHQ72.Wja3o2vx62()) {
                            i2 = -1;
                            i = -1;
                        } else {
                            i2 = o00o0o.OooO(HISPj7KHQ72);
                            i = o00o0o.OooOoOO() - o00o0o.o0OoOo0(i2);
                        }
                        oooO0o.BsUTWEAMAI(Wja3o2vx62, OooOoOO, i2, i);
                    } else {
                        C3000OooO0O0.DxDJysLV5r("Slot table is out of sync");
                        throw null;
                    }
                } else if (!(obj instanceof C0346OooO0Oo)) {
                    continue;
                } else if (obj == o00o0o.OooooO0(OooOo0o, i5, C3058R7N8DF4OVS.HISPj7KHQ7())) {
                    ((C0346OooO0Oo) obj).OooOOO();
                } else {
                    C3000OooO0O0.DxDJysLV5r("Slot table is out of sync");
                    throw null;
                }
            }
            OooOo0o = i3;
        }
    }
}
