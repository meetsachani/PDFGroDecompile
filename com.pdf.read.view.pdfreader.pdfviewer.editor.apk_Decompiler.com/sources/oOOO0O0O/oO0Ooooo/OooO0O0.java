package oOOO0O0O.oO0OOoOo;

import oOOO0O0O.oO00OooO.C7392DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;
import oOOO0O0O.oOOoOOO0.C9576eyd3OXAZgV;

public class OooO0O0 extends C7392DxDJysLV5r {
    private final OooO00o userAttributeObject;

    public OooO0O0(OooO00o oooO00o) {
        this.userAttributeObject = oooO00o;
    }

    private boolean R7N8DF4OVS(Object obj, Object obj2) {
        return obj == null ? obj2 != null : !obj.equals(obj2);
    }

    private void SJowARcXwM(Object obj, Object obj2) {
        if (R7N8DF4OVS(obj, obj2)) {
            this.userAttributeObject.OooO(this);
        }
    }

    public C9574Wja3o2vx62 BsUTWEAMAI() {
        return DxDJysLV5r().o000oOoO(C9559OooO00o.o00OO0o0);
    }

    public void OooO00o(boolean z) {
        SJowARcXwM(Boolean.valueOf(cWbN6pumKk()), Boolean.valueOf(z));
        DxDJysLV5r().o000OO(C9559OooO00o.o000o0Oo, z ? C9576eyd3OXAZgV.o0000OOO : C9576eyd3OXAZgV.o0000OOo);
    }

    public void OooO0O0(String str) {
        SJowARcXwM(eyd3OXAZgV(), str);
        DxDJysLV5r().o0000OO0(C9559OooO00o.o00oOoo, str);
    }

    public void OooO0OO(C9574Wja3o2vx62 wja3o2vx62) {
        SJowARcXwM(BsUTWEAMAI(), wja3o2vx62);
        DxDJysLV5r().o000OO(C9559OooO00o.o00OO0o0, wja3o2vx62);
    }

    public void OyIbF7L6XB(String str) {
        SJowARcXwM(Wja3o2vx62(), str);
        DxDJysLV5r().o0000OO(C9559OooO00o.o000o000, str);
    }

    public String Wja3o2vx62() {
        return DxDJysLV5r().o00000o0(C9559OooO00o.o000o000);
    }

    public boolean cWbN6pumKk() {
        return DxDJysLV5r().OooOoOO(C9559OooO00o.o000o0Oo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || getClass() != obj.getClass()) {
            return false;
        }
        OooO0O0 oooO0O0 = (OooO0O0) obj;
        OooO00o oooO00o = this.userAttributeObject;
        if (oooO00o == null) {
            if (oooO0O0.userAttributeObject != null) {
                return false;
            }
        } else if (!oooO00o.equals(oooO0O0.userAttributeObject)) {
            return false;
        }
        return true;
    }

    public String eyd3OXAZgV() {
        return DxDJysLV5r().o000000(C9559OooO00o.o00oOoo);
    }

    public int hashCode() {
        int hashCode = super.hashCode() * 31;
        OooO00o oooO00o = this.userAttributeObject;
        return hashCode + (oooO00o == null ? 0 : oooO00o.hashCode());
    }

    public String toString() {
        return "Name=" + eyd3OXAZgV() + ", Value=" + BsUTWEAMAI() + ", FormattedValue=" + Wja3o2vx62() + ", Hidden=" + cWbN6pumKk();
    }

    public OooO0O0(C9556DxDJysLV5r dxDJysLV5r, OooO00o oooO00o) {
        super(dxDJysLV5r);
        this.userAttributeObject = oooO00o;
    }
}
