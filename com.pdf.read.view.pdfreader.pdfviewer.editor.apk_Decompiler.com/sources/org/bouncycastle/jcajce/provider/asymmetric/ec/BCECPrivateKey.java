package org.bouncycastle.jcajce.provider.asymmetric.ec;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import java.util.Enumeration;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oO0oooOo.C8878eyd3OXAZgV;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO00OOo.C8922OooO0o;
import oOOO0O0O.oOO00OOo.C8928cWbN6pumKk;
import oOOO0O0O.oOO0O0OO.BsUTWEAMAI;
import oOOO0O0O.oOO0O0o0.HISPj7KHQ7;
import oOOO0O0O.oOO0OO.Wja3o2vx62;
import oOOO0O0O.oOO0OOOO.DxDJysLV5r;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.ooooOOo0.C10038OooO0o;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class BCECPrivateKey implements ECPrivateKey, org.bouncycastle.jce.interfaces.ECPrivateKey, Wja3o2vx62 {
    static final long serialVersionUID = 994553197664784084L;
    private String algorithm = "EC";
    private transient BsUTWEAMAI attrCarrier = new BsUTWEAMAI();
    private transient HISPj7KHQ7 configuration;
    private transient BigInteger d;
    private transient ECParameterSpec ecSpec;
    private transient byte[] encoding;
    private transient C8878eyd3OXAZgV publicKey;
    private boolean withCompression;

    public BCECPrivateKey() {
    }

    private C8878eyd3OXAZgV getPublicKeyDetails(BCECPublicKey bCECPublicKey) {
        try {
            return OooOOO.OooO0OO(C8825OooOOO0.OooO0oo(bCECPublicKey.getEncoded())).OooO0Oo();
        } catch (IOException unused) {
            return null;
        }
    }

    private void populateFromPrivKeyInfo(oOOO0O0O.oOO000oo.BsUTWEAMAI bsUTWEAMAI) throws IOException {
        C8928cWbN6pumKk OooO00o = C8928cWbN6pumKk.OooO00o(bsUTWEAMAI.OooO0Oo().OooO0OO());
        this.ecSpec = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOOO(OooO00o, oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOo0o(this.configuration, OooO00o));
        C8825OooOOO0 OooO0oO = bsUTWEAMAI.OooO0oO();
        if (OooO0oO instanceof C8816OooO0Oo) {
            this.d = C8816OooO0Oo.OooOO0O(OooO0oO).OooOOO0();
            return;
        }
        oOOO0O0O.oOO00O00.HISPj7KHQ7 OooO00o2 = oOOO0O0O.oOO00O00.HISPj7KHQ7.OooO00o(OooO0oO);
        this.d = OooO00o2.OooO0O0();
        this.publicKey = OooO00o2.OooO0OO();
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.configuration = BouncyCastleProvider.CONFIGURATION;
        populateFromPrivKeyInfo(oOOO0O0O.oOO000oo.BsUTWEAMAI.OooO0O0(C8825OooOOO0.OooO0oo((byte[]) objectInputStream.readObject())));
        this.attrCarrier = new BsUTWEAMAI();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public DxDJysLV5r engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOOO0(eCParameterSpec) : ((oOOO0O0O.oOO0OOO.Wja3o2vx62) this.configuration).eyd3OXAZgV();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ECPrivateKey)) {
            return false;
        }
        byte[] encoded = getEncoded();
        byte[] encoded2 = ((ECPrivateKey) obj).getEncoded();
        if (encoded == null || encoded2 == null) {
            return false;
        }
        if (encoded != encoded2) {
            int length = encoded.length < encoded2.length ? encoded.length : encoded2.length;
            byte length2 = encoded.length ^ encoded2.length;
            for (int i = 0; i != length; i++) {
                length2 |= encoded[i] ^ encoded2[i];
            }
            while (length < encoded2.length) {
                byte b2 = encoded2[length];
                length2 |= b2 ^ (~b2);
                length++;
            }
            if (length2 != 0) {
                return false;
            }
        }
        return true;
    }

    public String getAlgorithm() {
        return this.algorithm;
    }

    public C8877cWbN6pumKk getBagAttribute(C8812OooO oooO) {
        return this.attrCarrier.getBagAttribute(oooO);
    }

    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    public BigInteger getD() {
        return this.d;
    }

    public byte[] getEncoded() {
        if (this.encoding == null) {
            C8928cWbN6pumKk OooOooo = C8275HISPj7KHQ7.OooOooo(this.ecSpec, this.withCompression);
            ECParameterSpec eCParameterSpec = this.ecSpec;
            int OooOo0 = eCParameterSpec == null ? C9591OooOO0o.OooOo0(this.configuration, (BigInteger) null, getS()) : C9591OooOO0o.OooOo0(this.configuration, eCParameterSpec.getOrder(), getS());
            try {
                this.encoding = new oOOO0O0O.oOO000oo.BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(C8922OooO0o.OooooOo, OooOooo), this.publicKey != null ? new oOOO0O0O.oOO00O00.HISPj7KHQ7(OooOo0, getS(), this.publicKey, OooOooo) : new oOOO0O0O.oOO00O00.HISPj7KHQ7(OooOo0, getS(), (C8878eyd3OXAZgV) null, OooOooo), (C8829OooOOo0) null, (byte[]) null).SJowARcXwM();
            } catch (IOException unused) {
                return null;
            }
        }
        return C3607eyd3OXAZgV.OooO0o(this.encoding);
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public DxDJysLV5r getParameters() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        if (eCParameterSpec == null) {
            return null;
        }
        return oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOOO0(eCParameterSpec);
    }

    public ECParameterSpec getParams() {
        return this.ecSpec;
    }

    public BigInteger getS() {
        return this.d;
    }

    public int hashCode() {
        return getD().hashCode() ^ engineGetSpec().hashCode();
    }

    public void setBagAttribute(C8812OooO oooO, C8877cWbN6pumKk cwbn6pumkk) {
        this.attrCarrier.setBagAttribute(oooO, cwbn6pumkk);
    }

    public void setPointFormat(String str) {
        this.withCompression = !"UNCOMPRESSED".equalsIgnoreCase(str);
    }

    public String toString() {
        return C9591OooOO0o.OooOooo("EC", this.d, engineGetSpec());
    }

    public BCECPrivateKey(String str, ECPrivateKeySpec eCPrivateKeySpec, HISPj7KHQ7 hISPj7KHQ7) {
        this.algorithm = str;
        this.d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
        this.configuration = hISPj7KHQ7;
    }

    public BCECPrivateKey(String str, oOOO0O0O.oOO000oo.BsUTWEAMAI bsUTWEAMAI, HISPj7KHQ7 hISPj7KHQ7) throws IOException {
        this.algorithm = str;
        this.configuration = hISPj7KHQ7;
        populateFromPrivKeyInfo(bsUTWEAMAI);
    }

    public BCECPrivateKey(String str, oOOO0O0O.oOO0OOOO.BsUTWEAMAI bsUTWEAMAI, HISPj7KHQ7 hISPj7KHQ7) {
        this.algorithm = str;
        throw null;
    }

    public BCECPrivateKey(String str, C10038OooO0o oooO0o, HISPj7KHQ7 hISPj7KHQ7) {
        this.algorithm = str;
        throw null;
    }

    public BCECPrivateKey(String str, C10038OooO0o oooO0o, BCECPublicKey bCECPublicKey, ECParameterSpec eCParameterSpec, HISPj7KHQ7 hISPj7KHQ7) {
        this.algorithm = str;
        throw null;
    }

    public BCECPrivateKey(String str, C10038OooO0o oooO0o, BCECPublicKey bCECPublicKey, DxDJysLV5r dxDJysLV5r, HISPj7KHQ7 hISPj7KHQ7) {
        this.algorithm = str;
        throw null;
    }

    public BCECPrivateKey(String str, BCECPrivateKey bCECPrivateKey) {
        this.algorithm = str;
        this.d = bCECPrivateKey.d;
        this.ecSpec = bCECPrivateKey.ecSpec;
        this.withCompression = bCECPrivateKey.withCompression;
        this.attrCarrier = bCECPrivateKey.attrCarrier;
        this.publicKey = bCECPrivateKey.publicKey;
        this.configuration = bCECPrivateKey.configuration;
    }

    public BCECPrivateKey(ECPrivateKey eCPrivateKey, HISPj7KHQ7 hISPj7KHQ7) {
        this.d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
        this.configuration = hISPj7KHQ7;
    }
}
