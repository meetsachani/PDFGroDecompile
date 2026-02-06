package oOOO0O0O.oOO00OOO;

import java.util.Enumeration;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8850Oooo0o;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8878eyd3OXAZgV;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public final class OooOOO extends C8817OooO0o {
    private HISPj7KHQ7 algId;
    private C8878eyd3OXAZgV keyData;

    public OooOOO(HISPj7KHQ7 hISPj7KHQ7, C8817OooO0o oooO0o) {
        this.keyData = new C8878eyd3OXAZgV(oooO0o.BsUTWEAMAI().SJowARcXwM(), 0);
        this.algId = hISPj7KHQ7;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, oOOO0O0O.oOO00OOO.OooOOO] */
    public static OooOOO OooO0OO(Object obj) {
        if (obj instanceof OooOOO) {
            return (OooOOO) obj;
        }
        if (obj == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(obj);
        ? obj2 = new Object();
        if (OooOOO0.size() == 2) {
            Enumeration OooOOOo = OooOOO0.OooOOOo();
            obj2.algId = HISPj7KHQ7.OooO0O0(OooOOOo.nextElement());
            obj2.keyData = C8850Oooo0o.OooOOOO(OooOOOo.nextElement());
            return obj2;
        }
        throw new IllegalArgumentException(C8900eyd3OXAZgV.DxDJysLV5r(OooOOO0, new StringBuilder("Bad sequence size: ")));
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(2);
        sJowARcXwM.HISPj7KHQ7(this.algId);
        sJowARcXwM.HISPj7KHQ7(this.keyData);
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final HISPj7KHQ7 OooO00o() {
        return this.algId;
    }

    public final HISPj7KHQ7 OooO0O0() {
        return this.algId;
    }

    public final C8878eyd3OXAZgV OooO0Oo() {
        return this.keyData;
    }

    public final C8825OooOOO0 OooO0o0() {
        return C8825OooOOO0.OooO0oo(this.keyData.OooOOO());
    }

    public OooOOO(HISPj7KHQ7 hISPj7KHQ7, byte[] bArr) {
        this.keyData = new C8878eyd3OXAZgV(bArr, 0);
        this.algId = hISPj7KHQ7;
    }
}
