package org.bouncycastle.jcajce.provider.asymmetric.edec;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oOO0000.HISPj7KHQ7;
import oOOO0O0O.oOO000oo.BsUTWEAMAI;
import oOOO0O0O.oOO00oOo.C8966eyd3OXAZgV;
import oOOO0O0O.oOOO00oO.cWbN6pumKk;
import oOOO0O0O.ooooOOo0.C10032HISPj7KHQ7;
import oOOO0O0O.ooooOOo0.C10041OooO0oo;
import oOOO0O0O.ooooOOo0.C10042OooOO0;
import org.bouncycastle.jcajce.interfaces.EdDSAPrivateKey;
import org.bouncycastle.jcajce.interfaces.EdDSAPublicKey;

public class BCEdDSAPrivateKey implements EdDSAPrivateKey {
    static final long serialVersionUID = 1;
    private final byte[] attributes;
    transient C10032HISPj7KHQ7 eddsaPrivateKey;
    private final boolean hasPublicKey;

    public BCEdDSAPrivateKey(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        this.hasPublicKey = bsUTWEAMAI.OooO0o();
        this.attributes = bsUTWEAMAI.OooO00o() != null ? bsUTWEAMAI.OooO00o().getEncoded() : null;
        populateFromPrivateKeyInfo(bsUTWEAMAI);
    }

    private void populateFromPrivateKeyInfo(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        byte[] bArr = C8821OooOO0.OooOO0O(bsUTWEAMAI.OooO0oO()).o0000OO0;
        this.eddsaPrivateKey = HISPj7KHQ7.DxDJysLV5r.OooO0oO(bsUTWEAMAI.OooO0Oo().OooO00o()) ? new C10042OooOO0(bArr) : new C10041OooO0oo(bArr);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        populateFromPrivateKeyInfo(BsUTWEAMAI.OooO0O0((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public C10032HISPj7KHQ7 engineGetKeyParameters() {
        return this.eddsaPrivateKey;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PrivateKey)) {
            return false;
        }
        return Arrays.equals(((PrivateKey) obj).getEncoded(), getEncoded());
    }

    public String getAlgorithm() {
        return this.eddsaPrivateKey instanceof C10042OooOO0 ? "Ed448" : "Ed25519";
    }

    public byte[] getEncoded() {
        try {
            C8829OooOOo0 OooOO0o = C8829OooOOo0.OooOO0o(this.attributes);
            BsUTWEAMAI HISPj7KHQ7 = C8966eyd3OXAZgV.HISPj7KHQ7(this.eddsaPrivateKey, OooOO0o);
            return (!this.hasPublicKey || cWbN6pumKk.Wja3o2vx62("org.bouncycastle.pkcs8.v1_info_only")) ? new BsUTWEAMAI(HISPj7KHQ7.OooO0Oo(), HISPj7KHQ7.OooO0oO(), OooOO0o, (byte[]) null).getEncoded() : HISPj7KHQ7.getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public EdDSAPublicKey getPublicKey() {
        C10032HISPj7KHQ7 hISPj7KHQ7 = this.eddsaPrivateKey;
        return hISPj7KHQ7 instanceof C10042OooOO0 ? new BCEdDSAPublicKey((C10032HISPj7KHQ7) ((C10042OooOO0) hISPj7KHQ7).HISPj7KHQ7()) : new BCEdDSAPublicKey((C10032HISPj7KHQ7) ((C10041OooO0oo) hISPj7KHQ7).HISPj7KHQ7());
    }

    public int hashCode() {
        return C3607eyd3OXAZgV.OooOoO(getEncoded());
    }

    public String toString() {
        C10032HISPj7KHQ7 hISPj7KHQ7 = this.eddsaPrivateKey;
        return C8259OooOO0O.OoooOOo("Private Key", getAlgorithm(), hISPj7KHQ7 instanceof C10042OooOO0 ? ((C10042OooOO0) hISPj7KHQ7).HISPj7KHQ7() : ((C10041OooO0oo) hISPj7KHQ7).HISPj7KHQ7());
    }

    public BCEdDSAPrivateKey(C10032HISPj7KHQ7 hISPj7KHQ7) {
        this.hasPublicKey = true;
        this.attributes = null;
        this.eddsaPrivateKey = hISPj7KHQ7;
    }
}
