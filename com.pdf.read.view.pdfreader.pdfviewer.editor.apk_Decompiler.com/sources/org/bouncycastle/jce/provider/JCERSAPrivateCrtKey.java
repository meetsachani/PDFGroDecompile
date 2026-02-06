package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.oO0oooOo.C8854OoooO;
import oOOO0O0O.oOO000oo.BsUTWEAMAI;
import oOOO0O0O.oOO000oo.DxDJysLV5r;
import oOOO0O0O.oOO000oo.R7N8DF4OVS;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOOO00oO.OooO00o;
import oOOO0O0O.ooooOOo0.C10052OooOo0;
import oOOO0O0O.ooooOOo0.C10053OooOo0O;

public class JCERSAPrivateCrtKey extends JCERSAPrivateKey implements RSAPrivateCrtKey {
    static final long serialVersionUID = 7834723820638524718L;
    private BigInteger crtCoefficient;
    private BigInteger primeExponentP;
    private BigInteger primeExponentQ;
    private BigInteger primeP;
    private BigInteger primeQ;
    private BigInteger publicExponent;

    public JCERSAPrivateCrtKey(RSAPrivateCrtKey rSAPrivateCrtKey) {
        this.modulus = rSAPrivateCrtKey.getModulus();
        this.publicExponent = rSAPrivateCrtKey.getPublicExponent();
        this.privateExponent = rSAPrivateCrtKey.getPrivateExponent();
        this.primeP = rSAPrivateCrtKey.getPrimeP();
        this.primeQ = rSAPrivateCrtKey.getPrimeQ();
        this.primeExponentP = rSAPrivateCrtKey.getPrimeExponentP();
        this.primeExponentQ = rSAPrivateCrtKey.getPrimeExponentQ();
        this.crtCoefficient = rSAPrivateCrtKey.getCrtCoefficient();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RSAPrivateCrtKey)) {
            return false;
        }
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) obj;
        return getModulus().equals(rSAPrivateCrtKey.getModulus()) && getPublicExponent().equals(rSAPrivateCrtKey.getPublicExponent()) && getPrivateExponent().equals(rSAPrivateCrtKey.getPrivateExponent()) && getPrimeP().equals(rSAPrivateCrtKey.getPrimeP()) && getPrimeQ().equals(rSAPrivateCrtKey.getPrimeQ()) && getPrimeExponentP().equals(rSAPrivateCrtKey.getPrimeExponentP()) && getPrimeExponentQ().equals(rSAPrivateCrtKey.getPrimeExponentQ()) && getCrtCoefficient().equals(rSAPrivateCrtKey.getCrtCoefficient());
    }

    public BigInteger getCrtCoefficient() {
        return this.crtCoefficient;
    }

    public byte[] getEncoded() {
        return Wja3o2vx62.OooOoo(new HISPj7KHQ7(DxDJysLV5r.OooOo, C8854OoooO.o0000OO0), new R7N8DF4OVS(getModulus(), getPublicExponent(), getPrivateExponent(), getPrimeP(), getPrimeQ(), getPrimeExponentP(), getPrimeExponentQ(), getCrtCoefficient()));
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public BigInteger getPrimeExponentP() {
        return this.primeExponentP;
    }

    public BigInteger getPrimeExponentQ() {
        return this.primeExponentQ;
    }

    public BigInteger getPrimeP() {
        return this.primeP;
    }

    public BigInteger getPrimeQ() {
        return this.primeQ;
    }

    public BigInteger getPublicExponent() {
        return this.publicExponent;
    }

    public int hashCode() {
        return (getModulus().hashCode() ^ getPublicExponent().hashCode()) ^ getPrivateExponent().hashCode();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("RSA Private CRT Key");
        String Wja3o2vx62 = OooO00o.Wja3o2vx62();
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("            modulus: ");
        stringBuffer.append(getModulus().toString(16));
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("    public exponent: ");
        stringBuffer.append(getPublicExponent().toString(16));
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("   private exponent: ");
        stringBuffer.append(getPrivateExponent().toString(16));
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("             primeP: ");
        stringBuffer.append(getPrimeP().toString(16));
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("             primeQ: ");
        stringBuffer.append(getPrimeQ().toString(16));
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("     primeExponentP: ");
        stringBuffer.append(getPrimeExponentP().toString(16));
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("     primeExponentQ: ");
        stringBuffer.append(getPrimeExponentQ().toString(16));
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("     crtCoefficient: ");
        stringBuffer.append(getCrtCoefficient().toString(16));
        stringBuffer.append(Wja3o2vx62);
        return stringBuffer.toString();
    }

    public JCERSAPrivateCrtKey(RSAPrivateCrtKeySpec rSAPrivateCrtKeySpec) {
        this.modulus = rSAPrivateCrtKeySpec.getModulus();
        this.publicExponent = rSAPrivateCrtKeySpec.getPublicExponent();
        this.privateExponent = rSAPrivateCrtKeySpec.getPrivateExponent();
        this.primeP = rSAPrivateCrtKeySpec.getPrimeP();
        this.primeQ = rSAPrivateCrtKeySpec.getPrimeQ();
        this.primeExponentP = rSAPrivateCrtKeySpec.getPrimeExponentP();
        this.primeExponentQ = rSAPrivateCrtKeySpec.getPrimeExponentQ();
        this.crtCoefficient = rSAPrivateCrtKeySpec.getCrtCoefficient();
    }

    public JCERSAPrivateCrtKey(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        this(R7N8DF4OVS.OooO0Oo(bsUTWEAMAI.OooO0oO()));
    }

    public JCERSAPrivateCrtKey(R7N8DF4OVS r7n8df4ovs) {
        this.modulus = r7n8df4ovs.OooO0o0();
        this.publicExponent = r7n8df4ovs.OooO();
        this.privateExponent = r7n8df4ovs.OooO0oo();
        this.primeP = r7n8df4ovs.OooO0o();
        this.primeQ = r7n8df4ovs.OooO0oO();
        this.primeExponentP = r7n8df4ovs.OooO0O0();
        this.primeExponentQ = r7n8df4ovs.OooO0OO();
        this.crtCoefficient = r7n8df4ovs.OooO00o();
    }

    public JCERSAPrivateCrtKey(C10053OooOo0O oooOo0O) {
        super((C10052OooOo0) oooOo0O);
        this.publicExponent = oooOo0O.R7N8DF4OVS();
        this.primeP = oooOo0O.BsUTWEAMAI();
        this.primeQ = oooOo0O.cWbN6pumKk();
        this.primeExponentP = oooOo0O.eyd3OXAZgV();
        this.primeExponentQ = oooOo0O.DxDJysLV5r();
        this.crtCoefficient = oooOo0O.SJowARcXwM();
    }
}
