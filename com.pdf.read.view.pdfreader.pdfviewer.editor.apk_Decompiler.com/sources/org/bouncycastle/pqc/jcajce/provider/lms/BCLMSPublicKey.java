package org.bouncycastle.pqc.jcajce.provider.lms;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;
import oOOO0O0O.oOO0oO0O.C9100DxDJysLV5r;
import oOOO0O0O.oOO0oO0O.OooO0OO;
import oOOO0O0O.oOO0oO0O.OyIbF7L6XB;
import oOOO0O0O.oOO0oOoo.C9151Wja3o2vx62;
import org.bouncycastle.pqc.jcajce.interfaces.LMSKey;

public class BCLMSPublicKey implements PublicKey, LMSKey {
    private static final long serialVersionUID = -5617456225328969766L;
    private transient OyIbF7L6XB keyParams;

    public BCLMSPublicKey(OooOOO oooOOO) throws IOException {
        init(oooOOO);
    }

    private void init(OooOOO oooOOO) throws IOException {
        this.keyParams = (OyIbF7L6XB) C9151Wja3o2vx62.HISPj7KHQ7(oooOOO);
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
        if (obj instanceof BCLMSPublicKey) {
            try {
                return Arrays.equals(this.keyParams.getEncoded(), ((BCLMSPublicKey) obj).keyParams.getEncoded());
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final String getAlgorithm() {
        return "LMS";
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

    public C8949eyd3OXAZgV getKeyParams() {
        return this.keyParams;
    }

    public int getLevels() {
        OyIbF7L6XB oyIbF7L6XB = this.keyParams;
        if (oyIbF7L6XB instanceof OooO0OO) {
            return 1;
        }
        return ((C9100DxDJysLV5r) oyIbF7L6XB).Wja3o2vx62();
    }

    public int hashCode() {
        try {
            return C3607eyd3OXAZgV.OooOoO(this.keyParams.getEncoded());
        } catch (IOException unused) {
            return -1;
        }
    }

    public BCLMSPublicKey(OyIbF7L6XB oyIbF7L6XB) {
        this.keyParams = oyIbF7L6XB;
    }
}
