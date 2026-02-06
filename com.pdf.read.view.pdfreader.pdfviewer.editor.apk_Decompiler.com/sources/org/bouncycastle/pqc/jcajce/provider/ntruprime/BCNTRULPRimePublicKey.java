package org.bouncycastle.pqc.jcajce.provider.ntruprime;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOO.SJowARcXwM;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO0oOO0.C9113DxDJysLV5r;
import oOOO0O0O.oOO0oOoo.C9151Wja3o2vx62;

public class BCNTRULPRimePublicKey implements PublicKey {
    private static final long serialVersionUID = 1;
    private transient C9113DxDJysLV5r params;

    public BCNTRULPRimePublicKey(OooOOO oooOOO) throws IOException {
        init(oooOOO);
    }

    private void init(OooOOO oooOOO) throws IOException {
        this.params = (C9113DxDJysLV5r) C9151Wja3o2vx62.HISPj7KHQ7(oooOOO);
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
        if (obj instanceof BCNTRULPRimePublicKey) {
            return Arrays.equals(this.params.getEncoded(), ((BCNTRULPRimePublicKey) obj).params.getEncoded());
        }
        return false;
    }

    public final String getAlgorithm() {
        return "NTRULPRime";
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

    public C9113DxDJysLV5r getKeyParams() {
        return this.params;
    }

    public SJowARcXwM getParameterSpec() {
        return SJowARcXwM.HISPj7KHQ7(this.params.HISPj7KHQ7().HISPj7KHQ7());
    }

    public int hashCode() {
        return C3607eyd3OXAZgV.OooOoO(this.params.getEncoded());
    }

    public BCNTRULPRimePublicKey(C9113DxDJysLV5r dxDJysLV5r) {
        this.params = dxDJysLV5r;
    }
}
