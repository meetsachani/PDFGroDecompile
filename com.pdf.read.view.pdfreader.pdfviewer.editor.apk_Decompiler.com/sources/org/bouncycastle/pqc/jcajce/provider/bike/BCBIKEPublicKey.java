package org.bouncycastle.pqc.jcajce.provider.bike;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOO.HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO0oOoo.C9151Wja3o2vx62;
import oOOO0O0O.ooooO0O0.BsUTWEAMAI;
import org.bouncycastle.pqc.jcajce.interfaces.BIKEKey;

public class BCBIKEPublicKey implements PublicKey, BIKEKey {
    private static final long serialVersionUID = 1;
    private transient BsUTWEAMAI params;

    public BCBIKEPublicKey(OooOOO oooOOO) throws IOException {
        init(oooOOO);
    }

    private void init(OooOOO oooOOO) throws IOException {
        this.params = (BsUTWEAMAI) C9151Wja3o2vx62.HISPj7KHQ7(oooOOO);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        init(OooOOO.OooO0OO((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCBIKEPublicKey) {
            return Arrays.equals(C3607eyd3OXAZgV.OooO0o(this.params.o0000OO), C3607eyd3OXAZgV.OooO0o(((BCBIKEPublicKey) obj).params.o0000OO));
        }
        return false;
    }

    public final String getAlgorithm() {
        return "BIKE";
    }

    public byte[] getEncoded() {
        try {
            return C8275HISPj7KHQ7.OooOo0(this.params).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "X.509";
    }

    public BsUTWEAMAI getKeyParams() {
        return this.params;
    }

    public HISPj7KHQ7 getParameterSpec() {
        return HISPj7KHQ7.HISPj7KHQ7(this.params.HISPj7KHQ7().HISPj7KHQ7());
    }

    public int hashCode() {
        return C3607eyd3OXAZgV.OooOoO(C3607eyd3OXAZgV.OooO0o(this.params.o0000OO));
    }

    public BCBIKEPublicKey(BsUTWEAMAI bsUTWEAMAI) {
        this.params = bsUTWEAMAI;
    }
}
