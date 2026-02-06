package org.bouncycastle.pqc.jcajce.provider.cmce;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oOO.Wja3o2vx62;
import oOOO0O0O.oOO000oo.BsUTWEAMAI;
import oOOO0O0O.oOO0o0o0.R7N8DF4OVS;
import org.bouncycastle.pqc.jcajce.interfaces.CMCEKey;

public class BCCMCEPrivateKey implements PrivateKey, CMCEKey {
    private static final long serialVersionUID = 1;
    private transient C8829OooOOo0 attributes;
    private transient R7N8DF4OVS params;

    public BCCMCEPrivateKey(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        init(bsUTWEAMAI);
    }

    private void init(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        this.attributes = bsUTWEAMAI.OooO00o();
        this.params = (R7N8DF4OVS) C8258OooOO0.OooOO0O(bsUTWEAMAI);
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
        if (obj instanceof BCCMCEPrivateKey) {
            return Arrays.equals(this.params.getEncoded(), ((BCCMCEPrivateKey) obj).params.getEncoded());
        }
        return false;
    }

    public final String getAlgorithm() {
        return "CMCE";
    }

    public byte[] getEncoded() {
        try {
            return C8259OooOO0O.OooOOo0(this.params, this.attributes).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public R7N8DF4OVS getKeyParams() {
        return this.params;
    }

    public Wja3o2vx62 getParameterSpec() {
        return Wja3o2vx62.HISPj7KHQ7(this.params.HISPj7KHQ7().Wja3o2vx62());
    }

    public int hashCode() {
        return C3607eyd3OXAZgV.OooOoO(this.params.getEncoded());
    }

    public BCCMCEPrivateKey(R7N8DF4OVS r7n8df4ovs) {
        this.params = r7n8df4ovs;
    }
}
