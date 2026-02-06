package org.bouncycastle.pqc.jcajce.provider.xmss;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;
import oOOO0O0O.oOO0oOoo.C9151Wja3o2vx62;
import oOOO0O0O.oOO0oo00.C9177OooOo00;

public class BCXMSSPublicKey implements PublicKey {
    private static final long serialVersionUID = -5617456225328969766L;
    private transient C9177OooOo00 keyParams;
    private transient C8812OooO treeDigest;

    public BCXMSSPublicKey(C8812OooO oooO, C9177OooOo00 oooOo00) {
        this.treeDigest = oooO;
        this.keyParams = oooOo00;
    }

    private void init(OooOOO oooOOO) throws IOException {
        C9177OooOo00 oooOo00 = (C9177OooOo00) C9151Wja3o2vx62.HISPj7KHQ7(oooOOO);
        this.keyParams = oooOo00;
        this.treeDigest = C6887OooO0oo.OooOooo(oooOo00.HISPj7KHQ7());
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
        if (obj instanceof BCXMSSPublicKey) {
            BCXMSSPublicKey bCXMSSPublicKey = (BCXMSSPublicKey) obj;
            try {
                return this.treeDigest.OooO0oO(bCXMSSPublicKey.treeDigest) && Arrays.equals(this.keyParams.getEncoded(), bCXMSSPublicKey.keyParams.getEncoded());
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final String getAlgorithm() {
        return "XMSS";
    }

    public byte[] getEncoded() {
        try {
            return C8275HISPj7KHQ7.OooOo0(this.keyParams).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "X.509";
    }

    public int getHeight() {
        return this.keyParams.Wja3o2vx62().HISPj7KHQ7();
    }

    public C8949eyd3OXAZgV getKeyParams() {
        return this.keyParams;
    }

    public String getTreeDigest() {
        return C6887OooO0oo.Oooo00o(this.treeDigest);
    }

    public int hashCode() {
        try {
            return (C3607eyd3OXAZgV.OooOoO(this.keyParams.getEncoded()) * 37) + this.treeDigest.hashCode();
        } catch (IOException unused) {
            return this.treeDigest.hashCode();
        }
    }

    public BCXMSSPublicKey(OooOOO oooOOO) throws IOException {
        init(oooOOO);
    }
}
