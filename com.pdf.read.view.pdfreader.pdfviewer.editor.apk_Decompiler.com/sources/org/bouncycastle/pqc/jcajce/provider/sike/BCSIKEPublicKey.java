package org.bouncycastle.pqc.jcajce.provider.sike;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOO.OooO0o;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO0oOOo.C9131OooO0O0;
import oOOO0O0O.oOO0oOoo.C9151Wja3o2vx62;
import org.bouncycastle.pqc.jcajce.interfaces.SIKEKey;

public class BCSIKEPublicKey implements PublicKey, SIKEKey {
    private static final long serialVersionUID = 1;
    private transient C9131OooO0O0 params;

    public BCSIKEPublicKey(OooOOO oooOOO) throws IOException {
        init(oooOOO);
    }

    private void init(OooOOO oooOOO) throws IOException {
        this.params = (C9131OooO0O0) C9151Wja3o2vx62.HISPj7KHQ7(oooOOO);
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
        if (obj instanceof BCSIKEPublicKey) {
            return Arrays.equals(this.params.getEncoded(), ((BCSIKEPublicKey) obj).params.getEncoded());
        }
        return false;
    }

    public final String getAlgorithm() {
        return "SIKE";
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

    public C9131OooO0O0 getKeyParams() {
        return this.params;
    }

    public OooO0o getParameterSpec() {
        return OooO0o.HISPj7KHQ7(this.params.HISPj7KHQ7().HISPj7KHQ7());
    }

    public int hashCode() {
        return C3607eyd3OXAZgV.OooOoO(this.params.getEncoded());
    }

    public BCSIKEPublicKey(C9131OooO0O0 oooO0O0) {
        this.params = oooO0O0;
    }
}
