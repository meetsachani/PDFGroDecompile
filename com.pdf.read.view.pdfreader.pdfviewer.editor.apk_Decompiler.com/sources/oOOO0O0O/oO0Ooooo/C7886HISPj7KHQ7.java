package oOOO0O0O.oO0OOoOo;

import com.ironsource.d9;
import oOOO0O0O.oO00OooO.C7392DxDJysLV5r;
import oOOO0O0O.oO0OooOO.C8023BsUTWEAMAI;
import oOOO0O0O.oO0OooOO.C8024DxDJysLV5r;
import oOOO0O0O.oO0OooOO.C8027R7N8DF4OVS;
import oOOO0O0O.oO0OooOO.C8028SJowARcXwM;
import oOOO0O0O.oO0OooOO.C8029Wja3o2vx62;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0OOoOo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C7886HISPj7KHQ7 extends C7392DxDJysLV5r {
    private cWbN6pumKk structureElement;

    public C7886HISPj7KHQ7() {
    }

    public static C7886HISPj7KHQ7 BsUTWEAMAI(C9556DxDJysLV5r dxDJysLV5r) {
        String o000000 = dxDJysLV5r.o000000(C9559OooO00o.o00O00);
        return OooO00o.o0000OO0.equals(o000000) ? new OooO00o(dxDJysLV5r) : C8023BsUTWEAMAI.o0000OO.equals(o000000) ? new C8023BsUTWEAMAI(dxDJysLV5r) : C8027R7N8DF4OVS.o0000OO.equals(o000000) ? new C8027R7N8DF4OVS(dxDJysLV5r) : "Table".equals(o000000) ? new C8028SJowARcXwM(dxDJysLV5r) : C8024DxDJysLV5r.o0000OO.equals(o000000) ? new C8024DxDJysLV5r(dxDJysLV5r) : (C8029Wja3o2vx62.o000o0Oo.equals(o000000) || C8029Wja3o2vx62.o000o0o0.equals(o000000) || C8029Wja3o2vx62.o000o0o.equals(o000000) || C8029Wja3o2vx62.o000o0oO.equals(o000000) || C8029Wja3o2vx62.o000o0oo.equals(o000000) || C8029Wja3o2vx62.o000oOoo.equals(o000000) || C8029Wja3o2vx62.o000oo00.equals(o000000)) ? new C8029Wja3o2vx62(dxDJysLV5r) : new C7887Wja3o2vx62(dxDJysLV5r);
    }

    private boolean OyIbF7L6XB(C9574Wja3o2vx62 wja3o2vx62, C9574Wja3o2vx62 wja3o2vx622) {
        return wja3o2vx62 == null ? wja3o2vx622 != null : !wja3o2vx62.equals(wja3o2vx622);
    }

    public static String Wja3o2vx62(float[] fArr) {
        StringBuilder sb = new StringBuilder(d9.i.d);
        for (int i = 0; i < fArr.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(fArr[i]);
        }
        sb.append(']');
        return sb.toString();
    }

    private cWbN6pumKk cWbN6pumKk() {
        return this.structureElement;
    }

    public static String eyd3OXAZgV(Object[] objArr) {
        StringBuilder sb = new StringBuilder(d9.i.d);
        for (int i = 0; i < objArr.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(objArr[i]);
        }
        sb.append(']');
        return sb.toString();
    }

    public void OooO00o() {
        if (cWbN6pumKk() != null) {
            cWbN6pumKk().OooOOO(this);
        }
    }

    public void OooO0O0(C9574Wja3o2vx62 wja3o2vx62, C9574Wja3o2vx62 wja3o2vx622) {
        if (OyIbF7L6XB(wja3o2vx62, wja3o2vx622)) {
            OooO00o();
        }
    }

    public void OooO0OO(String str) {
        DxDJysLV5r().o0000OO0(C9559OooO00o.o00O00, str);
    }

    public void OooO0Oo(cWbN6pumKk cwbn6pumkk) {
        this.structureElement = cwbn6pumkk;
    }

    public String R7N8DF4OVS() {
        return DxDJysLV5r().o000000(C9559OooO00o.o00O00);
    }

    public boolean SJowARcXwM() {
        return DxDJysLV5r().o0000OO0.size() == 1 && R7N8DF4OVS() != null;
    }

    public String toString() {
        return "O=" + R7N8DF4OVS();
    }

    public C7886HISPj7KHQ7(C9556DxDJysLV5r dxDJysLV5r) {
        super(dxDJysLV5r);
    }
}
