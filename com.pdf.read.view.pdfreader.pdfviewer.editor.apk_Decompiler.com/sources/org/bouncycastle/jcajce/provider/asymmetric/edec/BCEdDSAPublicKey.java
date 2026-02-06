package org.bouncycastle.jcajce.provider.asymmetric.edec;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oOO0000.HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.ooooOOo0.C10032HISPj7KHQ7;
import oOOO0O0O.ooooOOo0.C10033OooO;
import oOOO0O0O.ooooOOo0.C10043OooOO0O;
import org.bouncycastle.jcajce.interfaces.EdDSAPublicKey;

public class BCEdDSAPublicKey implements EdDSAPublicKey {
    static final long serialVersionUID = 1;
    transient C10032HISPj7KHQ7 eddsaPublicKey;

    public BCEdDSAPublicKey(OooOOO oooOOO) {
        populateFromPubKeyInfo(oooOOO);
    }

    private void populateFromPubKeyInfo(OooOOO oooOOO) {
        C10032HISPj7KHQ7 oooO;
        byte[] OooOOO = oooOOO.OooO0Oo().OooOOO();
        if (HISPj7KHQ7.DxDJysLV5r.OooO0oO(oooOOO.OooO00o().OooO00o())) {
            if (OooOOO.length == 57) {
                oooO = new C10043OooOO0O(OooOOO, 0);
            } else {
                throw new IllegalArgumentException("'buf' must have length 57");
            }
        } else if (OooOOO.length == 32) {
            oooO = new C10033OooO(OooOOO, 0);
        } else {
            throw new IllegalArgumentException("'buf' must have length 32");
        }
        this.eddsaPublicKey = oooO;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        populateFromPubKeyInfo(OooOOO.OooO0OO((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public C10032HISPj7KHQ7 engineGetKeyParameters() {
        return this.eddsaPublicKey;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PublicKey)) {
            return false;
        }
        return Arrays.equals(((PublicKey) obj).getEncoded(), getEncoded());
    }

    public String getAlgorithm() {
        return this.eddsaPublicKey instanceof C10043OooOO0O ? "Ed448" : "Ed25519";
    }

    public byte[] getEncoded() {
        if (this.eddsaPublicKey instanceof C10043OooOO0O) {
            byte[] bArr = oOOO0O0O.oOO0O0.HISPj7KHQ7.eyd3OXAZgV;
            byte[] bArr2 = new byte[(bArr.length + 57)];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            ((C10043OooOO0O) this.eddsaPublicKey).HISPj7KHQ7(bArr.length, bArr2);
            return bArr2;
        }
        byte[] bArr3 = oOOO0O0O.oOO0O0.HISPj7KHQ7.DxDJysLV5r;
        byte[] bArr4 = new byte[(bArr3.length + 32)];
        System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
        ((C10033OooO) this.eddsaPublicKey).HISPj7KHQ7(bArr3.length, bArr4);
        return bArr4;
    }

    public String getFormat() {
        return "X.509";
    }

    public byte[] getPointEncoding() {
        C10032HISPj7KHQ7 hISPj7KHQ7 = this.eddsaPublicKey;
        return hISPj7KHQ7 instanceof C10043OooOO0O ? ((C10043OooOO0O) hISPj7KHQ7).getEncoded() : ((C10033OooO) hISPj7KHQ7).getEncoded();
    }

    public int hashCode() {
        return C3607eyd3OXAZgV.OooOoO(getEncoded());
    }

    public String toString() {
        return C8259OooOO0O.OoooOOo("Public Key", getAlgorithm(), this.eddsaPublicKey);
    }

    public BCEdDSAPublicKey(C10032HISPj7KHQ7 hISPj7KHQ7) {
        this.eddsaPublicKey = hISPj7KHQ7;
    }

    public BCEdDSAPublicKey(byte[] bArr, byte[] bArr2) throws InvalidKeySpecException {
        C10032HISPj7KHQ7 oooO;
        int length = bArr.length;
        if (C8259OooOO0O.o000oOoO(bArr, bArr2)) {
            if (bArr2.length - length == 57) {
                oooO = new C10043OooOO0O(bArr2, length);
            } else if (bArr2.length - length == 32) {
                oooO = new C10033OooO(bArr2, length);
            } else {
                throw new InvalidKeySpecException("raw key data not recognised");
            }
            this.eddsaPublicKey = oooO;
            return;
        }
        throw new InvalidKeySpecException("raw key data not recognised");
    }
}
