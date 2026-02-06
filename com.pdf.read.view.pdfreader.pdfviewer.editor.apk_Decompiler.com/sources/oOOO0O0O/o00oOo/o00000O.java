package oOOO0O0O.o00OoO;

import androidx.recyclerview.widget.C0372OooOO0o;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.OoooOo0.C0793OyIbF7L6XB;
import oOOO0O0O.OoooOo0.C0795SJowARcXwM;

public final class o00000O {
    private static final boolean DEBUG = false;
    public final C0787OooOOo HISPj7KHQ7 = new C0787OooOOo();
    public final C0795SJowARcXwM Wja3o2vx62 = new C0795SJowARcXwM();

    public final void DxDJysLV5r(C0372OooOO0o oooOO0o) {
        C0795SJowARcXwM sJowARcXwM = this.Wja3o2vx62;
        int OyIbF7L6XB = sJowARcXwM.OyIbF7L6XB() - 1;
        while (true) {
            if (OyIbF7L6XB < 0) {
                break;
            } else if (oooOO0o != sJowARcXwM.OooO00o(OyIbF7L6XB)) {
                OyIbF7L6XB--;
            } else if (sJowARcXwM.o0000OOO[OyIbF7L6XB] != C0793OyIbF7L6XB.DELETED) {
                sJowARcXwM.o0000OOO[OyIbF7L6XB] = C0793OyIbF7L6XB.DELETED;
                sJowARcXwM.o0000OO0 = true;
            }
        }
        o00000 o00000 = (o00000) this.HISPj7KHQ7.remove(oooOO0o);
        if (o00000 != null) {
            o00000.HISPj7KHQ7 = 0;
            o00000.Wja3o2vx62 = null;
            o00000.eyd3OXAZgV = null;
            o00000.DxDJysLV5r.HISPj7KHQ7(o00000);
        }
    }

    public final void HISPj7KHQ7(C0372OooOO0o oooOO0o, C2431Ooooo0o ooooo0o) {
        C0787OooOOo oooOOo = this.HISPj7KHQ7;
        o00000 o00000 = (o00000) oooOOo.get(oooOO0o);
        if (o00000 == null) {
            o00000 = o00000.HISPj7KHQ7();
            oooOOo.put(oooOO0o, o00000);
        }
        o00000.eyd3OXAZgV = ooooo0o;
        o00000.HISPj7KHQ7 |= 8;
    }

    public final C2431Ooooo0o Wja3o2vx62(C0372OooOO0o oooOO0o, int i) {
        o00000 o00000;
        C2431Ooooo0o ooooo0o;
        C0787OooOOo oooOOo = this.HISPj7KHQ7;
        int R7N8DF4OVS = oooOOo.R7N8DF4OVS(oooOO0o);
        if (R7N8DF4OVS >= 0 && (o00000 = (o00000) oooOOo.OooO0OO(R7N8DF4OVS)) != null) {
            int i2 = o00000.HISPj7KHQ7;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                o00000.HISPj7KHQ7 = i3;
                if (i == 4) {
                    ooooo0o = o00000.Wja3o2vx62;
                } else if (i == 8) {
                    ooooo0o = o00000.eyd3OXAZgV;
                } else {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    oooOOo.OooO00o(R7N8DF4OVS);
                    o00000.HISPj7KHQ7 = 0;
                    o00000.Wja3o2vx62 = null;
                    o00000.eyd3OXAZgV = null;
                    o00000.DxDJysLV5r.HISPj7KHQ7(o00000);
                }
                return ooooo0o;
            }
        }
        return null;
    }

    public final void eyd3OXAZgV(C0372OooOO0o oooOO0o) {
        o00000 o00000 = (o00000) this.HISPj7KHQ7.get(oooOO0o);
        if (o00000 != null) {
            o00000.HISPj7KHQ7 &= -2;
        }
    }
}
