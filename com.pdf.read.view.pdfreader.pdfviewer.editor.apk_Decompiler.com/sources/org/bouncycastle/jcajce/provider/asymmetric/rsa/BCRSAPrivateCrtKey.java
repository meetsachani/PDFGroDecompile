package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import com.ironsource.d9;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.oOO000oo.R7N8DF4OVS;
import oOOO0O0O.oOO0O0O.HISPj7KHQ7;
import oOOO0O0O.oOO0O0OO.BsUTWEAMAI;
import oOOO0O0O.oOOO00oO.C9190BsUTWEAMAI;
import oOOO0O0O.oOOO00oO.OooO00o;
import oOOO0O0O.ooooOOo0.C10052OooOo0;
import oOOO0O0O.ooooOOo0.C10053OooOo0O;

public class BCRSAPrivateCrtKey extends BCRSAPrivateKey implements RSAPrivateCrtKey {
    static final long serialVersionUID = 7834723820638524718L;
    private BigInteger crtCoefficient;
    private BigInteger primeExponentP;
    private BigInteger primeExponentQ;
    private BigInteger primeP;
    private BigInteger primeQ;
    private BigInteger publicExponent;

    public BCRSAPrivateCrtKey(RSAPrivateCrtKey rSAPrivateCrtKey) {
        super((C10052OooOo0) new C10053OooOo0O(rSAPrivateCrtKey.getModulus(), rSAPrivateCrtKey.getPublicExponent(), rSAPrivateCrtKey.getPrivateExponent(), rSAPrivateCrtKey.getPrimeP(), rSAPrivateCrtKey.getPrimeQ(), rSAPrivateCrtKey.getPrimeExponentP(), rSAPrivateCrtKey.getPrimeExponentQ(), rSAPrivateCrtKey.getCrtCoefficient()));
        this.modulus = rSAPrivateCrtKey.getModulus();
        this.publicExponent = rSAPrivateCrtKey.getPublicExponent();
        this.privateExponent = rSAPrivateCrtKey.getPrivateExponent();
        this.primeP = rSAPrivateCrtKey.getPrimeP();
        this.primeQ = rSAPrivateCrtKey.getPrimeQ();
        this.primeExponentP = rSAPrivateCrtKey.getPrimeExponentP();
        this.primeExponentQ = rSAPrivateCrtKey.getPrimeExponentQ();
        this.crtCoefficient = rSAPrivateCrtKey.getCrtCoefficient();
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.attrCarrier = new BsUTWEAMAI();
        this.rsaPrivateKey = new C10053OooOo0O(getModulus(), getPublicExponent(), getPrivateExponent(), getPrimeP(), getPrimeQ(), getPrimeExponentP(), getPrimeExponentQ(), getCrtCoefficient());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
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
        return Wja3o2vx62.OooOoo(this.algorithmIdentifier, new R7N8DF4OVS(getModulus(), getPublicExponent(), getPrivateExponent(), getPrimeP(), getPrimeQ(), getPrimeExponentP(), getPrimeExponentQ(), getCrtCoefficient()));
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
        StringBuffer stringBuffer = new StringBuffer("RSA Private CRT Key [");
        String Wja3o2vx62 = OooO00o.Wja3o2vx62();
        BigInteger modulus = getModulus();
        int i = HISPj7KHQ7.HISPj7KHQ7;
        stringBuffer.append(new C9190BsUTWEAMAI(modulus.toByteArray()).toString());
        stringBuffer.append("],[");
        stringBuffer.append(new C9190BsUTWEAMAI(getPublicExponent().toByteArray(), 32).toString());
        stringBuffer.append(d9.i.e);
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("             modulus: ");
        stringBuffer.append(getModulus().toString(16));
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("     public exponent: ");
        stringBuffer.append(getPublicExponent().toString(16));
        stringBuffer.append(Wja3o2vx62);
        return stringBuffer.toString();
    }

    public BCRSAPrivateCrtKey(RSAPrivateCrtKeySpec rSAPrivateCrtKeySpec) {
        super((C10052OooOo0) new C10053OooOo0O(rSAPrivateCrtKeySpec.getModulus(), rSAPrivateCrtKeySpec.getPublicExponent(), rSAPrivateCrtKeySpec.getPrivateExponent(), rSAPrivateCrtKeySpec.getPrimeP(), rSAPrivateCrtKeySpec.getPrimeQ(), rSAPrivateCrtKeySpec.getPrimeExponentP(), rSAPrivateCrtKeySpec.getPrimeExponentQ(), rSAPrivateCrtKeySpec.getCrtCoefficient()));
        this.modulus = rSAPrivateCrtKeySpec.getModulus();
        this.publicExponent = rSAPrivateCrtKeySpec.getPublicExponent();
        this.privateExponent = rSAPrivateCrtKeySpec.getPrivateExponent();
        this.primeP = rSAPrivateCrtKeySpec.getPrimeP();
        this.primeQ = rSAPrivateCrtKeySpec.getPrimeQ();
        this.primeExponentP = rSAPrivateCrtKeySpec.getPrimeExponentP();
        this.primeExponentQ = rSAPrivateCrtKeySpec.getPrimeExponentQ();
        this.crtCoefficient = rSAPrivateCrtKeySpec.getCrtCoefficient();
    }

    public BCRSAPrivateCrtKey(oOOO0O0O.oOO000oo.BsUTWEAMAI bsUTWEAMAI) throws IOException {
        this(bsUTWEAMAI.OooO0Oo(), R7N8DF4OVS.OooO0Oo(bsUTWEAMAI.OooO0oO()));
    }

    public BCRSAPrivateCrtKey(R7N8DF4OVS r7n8df4ovs) {
        this(BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER, r7n8df4ovs);
    }

    public BCRSAPrivateCrtKey(oOOO0O0O.oOO00OOO.HISPj7KHQ7 hISPj7KHQ7, R7N8DF4OVS r7n8df4ovs) {
        super(hISPj7KHQ7, (C10052OooOo0) new C10053OooOo0O(r7n8df4ovs.OooO0o0(), r7n8df4ovs.OooO(), r7n8df4ovs.OooO0oo(), r7n8df4ovs.OooO0o(), r7n8df4ovs.OooO0oO(), r7n8df4ovs.OooO0O0(), r7n8df4ovs.OooO0OO(), r7n8df4ovs.OooO00o()));
        this.modulus = r7n8df4ovs.OooO0o0();
        this.publicExponent = r7n8df4ovs.OooO();
        this.privateExponent = r7n8df4ovs.OooO0oo();
        this.primeP = r7n8df4ovs.OooO0o();
        this.primeQ = r7n8df4ovs.OooO0oO();
        this.primeExponentP = r7n8df4ovs.OooO0O0();
        this.primeExponentQ = r7n8df4ovs.OooO0OO();
        this.crtCoefficient = r7n8df4ovs.OooO00o();
    }

    public BCRSAPrivateCrtKey(oOOO0O0O.oOO00OOO.HISPj7KHQ7 hISPj7KHQ7, C10053OooOo0O oooOo0O) {
        super(hISPj7KHQ7, (C10052OooOo0) oooOo0O);
        this.publicExponent = oooOo0O.R7N8DF4OVS();
        this.primeP = oooOo0O.BsUTWEAMAI();
        this.primeQ = oooOo0O.cWbN6pumKk();
        this.primeExponentP = oooOo0O.eyd3OXAZgV();
        this.primeExponentQ = oooOo0O.DxDJysLV5r();
        this.crtCoefficient = oooOo0O.SJowARcXwM();
    }

    public BCRSAPrivateCrtKey(C10053OooOo0O oooOo0O) {
        super((C10052OooOo0) oooOo0O);
        this.publicExponent = oooOo0O.R7N8DF4OVS();
        this.primeP = oooOo0O.BsUTWEAMAI();
        this.primeQ = oooOo0O.cWbN6pumKk();
        this.primeExponentP = oooOo0O.eyd3OXAZgV();
        this.primeExponentQ = oooOo0O.DxDJysLV5r();
        this.crtCoefficient = oooOo0O.SJowARcXwM();
    }
}
