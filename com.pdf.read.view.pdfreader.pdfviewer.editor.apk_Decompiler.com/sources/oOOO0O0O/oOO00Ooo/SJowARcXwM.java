package oOOO0O0O.oOO00OOO;

import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8850Oooo0o;
import oOOO0O0O.oO0oooOo.C8878eyd3OXAZgV;
import oOOO0O0O.oOO00OO0.eyd3OXAZgV;

public final class SJowARcXwM extends C8817OooO0o {
    public C8910OooOOoo o0000OO;
    public C8827OooOOOo o0000OO0;
    public HISPj7KHQ7 o0000OOO;
    public C8878eyd3OXAZgV o0000OOo;

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.oOO00OOO.SJowARcXwM, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v6, types: [java.lang.Object, oOOO0O0O.oOO00OOO.OooOOoo] */
    public static SJowARcXwM OooO00o(Object obj) {
        int i;
        boolean z;
        boolean z2;
        if (obj instanceof SJowARcXwM) {
            return (SJowARcXwM) obj;
        }
        C8910OooOOoo oooOOoo = null;
        if (obj == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(obj);
        ? obj2 = new Object();
        obj2.o0000OO0 = OooOOO0;
        if (OooOOO0.size() == 3) {
            Object OooOOOO = OooOOO0.OooOOOO(0);
            if (OooOOOO instanceof C8910OooOOoo) {
                oooOOoo = (C8910OooOOoo) OooOOOO;
            } else if (OooOOOO != null) {
                C8827OooOOOo OooOOO02 = C8827OooOOOo.OooOOO0(OooOOOO);
                ? obj3 = new Object();
                obj3.o0000OO0 = OooOOO02;
                if (OooOOO02.OooOOOO(0) instanceof C8833OooOo00) {
                    obj3.o0000OO = (C8816OooO0Oo) C8816OooO0Oo.o0000OO0.OooO0oo((C8833OooOo00) OooOOO02.OooOOOO(0), true);
                    i = 0;
                } else {
                    obj3.o0000OO = new C8816OooO0Oo(0);
                    i = -1;
                }
                if (obj3.o0000OO.OooOOO(0)) {
                    z = false;
                    z2 = true;
                } else if (obj3.o0000OO.OooOOO(1)) {
                    z2 = false;
                    z = true;
                } else if (obj3.o0000OO.OooOOO(2)) {
                    z2 = false;
                    z = false;
                } else {
                    throw new IllegalArgumentException("version number not recognised");
                }
                obj3.o0000OOO = C8816OooO0Oo.OooOO0O(OooOOO02.OooOOOO(i + 1));
                obj3.o0000OOo = HISPj7KHQ7.OooO0O0(OooOOO02.OooOOOO(i + 2));
                obj3.o0000Oo0 = eyd3OXAZgV.OooO00o(OooOOO02.OooOOOO(i + 3));
                C8827OooOOOo oooOOOo = (C8827OooOOOo) OooOOO02.OooOOOO(i + 4);
                obj3.o0000Oo = OooOo00.OooO0O0(oooOOOo.OooOOOO(0));
                obj3.o0000OoO = OooOo00.OooO0O0(oooOOOo.OooOOOO(1));
                obj3.o0000o0 = eyd3OXAZgV.OooO00o(OooOOO02.OooOOOO(i + 5));
                int i2 = i + 6;
                obj3.o0000o0O = OooOOO.OooO0OO(OooOOO02.OooOOOO(i2));
                int size = (OooOOO02.size() - i2) - 1;
                if (size == 0 || !z2) {
                    while (size > 0) {
                        C8833OooOo00 oooOo00 = (C8833OooOo00) OooOOO02.OooOOOO(i2 + size);
                        int i3 = oooOo00.o0000OOO;
                        if (i3 == 1) {
                            obj3.o0000o0o = C8850Oooo0o.OooOOOo(oooOo00);
                        } else if (i3 == 2) {
                            obj3.o0000o = C8850Oooo0o.OooOOOo(oooOo00);
                        } else if (i3 != 3) {
                            throw new IllegalArgumentException("Unknown tag encountered in structure: " + oooOo00.o0000OOO);
                        } else if (!z) {
                            obj3.o0000oO0 = C8902OooO0Oo.OooO0Oo((C8827OooOOOo) C8827OooOOOo.o0000OO.OooO0oo(oooOo00, true));
                        } else {
                            throw new IllegalArgumentException("version 2 certificate cannot contain extensions");
                        }
                        size--;
                    }
                    oooOOoo = obj3;
                } else {
                    throw new IllegalArgumentException("version 1 certificate contains extra data");
                }
            }
            obj2.o0000OO = oooOOoo;
            obj2.o0000OOO = HISPj7KHQ7.OooO0O0(OooOOO0.OooOOOO(1));
            obj2.o0000OOo = C8878eyd3OXAZgV.OooOOO0(OooOOO0.OooOOOO(2));
            return obj2;
        }
        throw new IllegalArgumentException("sequence wrong size for a certificate");
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        return this.o0000OO0;
    }
}
