package oOOO0O0O.oOO00OOO;

import java.io.IOException;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8857OoooO0O;
import oOOO0O0O.oO0oooOo.C8874R7N8DF4OVS;
import oOOO0O0O.oO0oooOo.C8876Wja3o2vx62;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO00OO0.eyd3OXAZgV;
import oOOO0O0O.oOOO00oO.OooO00o;

/* renamed from: oOOO0O0O.oOO00OOO.OooO0o0  reason: case insensitive filesystem */
public final class C8903OooO0o0 extends C8817OooO0o implements C8874R7N8DF4OVS {
    private C8877cWbN6pumKk obj;
    private int tag;

    public C8903OooO0o0(int i, C8817OooO0o oooO0o) {
        this.obj = oooO0o;
        this.tag = i;
    }

    public static C8903OooO0o0 OooO00o(Object obj2) {
        C8812OooO oooO;
        if (obj2 == null || (obj2 instanceof C8903OooO0o0)) {
            return (C8903OooO0o0) obj2;
        }
        if (obj2 instanceof C8833OooOo00) {
            C8833OooOo00 oooOo00 = (C8833OooOo00) obj2;
            C8876Wja3o2vx62 wja3o2vx62 = C8827OooOOOo.o0000OO;
            int i = oooOo00.o0000OOO;
            switch (i) {
                case 0:
                case 3:
                case 5:
                    return new C8903OooO0o0(i, (C8827OooOOOo) wja3o2vx62.OooO0oo(oooOo00, false));
                case 1:
                case 2:
                case 6:
                    return new C8903OooO0o0(i, (C8857OoooO0O) C8857OoooO0O.o0000OO.OooO0oo(oooOo00, false));
                case 4:
                    int i2 = eyd3OXAZgV.o0000OO0;
                    return new C8903OooO0o0(i, eyd3OXAZgV.OooO00o((C8827OooOOOo) wja3o2vx62.OooO0oo(oooOo00, true)));
                case 7:
                    return new C8903OooO0o0(i, (C8821OooOO0) C8821OooOO0.o0000OO.OooO0oo(oooOo00, false));
                case 8:
                    C8876Wja3o2vx62 wja3o2vx622 = C8812OooO.o0000OO0;
                    int i3 = oooOo00.o0000OO0;
                    if (!(i3 == 3 || i3 == 4)) {
                        C8825OooOOO0 OooOOO = oooOo00.OooOOO();
                        if (!(OooOOO instanceof C8812OooO)) {
                            oooO = C8812OooO.OooOO0O(true, C8821OooOO0.OooOO0O(OooOOO).o0000OO0);
                            return new C8903OooO0o0(i, oooO);
                        }
                    }
                    oooO = (C8812OooO) C8812OooO.o0000OO0.OooO0oo(oooOo00, false);
                    return new C8903OooO0o0(i, oooO);
                default:
                    throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "unknown tag: "));
            }
        } else if (obj2 instanceof byte[]) {
            try {
                return OooO00o(C8825OooOOO0.OooO0oo((byte[]) obj2));
            } catch (IOException unused) {
                throw new IllegalArgumentException("unable to parse encoded general name");
            }
        } else {
            throw new IllegalArgumentException("unknown object in getInstance: ".concat(obj2.getClass().getName()));
        }
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        int i = this.tag;
        return new C8833OooOo00(i == 4, i, this.obj);
    }

    public final C8877cWbN6pumKk OooO0O0() {
        return this.obj;
    }

    public final int OooO0OO() {
        return this.tag;
    }

    public final String toString() {
        String eyd3oxazgv;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.tag);
        stringBuffer.append(": ");
        int i = this.tag;
        if (!(i == 1 || i == 2)) {
            if (i == 4) {
                eyd3oxazgv = eyd3OXAZgV.OooO00o(this.obj).toString();
            } else if (i != 6) {
                eyd3oxazgv = this.obj.toString();
            }
            stringBuffer.append(eyd3oxazgv);
            return stringBuffer.toString();
        }
        stringBuffer.append(OooO00o.HISPj7KHQ7(C8857OoooO0O.OooOO0O(this.obj).o0000OO0));
        return stringBuffer.toString();
    }

    public C8903OooO0o0(eyd3OXAZgV eyd3oxazgv) {
        this.obj = eyd3oxazgv;
        this.tag = 4;
    }
}
