package org.bouncycastle.jcajce.provider.asymmetric.edec;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oOO0000.HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.ooooOOo0.C10032HISPj7KHQ7;
import oOOO0O0O.ooooOOo0.C10055OooOoO;
import oOOO0O0O.ooooOOo0.OooOo;
import org.bouncycastle.jcajce.interfaces.XDHPublicKey;

public class BCXDHPublicKey implements XDHPublicKey {
    static final long serialVersionUID = 1;
    transient C10032HISPj7KHQ7 xdhPublicKey;

    public BCXDHPublicKey(OooOOO oooOOO) {
        populateFromPubKeyInfo(oooOOO);
    }

    private void populateFromPubKeyInfo(OooOOO oooOOO) {
        C10032HISPj7KHQ7 oooOo;
        byte[] OooOOO = oooOOO.OooO0Oo().OooOOO();
        if (HISPj7KHQ7.Wja3o2vx62.OooO0oO(oooOOO.OooO00o().OooO00o())) {
            if (OooOOO.length == 56) {
                oooOo = new C10055OooOoO(OooOOO, 0);
            } else {
                throw new IllegalArgumentException("'buf' must have length 56");
            }
        } else if (OooOOO.length == 32) {
            oooOo = new OooOo(OooOOO, 0);
        } else {
            throw new IllegalArgumentException("'buf' must have length 32");
        }
        this.xdhPublicKey = oooOo;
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
        return this.xdhPublicKey;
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
        return this.xdhPublicKey instanceof C10055OooOoO ? "X448" : "X25519";
    }

    public byte[] getEncoded() {
        if (this.xdhPublicKey instanceof C10055OooOoO) {
            byte[] bArr = oOOO0O0O.oOO0O0.HISPj7KHQ7.HISPj7KHQ7;
            byte[] bArr2 = new byte[(bArr.length + 56)];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            ((C10055OooOoO) this.xdhPublicKey).HISPj7KHQ7(bArr.length, bArr2);
            return bArr2;
        }
        byte[] bArr3 = oOOO0O0O.oOO0O0.HISPj7KHQ7.Wja3o2vx62;
        byte[] bArr4 = new byte[(bArr3.length + 32)];
        System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
        ((OooOo) this.xdhPublicKey).HISPj7KHQ7(bArr3.length, bArr4);
        return bArr4;
    }

    public String getFormat() {
        return "X.509";
    }

    public BigInteger getU() {
        byte[] uEncoding = getUEncoding();
        if (uEncoding != null) {
            int length = uEncoding.length - 1;
            for (int i = 0; i < length; i++) {
                byte b2 = uEncoding[i];
                uEncoding[i] = uEncoding[length];
                uEncoding[length] = b2;
                length--;
            }
        }
        return new BigInteger(1, uEncoding);
    }

    public byte[] getUEncoding() {
        C10032HISPj7KHQ7 hISPj7KHQ7 = this.xdhPublicKey;
        return hISPj7KHQ7 instanceof C10055OooOoO ? ((C10055OooOoO) hISPj7KHQ7).getEncoded() : ((OooOo) hISPj7KHQ7).getEncoded();
    }

    public int hashCode() {
        return C3607eyd3OXAZgV.OooOoO(getEncoded());
    }

    public String toString() {
        return C8259OooOO0O.OoooOOo("Public Key", getAlgorithm(), this.xdhPublicKey);
    }

    public BCXDHPublicKey(C10032HISPj7KHQ7 hISPj7KHQ7) {
        this.xdhPublicKey = hISPj7KHQ7;
    }

    public BCXDHPublicKey(byte[] bArr, byte[] bArr2) throws InvalidKeySpecException {
        C10032HISPj7KHQ7 oooOo;
        int length = bArr.length;
        if (C8259OooOO0O.o000oOoO(bArr, bArr2)) {
            if (bArr2.length - length == 56) {
                oooOo = new C10055OooOoO(bArr2, length);
            } else if (bArr2.length - length == 32) {
                oooOo = new OooOo(bArr2, length);
            } else {
                throw new InvalidKeySpecException("raw key data not recognised");
            }
            this.xdhPublicKey = oooOo;
            return;
        }
        throw new InvalidKeySpecException("raw key data not recognised");
    }
}
