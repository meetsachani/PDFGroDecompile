package org.bouncycastle.pqc.jcajce.provider.frodo;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oOO000oo.BsUTWEAMAI;
import oOOO0O0O.oOO0oO00.C9096R7N8DF4OVS;
import org.bouncycastle.pqc.jcajce.interfaces.FrodoKey;

public class BCFrodoPrivateKey implements PrivateKey, FrodoKey {
    private static final long serialVersionUID = 1;
    private transient C8829OooOOo0 attributes;
    private transient C9096R7N8DF4OVS params;

    public BCFrodoPrivateKey(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        init(bsUTWEAMAI);
    }

    private void init(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        this.attributes = bsUTWEAMAI.OooO00o();
        this.params = (C9096R7N8DF4OVS) C8258OooOO0.OooOO0O(bsUTWEAMAI);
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
        if (obj instanceof BCFrodoPrivateKey) {
            return Arrays.equals(this.params.getEncoded(), ((BCFrodoPrivateKey) obj).params.getEncoded());
        }
        return false;
    }

    public final String getAlgorithm() {
        return "Frodo";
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

    public C9096R7N8DF4OVS getKeyParams() {
        return this.params;
    }

    public oOOO0O0O.oOO.BsUTWEAMAI getParameterSpec() {
        return oOOO0O0O.oOO.BsUTWEAMAI.HISPj7KHQ7(this.params.HISPj7KHQ7().HISPj7KHQ7());
    }

    public int hashCode() {
        return C3607eyd3OXAZgV.OooOoO(this.params.getEncoded());
    }

    public BCFrodoPrivateKey(C9096R7N8DF4OVS r7n8df4ovs) {
        this.params = r7n8df4ovs;
    }
}
