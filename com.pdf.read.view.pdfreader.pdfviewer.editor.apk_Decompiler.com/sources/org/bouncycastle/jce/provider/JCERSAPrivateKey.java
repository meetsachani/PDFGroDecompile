package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateKey;
import java.security.spec.RSAPrivateKeySpec;
import java.util.Enumeration;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8854OoooO;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO000oo.DxDJysLV5r;
import oOOO0O0O.oOO000oo.R7N8DF4OVS;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO0O0OO.BsUTWEAMAI;
import oOOO0O0O.oOO0OO.Wja3o2vx62;
import oOOO0O0O.ooooOOo0.C10052OooOo0;

public class JCERSAPrivateKey implements RSAPrivateKey, Wja3o2vx62 {
    private static BigInteger ZERO = BigInteger.valueOf(0);
    static final long serialVersionUID = 5110188922551353628L;
    private transient BsUTWEAMAI attrCarrier = new BsUTWEAMAI();
    protected BigInteger modulus;
    protected BigInteger privateExponent;

    public JCERSAPrivateKey() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.modulus = (BigInteger) objectInputStream.readObject();
        BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI();
        this.attrCarrier = bsUTWEAMAI;
        bsUTWEAMAI.HISPj7KHQ7(objectInputStream);
        this.privateExponent = (BigInteger) objectInputStream.readObject();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(this.modulus);
        this.attrCarrier.Wja3o2vx62(objectOutputStream);
        objectOutputStream.writeObject(this.privateExponent);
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
        return "RSA";
    }

    public C8877cWbN6pumKk getBagAttribute(C8812OooO oooO) {
        return this.attrCarrier.getBagAttribute(oooO);
    }

    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    public byte[] getEncoded() {
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(DxDJysLV5r.OooOo, C8854OoooO.o0000OO0);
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

    public JCERSAPrivateKey(RSAPrivateKey rSAPrivateKey) {
        this.modulus = rSAPrivateKey.getModulus();
        this.privateExponent = rSAPrivateKey.getPrivateExponent();
    }

    public JCERSAPrivateKey(RSAPrivateKeySpec rSAPrivateKeySpec) {
        this.modulus = rSAPrivateKeySpec.getModulus();
        this.privateExponent = rSAPrivateKeySpec.getPrivateExponent();
    }

    public JCERSAPrivateKey(C10052OooOo0 oooOo0) {
        this.modulus = oooOo0.Wja3o2vx62();
        this.privateExponent = oooOo0.HISPj7KHQ7();
    }
}
