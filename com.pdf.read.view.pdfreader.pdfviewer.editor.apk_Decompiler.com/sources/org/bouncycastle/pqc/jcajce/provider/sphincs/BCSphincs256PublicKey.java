package org.bouncycastle.pqc.jcajce.provider.sphincs;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;
import oOOO0O0O.oOO0o0Oo.OooO00o;
import oOOO0O0O.oOO0o0Oo.cWbN6pumKk;
import oOOO0O0O.oOO0oOo.C9140eyd3OXAZgV;
import oOOO0O0O.oOO0oOoo.C9151Wja3o2vx62;
import org.bouncycastle.pqc.jcajce.interfaces.SPHINCSKey;

public class BCSphincs256PublicKey implements PublicKey, SPHINCSKey {
    private static final long serialVersionUID = 1;
    private transient C9140eyd3OXAZgV params;
    private transient C8812OooO treeDigest;

    public BCSphincs256PublicKey(C8812OooO oooO, C9140eyd3OXAZgV eyd3oxazgv) {
        this.treeDigest = oooO;
        this.params = eyd3oxazgv;
    }

    private void init(OooOOO oooOOO) throws IOException {
        this.treeDigest = OooO00o.OooO00o(oooOOO.OooO00o().OooO0OO()).OooO0O0().OooO00o();
        this.params = (C9140eyd3OXAZgV) C9151Wja3o2vx62.HISPj7KHQ7(oooOOO);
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
        if (!(obj instanceof BCSphincs256PublicKey)) {
            return false;
        }
        BCSphincs256PublicKey bCSphincs256PublicKey = (BCSphincs256PublicKey) obj;
        return this.treeDigest.OooO0oO(bCSphincs256PublicKey.treeDigest) && Arrays.equals(this.params.Wja3o2vx62(), bCSphincs256PublicKey.params.Wja3o2vx62());
    }

    public final String getAlgorithm() {
        return "SPHINCS-256";
    }

    public byte[] getEncoded() {
        try {
            return (this.params.HISPj7KHQ7() != null ? C8275HISPj7KHQ7.OooOo0(this.params) : new OooOOO(new HISPj7KHQ7(cWbN6pumKk.DxDJysLV5r, new OooO00o(new HISPj7KHQ7(this.treeDigest))), this.params.Wja3o2vx62())).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "X.509";
    }

    public byte[] getKeyData() {
        return this.params.Wja3o2vx62();
    }

    public C8949eyd3OXAZgV getKeyParams() {
        return this.params;
    }

    public C8812OooO getTreeDigest() {
        return this.treeDigest;
    }

    public int hashCode() {
        return (C3607eyd3OXAZgV.OooOoO(this.params.Wja3o2vx62()) * 37) + this.treeDigest.hashCode();
    }

    public BCSphincs256PublicKey(OooOOO oooOOO) throws IOException {
        init(oooOOO);
    }
}
