package org.bouncycastle.pqc.jcajce.provider.xmss;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oOO000oo.BsUTWEAMAI;
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;
import oOOO0O0O.oOO0o0Oo.OooO0O0;
import oOOO0O0O.oOO0oo00.C9173OooOOo;
import org.bouncycastle.pqc.jcajce.interfaces.XMSSPrivateKey;

public class BCXMSSPrivateKey implements PrivateKey, XMSSPrivateKey {
    private static final long serialVersionUID = 8568701712864512338L;
    private transient C8829OooOOo0 attributes;
    private transient C9173OooOOo keyParams;
    private transient C8812OooO treeDigest;

    public BCXMSSPrivateKey(C8812OooO oooO, C9173OooOOo oooOOo) {
        this.treeDigest = oooO;
        this.keyParams = oooOOo;
    }

    private void init(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        this.attributes = bsUTWEAMAI.OooO00o();
        this.treeDigest = OooO0O0.OooO0O0(bsUTWEAMAI.OooO0Oo().OooO0OO()).OooO0OO().OooO00o();
        this.keyParams = (C9173OooOOo) C8258OooOO0.OooOO0O(bsUTWEAMAI);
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
        if (!(obj instanceof BCXMSSPrivateKey)) {
            return false;
        }
        BCXMSSPrivateKey bCXMSSPrivateKey = (BCXMSSPrivateKey) obj;
        return this.treeDigest.OooO0oO(bCXMSSPrivateKey.treeDigest) && Arrays.equals(this.keyParams.R7N8DF4OVS(), bCXMSSPrivateKey.keyParams.R7N8DF4OVS());
    }

    public XMSSPrivateKey extractKeyShard(int i) {
        return new BCXMSSPrivateKey(this.treeDigest, this.keyParams.Wja3o2vx62(i));
    }

    public String getAlgorithm() {
        return "XMSS";
    }

    public byte[] getEncoded() {
        try {
            return C8259OooOO0O.OooOOo0(this.keyParams, this.attributes).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public int getHeight() {
        return this.keyParams.DxDJysLV5r().HISPj7KHQ7();
    }

    public long getIndex() {
        if (getUsagesRemaining() != 0) {
            return (long) this.keyParams.eyd3OXAZgV();
        }
        throw new IllegalStateException("key exhausted");
    }

    public C8949eyd3OXAZgV getKeyParams() {
        return this.keyParams;
    }

    public String getTreeDigest() {
        return C6887OooO0oo.Oooo00o(this.treeDigest);
    }

    public C8812OooO getTreeDigestOID() {
        return this.treeDigest;
    }

    public long getUsagesRemaining() {
        return this.keyParams.BsUTWEAMAI();
    }

    public int hashCode() {
        return (C3607eyd3OXAZgV.OooOoO(this.keyParams.R7N8DF4OVS()) * 37) + this.treeDigest.hashCode();
    }

    public BCXMSSPrivateKey(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        init(bsUTWEAMAI);
    }
}
