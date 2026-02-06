package oOOO0O0O.oO0OooOO;

import oOOO0O0O.oO00OooO.C7397cWbN6pumKk;
import oOOO0O0O.oO00o000.HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;

/* renamed from: oOOO0O0O.oO0OooOO.HISPj7KHQ7  reason: case insensitive filesystem */
public class C8025HISPj7KHQ7 extends HISPj7KHQ7 {
    public C8025HISPj7KHQ7(C9556DxDJysLV5r dxDJysLV5r) {
        super(C9559OooO00o.o0000OoO, dxDJysLV5r);
    }

    private boolean OooO0oO(String str) {
        C9557HISPj7KHQ7 hISPj7KHQ7 = (C9557HISPj7KHQ7) OooO0O0().o000oOoO(C9559OooO00o.o0000oO0);
        if (hISPj7KHQ7 != null) {
            for (int i = 0; i < hISPj7KHQ7.size(); i++) {
                if (str.equals(hISPj7KHQ7.o000oOoO(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean OooO() {
        return OooO0oO("Left");
    }

    public C7397cWbN6pumKk OooO0Oo() {
        C9557HISPj7KHQ7 hISPj7KHQ7 = (C9557HISPj7KHQ7) OooO0O0().o000oOoO(C9559OooO00o.o0000oOo);
        if (hISPj7KHQ7 != null) {
            return new C7397cWbN6pumKk(hISPj7KHQ7);
        }
        return null;
    }

    public String OooO0o() {
        return OooO0O0().o000000(C9559OooO00o.o00OO0);
    }

    public String OooO0o0() {
        return OooO0O0().o000000(C9559OooO00o.o00O);
    }

    public boolean OooO0oo() {
        return OooO0oO("Bottom");
    }

    public boolean OooOO0() {
        return OooO0oO("Right");
    }

    public boolean OooOO0O() {
        return OooO0oO("Top");
    }
}
