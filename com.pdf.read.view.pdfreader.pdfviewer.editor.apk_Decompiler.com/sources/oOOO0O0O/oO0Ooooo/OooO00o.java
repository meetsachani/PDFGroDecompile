package oOOO0O0O.oO0OOoOo;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;

public class OooO00o extends C7886HISPj7KHQ7 {
    public static final String o0000OO0 = "UserProperties";

    public OooO00o() {
        OooO0OO(o0000OO0);
    }

    public void OooO(OooO0O0 oooO0O0) {
    }

    public List<OooO0O0> OooO0o() {
        C9557HISPj7KHQ7 hISPj7KHQ7 = (C9557HISPj7KHQ7) DxDJysLV5r().o000oOoO(C9559OooO00o.oo00o);
        ArrayList arrayList = new ArrayList(hISPj7KHQ7.size());
        for (int i = 0; i < hISPj7KHQ7.size(); i++) {
            arrayList.add(new OooO0O0((C9556DxDJysLV5r) hISPj7KHQ7.OoooOoO(i), this));
        }
        return arrayList;
    }

    public void OooO0o0(OooO0O0 oooO0O0) {
        ((C9557HISPj7KHQ7) DxDJysLV5r().o000oOoO(C9559OooO00o.oo00o)).OooOo0o(oooO0O0);
        OooO00o();
    }

    public void OooO0oO(OooO0O0 oooO0O0) {
        if (oooO0O0 != null) {
            ((C9557HISPj7KHQ7) DxDJysLV5r().o000oOoO(C9559OooO00o.oo00o)).o0Oo0oo(oooO0O0.DxDJysLV5r());
            OooO00o();
        }
    }

    public void OooO0oo(List<OooO0O0> list) {
        C9557HISPj7KHQ7 hISPj7KHQ7 = new C9557HISPj7KHQ7();
        for (OooO0O0 OooOo0o : list) {
            hISPj7KHQ7.OooOo0o(OooOo0o);
        }
        DxDJysLV5r().o000OO(C9559OooO00o.oo00o, hISPj7KHQ7);
    }

    public String toString() {
        return super.toString() + ", userProperties=" + OooO0o();
    }

    public OooO00o(C9556DxDJysLV5r dxDJysLV5r) {
        super(dxDJysLV5r);
    }
}
