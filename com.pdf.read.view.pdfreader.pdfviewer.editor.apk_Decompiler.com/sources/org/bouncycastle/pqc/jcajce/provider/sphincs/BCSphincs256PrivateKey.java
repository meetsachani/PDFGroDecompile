package org.bouncycastle.pqc.jcajce.provider.sphincs;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oOO000oo.BsUTWEAMAI;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;
import oOOO0O0O.oOO0o0Oo.OooO00o;
import oOOO0O0O.oOO0o0Oo.cWbN6pumKk;
import oOOO0O0O.oOO0oOo.C9139Wja3o2vx62;
import org.bouncycastle.pqc.jcajce.interfaces.SPHINCSKey;

public class BCSphincs256PrivateKey implements PrivateKey, SPHINCSKey {
    private static final long serialVersionUID = 1;
    private transient C8829OooOOo0 attributes;
    private transient C9139Wja3o2vx62 params;
    private transient C8812OooO treeDigest;

    public BCSphincs256PrivateKey(C8812OooO oooO, C9139Wja3o2vx62 wja3o2vx62) {
        this.treeDigest = oooO;
        this.params = wja3o2vx62;
    }

    private void init(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        this.attributes = bsUTWEAMAI.OooO00o();
        this.treeDigest = OooO00o.OooO00o(bsUTWEAMAI.OooO0Oo().OooO0OO()).OooO0O0().OooO00o();
        this.params = (C9139Wja3o2vx62) C8258OooOO0.OooOO0O(bsUTWEAMAI);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        init(BsUTWEAMAI.OooO0O0((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BCSphincs256PrivateKey)) {
            return false;
        }
        BCSphincs256PrivateKey bCSphincs256PrivateKey = (BCSphincs256PrivateKey) obj;
        return this.treeDigest.OooO0oO(bCSphincs256PrivateKey.treeDigest) && Arrays.equals(this.params.Wja3o2vx62(), bCSphincs256PrivateKey.params.Wja3o2vx62());
    }

    public final String getAlgorithm() {
        return "SPHINCS-256";
    }

    public byte[] getEncoded() {
        try {
            return (this.params.HISPj7KHQ7() != null ? C8259OooOO0O.OooOOo0(this.params, this.attributes) : new BsUTWEAMAI(new HISPj7KHQ7(cWbN6pumKk.DxDJysLV5r, new OooO00o(new HISPj7KHQ7(this.treeDigest))), new C8821OooOO0(this.params.Wja3o2vx62()), this.attributes, (byte[]) null)).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "PKCS#8";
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

    public BCSphincs256PrivateKey(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        init(bsUTWEAMAI);
    }
}
