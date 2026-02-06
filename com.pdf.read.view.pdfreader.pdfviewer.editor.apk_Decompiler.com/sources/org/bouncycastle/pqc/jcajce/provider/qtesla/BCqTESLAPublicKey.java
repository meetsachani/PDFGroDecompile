package org.bouncycastle.pqc.jcajce.provider.qtesla;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOO.OooO0O0;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;
import oOOO0O0O.oOO0oOoo.C9151Wja3o2vx62;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import oOOO0O0O.oOOOoO.C9552Wja3o2vx62;

public class BCqTESLAPublicKey implements PublicKey {
    private static final long serialVersionUID = 1;
    private transient C9552Wja3o2vx62 keyParams;

    public BCqTESLAPublicKey(OooOOO oooOOO) throws IOException {
        init(oooOOO);
    }

    private void init(OooOOO oooOOO) throws IOException {
        this.keyParams = (C9552Wja3o2vx62) C9151Wja3o2vx62.HISPj7KHQ7(oooOOO);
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
        if (!(obj instanceof BCqTESLAPublicKey)) {
            return false;
        }
        BCqTESLAPublicKey bCqTESLAPublicKey = (BCqTESLAPublicKey) obj;
        return this.keyParams.Wja3o2vx62() == bCqTESLAPublicKey.keyParams.Wja3o2vx62() && Arrays.equals(this.keyParams.HISPj7KHQ7(), bCqTESLAPublicKey.keyParams.HISPj7KHQ7());
    }

    public final String getAlgorithm() {
        return Wja3o2vx62.OooOoOO(this.keyParams.Wja3o2vx62());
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

    public OooO0O0 getParams() {
        return new OooO0O0(getAlgorithm());
    }

    public int hashCode() {
        return (C3607eyd3OXAZgV.OooOoO(this.keyParams.HISPj7KHQ7()) * 37) + this.keyParams.Wja3o2vx62();
    }

    public BCqTESLAPublicKey(C9552Wja3o2vx62 wja3o2vx62) {
        this.keyParams = wja3o2vx62;
    }
}
