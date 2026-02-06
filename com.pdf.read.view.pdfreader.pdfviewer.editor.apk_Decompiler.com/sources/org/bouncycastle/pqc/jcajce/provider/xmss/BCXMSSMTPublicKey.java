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
import oOOO0O0O.oOO0oo00.C9169OooOOO;

public class BCXMSSMTPublicKey implements PublicKey {
    private static final long serialVersionUID = 3230324130542413475L;
    private transient C9169OooOOO keyParams;
    private transient C8812OooO treeDigest;

    public BCXMSSMTPublicKey(C8812OooO oooO, C9169OooOOO oooOOO) {
        this.treeDigest = oooO;
        this.keyParams = oooOOO;
    }

    private void init(OooOOO oooOOO) throws IOException {
        C9169OooOOO oooOOO2 = (C9169OooOOO) C9151Wja3o2vx62.HISPj7KHQ7(oooOOO);
        this.keyParams = oooOOO2;
        this.treeDigest = C6887OooO0oo.OooOooo(oooOOO2.HISPj7KHQ7());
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
        if (!(obj instanceof BCXMSSMTPublicKey)) {
            return false;
        }
        BCXMSSMTPublicKey bCXMSSMTPublicKey = (BCXMSSMTPublicKey) obj;
        return this.treeDigest.OooO0oO(bCXMSSMTPublicKey.treeDigest) && Arrays.equals(this.keyParams.BsUTWEAMAI(), bCXMSSMTPublicKey.keyParams.BsUTWEAMAI());
    }

    public final String getAlgorithm() {
        return "XMSSMT";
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

    public int getLayers() {
        return this.keyParams.Wja3o2vx62().Wja3o2vx62();
    }

    public String getTreeDigest() {
        return C6887OooO0oo.Oooo00o(this.treeDigest);
    }

    public int hashCode() {
        return (C3607eyd3OXAZgV.OooOoO(this.keyParams.BsUTWEAMAI()) * 37) + this.treeDigest.hashCode();
    }

    public BCXMSSMTPublicKey(OooOOO oooOOO) throws IOException {
        init(oooOOO);
    }
}
