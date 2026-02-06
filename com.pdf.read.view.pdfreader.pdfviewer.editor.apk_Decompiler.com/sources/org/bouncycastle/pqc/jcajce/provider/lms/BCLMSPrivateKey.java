package org.bouncycastle.pqc.jcajce.provider.lms;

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
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;
import oOOO0O0O.oOO0oO0O.C9105eyd3OXAZgV;
import oOOO0O0O.oOO0oO0O.OooO0O0;
import oOOO0O0O.oOO0oO0O.OyIbF7L6XB;
import org.bouncycastle.pqc.jcajce.interfaces.LMSPrivateKey;

public class BCLMSPrivateKey implements PrivateKey, LMSPrivateKey {
    private static final long serialVersionUID = 8568701712864512338L;
    private transient C8829OooOOo0 attributes;
    private transient OyIbF7L6XB keyParams;

    public BCLMSPrivateKey(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        init(bsUTWEAMAI);
    }

    private void init(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        this.attributes = bsUTWEAMAI.OooO00o();
        this.keyParams = (OyIbF7L6XB) C8258OooOO0.OooOO0O(bsUTWEAMAI);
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
        if (!(obj instanceof BCLMSPrivateKey)) {
            return false;
        }
        try {
            return Arrays.equals(this.keyParams.getEncoded(), ((BCLMSPrivateKey) obj).keyParams.getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("unable to perform equals");
        }
    }

    public LMSPrivateKey extractKeyShard(int i) {
        OyIbF7L6XB oyIbF7L6XB = this.keyParams;
        return oyIbF7L6XB instanceof OooO0O0 ? new BCLMSPrivateKey((OyIbF7L6XB) ((OooO0O0) oyIbF7L6XB).Wja3o2vx62(i)) : new BCLMSPrivateKey((OyIbF7L6XB) ((C9105eyd3OXAZgV) oyIbF7L6XB).HISPj7KHQ7(i));
    }

    public String getAlgorithm() {
        return "LMS";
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

    public long getIndex() {
        if (getUsagesRemaining() != 0) {
            OyIbF7L6XB oyIbF7L6XB = this.keyParams;
            return oyIbF7L6XB instanceof OooO0O0 ? (long) ((OooO0O0) oyIbF7L6XB).cWbN6pumKk() : ((C9105eyd3OXAZgV) oyIbF7L6XB).Wja3o2vx62();
        }
        throw new IllegalStateException("key exhausted");
    }

    public C8949eyd3OXAZgV getKeyParams() {
        return this.keyParams;
    }

    public int getLevels() {
        OyIbF7L6XB oyIbF7L6XB = this.keyParams;
        if (oyIbF7L6XB instanceof OooO0O0) {
            return 1;
        }
        return ((C9105eyd3OXAZgV) oyIbF7L6XB).BsUTWEAMAI();
    }

    public long getUsagesRemaining() {
        OyIbF7L6XB oyIbF7L6XB = this.keyParams;
        return oyIbF7L6XB instanceof OooO0O0 ? ((OooO0O0) oyIbF7L6XB).OooO0o0() : ((C9105eyd3OXAZgV) oyIbF7L6XB).cWbN6pumKk();
    }

    public int hashCode() {
        try {
            return C3607eyd3OXAZgV.OooOoO(this.keyParams.getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("unable to calculate hashCode");
        }
    }

    public BCLMSPrivateKey(OyIbF7L6XB oyIbF7L6XB) {
        this.keyParams = oyIbF7L6XB;
    }
}
