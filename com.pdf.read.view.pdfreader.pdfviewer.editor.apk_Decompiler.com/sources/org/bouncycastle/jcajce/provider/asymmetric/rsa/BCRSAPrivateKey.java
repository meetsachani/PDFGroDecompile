package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateKey;
import java.security.spec.RSAPrivateKeySpec;
import java.util.Enumeration;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO000oo.DxDJysLV5r;
import oOOO0O0O.oOO000oo.R7N8DF4OVS;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO0O0OO.BsUTWEAMAI;
import oOOO0O0O.oOO0OO.Wja3o2vx62;
import oOOO0O0O.oOOO00oO.C9190BsUTWEAMAI;
import oOOO0O0O.oOOO00oO.OooO00o;
import oOOO0O0O.ooooOOo0.C10052OooOo0;

public class BCRSAPrivateKey implements RSAPrivateKey, Wja3o2vx62 {
    private static BigInteger ZERO = BigInteger.valueOf(0);
    static final long serialVersionUID = 5110188922551353628L;
    protected transient HISPj7KHQ7 algorithmIdentifier;
    private byte[] algorithmIdentifierEnc;
    protected transient BsUTWEAMAI attrCarrier = new BsUTWEAMAI();
    protected BigInteger modulus;
    protected BigInteger privateExponent;
    protected transient C10052OooOo0 rsaPrivateKey;

    public BCRSAPrivateKey(RSAPrivateKey rSAPrivateKey) {
        HISPj7KHQ7 hISPj7KHQ7 = BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER;
        this.algorithmIdentifierEnc = getEncoding(hISPj7KHQ7);
        this.algorithmIdentifier = hISPj7KHQ7;
        this.modulus = rSAPrivateKey.getModulus();
        this.privateExponent = rSAPrivateKey.getPrivateExponent();
        this.rsaPrivateKey = new C10052OooOo0(true, this.modulus, this.privateExponent);
    }

    private static byte[] getEncoding(HISPj7KHQ7 hISPj7KHQ7) {
        try {
            return hISPj7KHQ7.getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        if (this.algorithmIdentifierEnc == null) {
            this.algorithmIdentifierEnc = getEncoding(BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER);
        }
        this.algorithmIdentifier = HISPj7KHQ7.OooO0O0(this.algorithmIdentifierEnc);
        this.attrCarrier = new BsUTWEAMAI();
        this.rsaPrivateKey = new C10052OooOo0(true, this.modulus, this.privateExponent);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
    }

    public C10052OooOo0 engineGetKeyParameters() {
        return this.rsaPrivateKey;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RSAPrivateKey)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        RSAPrivateKey rSAPrivateKey = (RSAPrivateKey) obj;
        return getModulus().equals(rSAPrivateKey.getModulus()) && getPrivateExponent().equals(rSAPrivateKey.getPrivateExponent());
    }

    public String getAlgorithm() {
        return this.algorithmIdentifier.OooO00o().OooO0oO(DxDJysLV5r.OooOoO) ? "RSASSA-PSS" : "RSA";
    }

    public C8877cWbN6pumKk getBagAttribute(C8812OooO oooO) {
        return this.attrCarrier.getBagAttribute(oooO);
    }

    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    public byte[] getEncoded() {
        HISPj7KHQ7 hISPj7KHQ7 = this.algorithmIdentifier;
        BigInteger modulus2 = getModulus();
        BigInteger bigInteger = ZERO;
        BigInteger privateExponent2 = getPrivateExponent();
        BigInteger bigInteger2 = ZERO;
        return oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo(hISPj7KHQ7, new R7N8DF4OVS(modulus2, bigInteger, privateExponent2, bigInteger2, bigInteger2, bigInteger2, bigInteger2, bigInteger2));
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public BigInteger getModulus() {
        return this.modulus;
    }

    public BigInteger getPrivateExponent() {
        return this.privateExponent;
    }

    public int hashCode() {
        return getModulus().hashCode() ^ getPrivateExponent().hashCode();
    }

    public void setBagAttribute(C8812OooO oooO, C8877cWbN6pumKk cwbn6pumkk) {
        this.attrCarrier.setBagAttribute(oooO, cwbn6pumkk);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("RSA Private Key [");
        String Wja3o2vx62 = OooO00o.Wja3o2vx62();
        BigInteger modulus2 = getModulus();
        int i = oOOO0O0O.oOO0O0O.HISPj7KHQ7.HISPj7KHQ7;
        stringBuffer.append(new C9190BsUTWEAMAI(modulus2.toByteArray()).toString());
        stringBuffer.append("],[]");
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("            modulus: ");
        stringBuffer.append(getModulus().toString(16));
        stringBuffer.append(Wja3o2vx62);
        return stringBuffer.toString();
    }

    public BCRSAPrivateKey(RSAPrivateKeySpec rSAPrivateKeySpec) {
        HISPj7KHQ7 hISPj7KHQ7 = BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER;
        this.algorithmIdentifierEnc = getEncoding(hISPj7KHQ7);
        this.algorithmIdentifier = hISPj7KHQ7;
        this.modulus = rSAPrivateKeySpec.getModulus();
        this.privateExponent = rSAPrivateKeySpec.getPrivateExponent();
        this.rsaPrivateKey = new C10052OooOo0(true, this.modulus, this.privateExponent);
    }

    public BCRSAPrivateKey(HISPj7KHQ7 hISPj7KHQ7, R7N8DF4OVS r7n8df4ovs) {
        HISPj7KHQ7 hISPj7KHQ72 = BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER;
        this.algorithmIdentifierEnc = getEncoding(hISPj7KHQ72);
        this.algorithmIdentifier = hISPj7KHQ72;
        this.algorithmIdentifier = hISPj7KHQ7;
        this.algorithmIdentifierEnc = getEncoding(hISPj7KHQ7);
        this.modulus = r7n8df4ovs.OooO0o0();
        this.privateExponent = r7n8df4ovs.OooO0oo();
        this.rsaPrivateKey = new C10052OooOo0(true, this.modulus, this.privateExponent);
    }

    public BCRSAPrivateKey(HISPj7KHQ7 hISPj7KHQ7, C10052OooOo0 oooOo0) {
        HISPj7KHQ7 hISPj7KHQ72 = BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER;
        this.algorithmIdentifierEnc = getEncoding(hISPj7KHQ72);
        this.algorithmIdentifier = hISPj7KHQ72;
        this.algorithmIdentifier = hISPj7KHQ7;
        this.algorithmIdentifierEnc = getEncoding(hISPj7KHQ7);
        this.modulus = oooOo0.Wja3o2vx62();
        this.privateExponent = oooOo0.HISPj7KHQ7();
        this.rsaPrivateKey = oooOo0;
    }

    public BCRSAPrivateKey(C10052OooOo0 oooOo0) {
        HISPj7KHQ7 hISPj7KHQ7 = BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER;
        this.algorithmIdentifierEnc = getEncoding(hISPj7KHQ7);
        this.algorithmIdentifier = hISPj7KHQ7;
        this.modulus = oooOo0.Wja3o2vx62();
        this.privateExponent = oooOo0.HISPj7KHQ7();
        this.rsaPrivateKey = oooOo0;
    }
}
