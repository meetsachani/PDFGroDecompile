package oOOO0O0O.oOO000oo;

import java.math.BigInteger;
import java.util.Enumeration;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;

public final class R7N8DF4OVS extends C8817OooO0o {
    private BigInteger coefficient;
    private BigInteger exponent1;
    private BigInteger exponent2;
    private BigInteger modulus;
    private C8827OooOOOo otherPrimeInfos = null;
    private BigInteger prime1;
    private BigInteger prime2;
    private BigInteger privateExponent;
    private BigInteger publicExponent;
    private BigInteger version = BigInteger.valueOf(0);

    public R7N8DF4OVS(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8) {
        this.modulus = bigInteger;
        this.publicExponent = bigInteger2;
        this.privateExponent = bigInteger3;
        this.prime1 = bigInteger4;
        this.prime2 = bigInteger5;
        this.exponent1 = bigInteger6;
        this.exponent2 = bigInteger7;
        this.coefficient = bigInteger8;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.oOO000oo.R7N8DF4OVS, java.lang.Object] */
    public static R7N8DF4OVS OooO0Oo(C8825OooOOO0 oooOOO0) {
        if (oooOOO0 == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(oooOOO0);
        ? obj = new Object();
        obj.otherPrimeInfos = null;
        Enumeration OooOOOo = OooOOO0.OooOOOo();
        C8816OooO0Oo oooO0Oo = (C8816OooO0Oo) OooOOOo.nextElement();
        int OooOOo = oooO0Oo.OooOOo();
        if (OooOOo < 0 || OooOOo > 1) {
            throw new IllegalArgumentException("wrong version for RSA private key");
        }
        obj.version = oooO0Oo.OooOOO0();
        obj.modulus = ((C8816OooO0Oo) OooOOOo.nextElement()).OooOOO0();
        obj.publicExponent = ((C8816OooO0Oo) OooOOOo.nextElement()).OooOOO0();
        obj.privateExponent = ((C8816OooO0Oo) OooOOOo.nextElement()).OooOOO0();
        obj.prime1 = ((C8816OooO0Oo) OooOOOo.nextElement()).OooOOO0();
        obj.prime2 = ((C8816OooO0Oo) OooOOOo.nextElement()).OooOOO0();
        obj.exponent1 = ((C8816OooO0Oo) OooOOOo.nextElement()).OooOOO0();
        obj.exponent2 = ((C8816OooO0Oo) OooOOOo.nextElement()).OooOOO0();
        obj.coefficient = ((C8816OooO0Oo) OooOOOo.nextElement()).OooOOO0();
        if (OooOOOo.hasMoreElements()) {
            obj.otherPrimeInfos = (C8827OooOOOo) OooOOOo.nextElement();
        }
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(10);
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo(this.version));
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo(this.modulus));
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo(this.publicExponent));
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo(this.privateExponent));
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo(this.prime1));
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo(this.prime2));
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo(this.exponent1));
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo(this.exponent2));
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo(this.coefficient));
        C8827OooOOOo oooOOOo = this.otherPrimeInfos;
        if (oooOOOo != null) {
            sJowARcXwM.HISPj7KHQ7(oooOOOo);
        }
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final BigInteger OooO() {
        return this.publicExponent;
    }

    public final BigInteger OooO00o() {
        return this.coefficient;
    }

    public final BigInteger OooO0O0() {
        return this.exponent1;
    }

    public final BigInteger OooO0OO() {
        return this.exponent2;
    }

    public final BigInteger OooO0o() {
        return this.prime1;
    }

    public final BigInteger OooO0o0() {
        return this.modulus;
    }

    public final BigInteger OooO0oO() {
        return this.prime2;
    }

    public final BigInteger OooO0oo() {
        return this.privateExponent;
    }
}
