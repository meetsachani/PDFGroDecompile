package oOOO0O0O.oOO000oo;

import java.util.Enumeration;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8850Oooo0o;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8878eyd3OXAZgV;
import oOOO0O0O.oO0oooOo.o000oOoO;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOOO00oO.C9195eyd3OXAZgV;

public final class BsUTWEAMAI extends C8817OooO0o {
    private C8829OooOOo0 attributes;
    private C8821OooOO0 privateKey;
    private HISPj7KHQ7 privateKeyAlgorithm;
    private C8878eyd3OXAZgV publicKey;
    private C8816OooO0Oo version;

    public BsUTWEAMAI(HISPj7KHQ7 hISPj7KHQ7, C8817OooO0o oooO0o, C8829OooOOo0 oooOOo0, byte[] bArr) {
        this.version = new C8816OooO0Oo(bArr != null ? C9195eyd3OXAZgV.Wja3o2vx62 : C9195eyd3OXAZgV.HISPj7KHQ7);
        this.privateKeyAlgorithm = hISPj7KHQ7;
        this.privateKey = new C8821OooOO0(oooO0o.BsUTWEAMAI().SJowARcXwM());
        this.attributes = oooOOo0;
        this.publicKey = bArr == null ? null : new C8878eyd3OXAZgV(bArr, 0);
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, oOOO0O0O.oOO000oo.BsUTWEAMAI] */
    public static BsUTWEAMAI OooO0O0(Object obj) {
        if (obj instanceof BsUTWEAMAI) {
            return (BsUTWEAMAI) obj;
        }
        if (obj == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(obj);
        ? obj2 = new Object();
        Enumeration OooOOOo = OooOOO0.OooOOOo();
        C8816OooO0Oo OooOO0O = C8816OooO0Oo.OooOO0O(OooOOOo.nextElement());
        obj2.version = OooOO0O;
        int OooOOo = OooOO0O.OooOOo();
        if (OooOOo < 0 || OooOOo > 1) {
            throw new IllegalArgumentException("invalid version for private key info");
        }
        obj2.privateKeyAlgorithm = HISPj7KHQ7.OooO0O0(OooOOOo.nextElement());
        obj2.privateKey = C8821OooOO0.OooOO0O(OooOOOo.nextElement());
        int i = -1;
        while (OooOOOo.hasMoreElements()) {
            C8833OooOo00 oooOo00 = (C8833OooOo00) OooOOOo.nextElement();
            int i2 = oooOo00.o0000OOO;
            if (i2 > i) {
                if (i2 == 0) {
                    obj2.attributes = (C8829OooOOo0) C8829OooOOo0.o0000OOO.OooO0oo(oooOo00, false);
                } else if (i2 != 1) {
                    throw new IllegalArgumentException("unknown optional field in private key info");
                } else if (OooOOo >= 1) {
                    obj2.publicKey = C8850Oooo0o.OooOOOo(oooOo00);
                } else {
                    throw new IllegalArgumentException("'publicKey' requires version v2(1) or later");
                }
                i = i2;
            } else {
                throw new IllegalArgumentException("invalid optional field in private key info");
            }
        }
        return obj2;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(5);
        sJowARcXwM.HISPj7KHQ7(this.version);
        sJowARcXwM.HISPj7KHQ7(this.privateKeyAlgorithm);
        sJowARcXwM.HISPj7KHQ7(this.privateKey);
        C8829OooOOo0 oooOOo0 = this.attributes;
        if (oooOOo0 != null) {
            sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(false, 0, oooOOo0));
        }
        C8878eyd3OXAZgV eyd3oxazgv = this.publicKey;
        if (eyd3oxazgv != null) {
            sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(false, 1, eyd3oxazgv));
        }
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final C8829OooOOo0 OooO00o() {
        return this.attributes;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0oooOo.OooOO0, oOOO0O0O.oO0oooOo.o000oOoO] */
    public final o000oOoO OooO0OO() {
        return new C8821OooOO0(this.privateKey.o0000OO0);
    }

    public final HISPj7KHQ7 OooO0Oo() {
        return this.privateKeyAlgorithm;
    }

    public final boolean OooO0o() {
        return this.publicKey != null;
    }

    public final C8878eyd3OXAZgV OooO0o0() {
        return this.publicKey;
    }

    public final C8825OooOOO0 OooO0oO() {
        return C8825OooOOO0.OooO0oo(this.privateKey.o0000OO0);
    }
}
