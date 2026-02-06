package org.bouncycastle.pqc.jcajce.provider.qtesla;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oOO.OooO0O0;
import oOOO0O0O.oOO000oo.BsUTWEAMAI;
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import oOOO0O0O.oOOOoO.C9551HISPj7KHQ7;

public class BCqTESLAPrivateKey implements PrivateKey {
    private static final long serialVersionUID = 1;
    private transient C8829OooOOo0 attributes;
    private transient C9551HISPj7KHQ7 keyParams;

    public BCqTESLAPrivateKey(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        init(bsUTWEAMAI);
    }

    private void init(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        this.attributes = bsUTWEAMAI.OooO00o();
        this.keyParams = (C9551HISPj7KHQ7) C8258OooOO0.OooOO0O(bsUTWEAMAI);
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
        if (!(obj instanceof BCqTESLAPrivateKey)) {
            return false;
        }
        BCqTESLAPrivateKey bCqTESLAPrivateKey = (BCqTESLAPrivateKey) obj;
        return this.keyParams.Wja3o2vx62() == bCqTESLAPrivateKey.keyParams.Wja3o2vx62() && Arrays.equals(this.keyParams.HISPj7KHQ7(), bCqTESLAPrivateKey.keyParams.HISPj7KHQ7());
    }

    public final String getAlgorithm() {
        return Wja3o2vx62.OooOoOO(this.keyParams.Wja3o2vx62());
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

    public C8949eyd3OXAZgV getKeyParams() {
        return this.keyParams;
    }

    public OooO0O0 getParams() {
        return new OooO0O0(getAlgorithm());
    }

    public int hashCode() {
        return (C3607eyd3OXAZgV.OooOoO(this.keyParams.HISPj7KHQ7()) * 37) + this.keyParams.Wja3o2vx62();
    }

    public BCqTESLAPrivateKey(C9551HISPj7KHQ7 hISPj7KHQ7) {
        this.keyParams = hISPj7KHQ7;
    }
}
