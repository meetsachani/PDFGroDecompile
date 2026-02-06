package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import com.ironsource.d9;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.oO0oooOo.C8854OoooO;
import oOOO0O0O.oOO000oo.DxDJysLV5r;
import oOOO0O0O.oOO000oo.cWbN6pumKk;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOOO00oO.C9190BsUTWEAMAI;
import oOOO0O0O.oOOO00oO.OooO00o;
import oOOO0O0O.ooooOOo0.C10052OooOo0;

public class BCRSAPublicKey implements RSAPublicKey {
    static final HISPj7KHQ7 DEFAULT_ALGORITHM_IDENTIFIER = new HISPj7KHQ7(DxDJysLV5r.OooOo, C8854OoooO.o0000OO0);
    static final long serialVersionUID = 2675817738516720772L;
    private transient HISPj7KHQ7 algorithmIdentifier;
    private BigInteger modulus;
    private BigInteger publicExponent;
    private transient C10052OooOo0 rsaPublicKey;

    public BCRSAPublicKey(RSAPublicKey rSAPublicKey) {
        this.algorithmIdentifier = DEFAULT_ALGORITHM_IDENTIFIER;
        this.modulus = rSAPublicKey.getModulus();
        this.publicExponent = rSAPublicKey.getPublicExponent();
        this.rsaPublicKey = new C10052OooOo0(false, this.modulus, this.publicExponent);
    }

    private void populateFromPublicKeyInfo(OooOOO oooOOO) {
        try {
            cWbN6pumKk OooO00o = cWbN6pumKk.OooO00o(oooOOO.OooO0o0());
            this.algorithmIdentifier = oooOOO.OooO00o();
            this.modulus = OooO00o.OooO0O0();
            this.publicExponent = OooO00o.OooO0OO();
            this.rsaPublicKey = new C10052OooOo0(false, this.modulus, this.publicExponent);
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in RSA public key");
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        try {
            this.algorithmIdentifier = HISPj7KHQ7.OooO0O0(objectInputStream.readObject());
        } catch (Exception unused) {
            this.algorithmIdentifier = DEFAULT_ALGORITHM_IDENTIFIER;
        }
        this.rsaPublicKey = new C10052OooOo0(false, this.modulus, this.publicExponent);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        if (!this.algorithmIdentifier.equals(DEFAULT_ALGORITHM_IDENTIFIER)) {
            objectOutputStream.writeObject(this.algorithmIdentifier.getEncoded());
        }
    }

    public C10052OooOo0 engineGetKeyParameters() {
        return this.rsaPublicKey;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RSAPublicKey)) {
            return false;
        }
        RSAPublicKey rSAPublicKey = (RSAPublicKey) obj;
        return getModulus().equals(rSAPublicKey.getModulus()) && getPublicExponent().equals(rSAPublicKey.getPublicExponent());
    }

    public String getAlgorithm() {
        return this.algorithmIdentifier.OooO00o().OooO0oO(DxDJysLV5r.OooOoO) ? "RSASSA-PSS" : "RSA";
    }

    public byte[] getEncoded() {
        return Wja3o2vx62.OooOooO(this.algorithmIdentifier, new cWbN6pumKk(getModulus(), getPublicExponent()));
    }

    public String getFormat() {
        return "X.509";
    }

    public BigInteger getModulus() {
        return this.modulus;
    }

    public BigInteger getPublicExponent() {
        return this.publicExponent;
    }

    public int hashCode() {
        return getModulus().hashCode() ^ getPublicExponent().hashCode();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("RSA Public Key [");
        String Wja3o2vx62 = OooO00o.Wja3o2vx62();
        BigInteger modulus2 = getModulus();
        int i = oOOO0O0O.oOO0O0O.HISPj7KHQ7.HISPj7KHQ7;
        stringBuffer.append(new C9190BsUTWEAMAI(modulus2.toByteArray()).toString());
        stringBuffer.append("],[");
        stringBuffer.append(new C9190BsUTWEAMAI(getPublicExponent().toByteArray(), 32).toString());
        stringBuffer.append(d9.i.e);
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("        modulus: ");
        stringBuffer.append(getModulus().toString(16));
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("public exponent: ");
        stringBuffer.append(getPublicExponent().toString(16));
        stringBuffer.append(Wja3o2vx62);
        return stringBuffer.toString();
    }

    public BCRSAPublicKey(RSAPublicKeySpec rSAPublicKeySpec) {
        this.algorithmIdentifier = DEFAULT_ALGORITHM_IDENTIFIER;
        this.modulus = rSAPublicKeySpec.getModulus();
        this.publicExponent = rSAPublicKeySpec.getPublicExponent();
        this.rsaPublicKey = new C10052OooOo0(false, this.modulus, this.publicExponent);
    }

    public BCRSAPublicKey(HISPj7KHQ7 hISPj7KHQ7, C10052OooOo0 oooOo0) {
        this.algorithmIdentifier = hISPj7KHQ7;
        this.modulus = oooOo0.Wja3o2vx62();
        this.publicExponent = oooOo0.HISPj7KHQ7();
        this.rsaPublicKey = oooOo0;
    }

    public BCRSAPublicKey(OooOOO oooOOO) {
        populateFromPublicKeyInfo(oooOOO);
    }

    public BCRSAPublicKey(C10052OooOo0 oooOo0) {
        this(DEFAULT_ALGORITHM_IDENTIFIER, oooOo0);
    }
}
