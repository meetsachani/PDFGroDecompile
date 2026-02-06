package oOOO0O0O.oOO00OO0;

import java.util.Enumeration;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8874R7N8DF4OVS;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO00OO.HISPj7KHQ7;
import oOOO0O0O.oOO00OO.Wja3o2vx62;

public final class eyd3OXAZgV extends C8817OooO0o implements C8874R7N8DF4OVS {
    private static DxDJysLV5r defaultStyle = HISPj7KHQ7.Wja3o2vx62;
    public static final /* synthetic */ int o0000OO0 = 0;
    private int hashCodeValue;
    private boolean isHashCodeCalculated;
    private C8862OoooOoO rdnSeq;
    private Wja3o2vx62[] rdns;
    private DxDJysLV5r style;

    public eyd3OXAZgV(C8827OooOOOo oooOOOo) {
        this(defaultStyle, oooOOOo);
    }

    public static eyd3OXAZgV OooO00o(Object obj) {
        if (obj instanceof eyd3OXAZgV) {
            return (eyd3OXAZgV) obj;
        }
        if (obj != null) {
            return new eyd3OXAZgV(C8827OooOOOo.OooOOO0(obj));
        }
        return null;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.oOO00OO0.eyd3OXAZgV, java.lang.Object] */
    public static eyd3OXAZgV OooO0O0(Wja3o2vx62 wja3o2vx62, C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk instanceof eyd3OXAZgV) {
            eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) cwbn6pumkk;
            ? obj = new Object();
            obj.style = wja3o2vx62;
            obj.rdns = eyd3oxazgv.rdns;
            obj.rdnSeq = eyd3oxazgv.rdnSeq;
            return obj;
        } else if (cwbn6pumkk != null) {
            return new eyd3OXAZgV(wja3o2vx62, C8827OooOOOo.OooOOO0(cwbn6pumkk));
        } else {
            return null;
        }
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        return this.rdnSeq;
    }

    public final Wja3o2vx62[] OooO0OO() {
        return (Wja3o2vx62[]) this.rdns.clone();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof eyd3OXAZgV) && !(obj instanceof C8827OooOOOo)) {
            return false;
        }
        if (this.rdnSeq.OooO0oO(((C8877cWbN6pumKk) obj).BsUTWEAMAI())) {
            return true;
        }
        try {
            return ((C5505OooOOO0) this.style).OooOooO(this, new eyd3OXAZgV(C8827OooOOOo.OooOOO0(((C8877cWbN6pumKk) obj).BsUTWEAMAI())));
        } catch (Exception unused) {
            return false;
        }
    }

    public final int hashCode() {
        if (this.isHashCodeCalculated) {
            return this.hashCodeValue;
        }
        this.isHashCodeCalculated = true;
        ((C5505OooOOO0) this.style).getClass();
        Wja3o2vx62[] OooO0OO = OooO0OO();
        int i = 0;
        for (int i2 = 0; i2 != OooO0OO.length; i2++) {
            if (OooO0OO[i2].OooO0Oo()) {
                HISPj7KHQ7[] OooO0OO2 = OooO0OO[i2].OooO0OO();
                for (int i3 = 0; i3 != OooO0OO2.length; i3++) {
                    i = (i ^ OooO0OO2[i3].OooO0O0().hashCode()) ^ C6676OooO0o.Oooo00o(OooO0OO2[i3].OooO0OO()).hashCode();
                }
            } else {
                i = (i ^ OooO0OO[i2].OooO00o().OooO0O0().hashCode()) ^ C6676OooO0o.Oooo00o(OooO0OO[i2].OooO00o().OooO0OO()).hashCode();
            }
        }
        this.hashCodeValue = i;
        return i;
    }

    public final String toString() {
        return this.style.OooOOO(this);
    }

    public eyd3OXAZgV(DxDJysLV5r dxDJysLV5r, C8827OooOOOo oooOOOo) {
        C8862OoooOoO ooooOoO;
        this.style = dxDJysLV5r;
        this.rdns = new Wja3o2vx62[oooOOOo.size()];
        Enumeration OooOOOo = oooOOOo.OooOOOo();
        boolean z = true;
        int i = 0;
        while (OooOOOo.hasMoreElements()) {
            Object nextElement = OooOOOo.nextElement();
            Wja3o2vx62 OooO0O0 = Wja3o2vx62.OooO0O0(nextElement);
            z &= OooO0O0 == nextElement;
            this.rdns[i] = OooO0O0;
            i++;
        }
        if (z) {
            ooooOoO = (C8862OoooOoO) oooOOOo.OooO();
        } else {
            ooooOoO = new C8862OoooOoO((C8877cWbN6pumKk[]) this.rdns);
        }
        this.rdnSeq = ooooOoO;
    }
}
