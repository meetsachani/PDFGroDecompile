package oOOO0O0O.oOO00OOO;

import oOOO0O0O.oO0oooOo.C8813OooO00o;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oO0oooOo.C8878eyd3OXAZgV;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public final class R7N8DF4OVS extends C8817OooO0o {
    private eyd3OXAZgV attrCertValidityPeriod;
    private C8827OooOOOo attributes;
    private C8902OooO0Oo extensions;
    private C8904OooO0oO holder;
    private Wja3o2vx62 issuer;
    private C8878eyd3OXAZgV issuerUniqueID;
    private C8816OooO0Oo serialNumber;
    private HISPj7KHQ7 signature;
    private C8816OooO0Oo version;

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.oOO00OOO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r0v14, types: [oOOO0O0O.oOO00OOO.eyd3OXAZgV, java.lang.Object] */
    public static R7N8DF4OVS OooO0o0(C8877cWbN6pumKk cwbn6pumkk) {
        int i;
        if (cwbn6pumkk instanceof R7N8DF4OVS) {
            return (R7N8DF4OVS) cwbn6pumkk;
        }
        eyd3OXAZgV eyd3oxazgv = null;
        if (cwbn6pumkk == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(cwbn6pumkk);
        ? obj = new Object();
        if (OooOOO0.size() < 6 || OooOOO0.size() > 9) {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.DxDJysLV5r(OooOOO0, new StringBuilder("Bad sequence size: ")));
        }
        if (OooOOO0.OooOOOO(0) instanceof C8816OooO0Oo) {
            obj.version = C8816OooO0Oo.OooOO0O(OooOOO0.OooOOOO(0));
            i = 1;
        } else {
            obj.version = new C8816OooO0Oo(0);
            i = 0;
        }
        obj.holder = C8904OooO0oO.OooO00o(OooOOO0.OooOOOO(i));
        obj.issuer = Wja3o2vx62.OooO00o(OooOOO0.OooOOOO(i + 1));
        obj.signature = HISPj7KHQ7.OooO0O0(OooOOO0.OooOOOO(i + 2));
        obj.serialNumber = C8816OooO0Oo.OooOO0O(OooOOO0.OooOOOO(i + 3));
        Object OooOOOO = OooOOO0.OooOOOO(i + 4);
        if (OooOOOO instanceof eyd3OXAZgV) {
            eyd3oxazgv = (eyd3OXAZgV) OooOOOO;
        } else if (OooOOOO != null) {
            C8827OooOOOo OooOOO02 = C8827OooOOOo.OooOOO0(OooOOOO);
            ? obj2 = new Object();
            if (OooOOO02.size() == 2) {
                obj2.o0000OO0 = C8813OooO00o.OooOOO(OooOOO02.OooOOOO(0));
                obj2.o0000OO = C8813OooO00o.OooOOO(OooOOO02.OooOOOO(1));
                eyd3oxazgv = obj2;
            } else {
                throw new IllegalArgumentException(C8900eyd3OXAZgV.DxDJysLV5r(OooOOO02, new StringBuilder("Bad sequence size: ")));
            }
        }
        obj.attrCertValidityPeriod = eyd3oxazgv;
        obj.attributes = C8827OooOOOo.OooOOO0(OooOOO0.OooOOOO(i + 5));
        for (int i2 = i + 6; i2 < OooOOO0.size(); i2++) {
            C8877cWbN6pumKk OooOOOO2 = OooOOO0.OooOOOO(i2);
            if (OooOOOO2 instanceof C8878eyd3OXAZgV) {
                obj.issuerUniqueID = C8878eyd3OXAZgV.OooOOO0(OooOOO0.OooOOOO(i2));
            } else if ((OooOOOO2 instanceof C8827OooOOOo) || (OooOOOO2 instanceof C8902OooO0Oo)) {
                obj.extensions = C8902OooO0Oo.OooO0Oo(OooOOO0.OooOOOO(i2));
            }
        }
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(9);
        if (!this.version.OooOOO(0)) {
            sJowARcXwM.HISPj7KHQ7(this.version);
        }
        sJowARcXwM.HISPj7KHQ7(this.holder);
        sJowARcXwM.HISPj7KHQ7(this.issuer);
        sJowARcXwM.HISPj7KHQ7(this.signature);
        sJowARcXwM.HISPj7KHQ7(this.serialNumber);
        sJowARcXwM.HISPj7KHQ7(this.attrCertValidityPeriod);
        sJowARcXwM.HISPj7KHQ7(this.attributes);
        C8878eyd3OXAZgV eyd3oxazgv = this.issuerUniqueID;
        if (eyd3oxazgv != null) {
            sJowARcXwM.HISPj7KHQ7(eyd3oxazgv);
        }
        C8902OooO0Oo oooO0Oo = this.extensions;
        if (oooO0Oo != null) {
            sJowARcXwM.HISPj7KHQ7(oooO0Oo);
        }
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final HISPj7KHQ7 OooO() {
        return this.signature;
    }

    public final eyd3OXAZgV OooO00o() {
        return this.attrCertValidityPeriod;
    }

    public final C8827OooOOOo OooO0O0() {
        return this.attributes;
    }

    public final C8902OooO0Oo OooO0OO() {
        return this.extensions;
    }

    public final C8904OooO0oO OooO0Oo() {
        return this.holder;
    }

    public final Wja3o2vx62 OooO0o() {
        return this.issuer;
    }

    public final C8878eyd3OXAZgV OooO0oO() {
        return this.issuerUniqueID;
    }

    public final C8816OooO0Oo OooO0oo() {
        return this.serialNumber;
    }

    public final C8816OooO0Oo OooOO0() {
        return this.version;
    }
}
