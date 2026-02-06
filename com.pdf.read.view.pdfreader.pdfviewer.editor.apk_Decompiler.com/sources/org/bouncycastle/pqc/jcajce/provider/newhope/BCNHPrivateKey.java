package org.bouncycastle.pqc.jcajce.provider.newhope;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oOO000oo.BsUTWEAMAI;
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;
import oOOO0O0O.oOO0oO0o.C9106HISPj7KHQ7;
import org.bouncycastle.pqc.jcajce.interfaces.NHPrivateKey;

public class BCNHPrivateKey implements NHPrivateKey {
    private static final long serialVersionUID = 1;
    private transient C8829OooOOo0 attributes;
    private transient C9106HISPj7KHQ7 params;

    public BCNHPrivateKey(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        init(bsUTWEAMAI);
    }

    private void init(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        this.attributes = bsUTWEAMAI.OooO00o();
        this.params = (C9106HISPj7KHQ7) C8258OooOO0.OooOO0O(bsUTWEAMAI);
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
        if (!(obj instanceof BCNHPrivateKey)) {
            return false;
        }
        return Arrays.equals(C3607eyd3OXAZgV.OooO0oO(this.params.o0000OO), C3607eyd3OXAZgV.OooO0oO(((BCNHPrivateKey) obj).params.o0000OO));
    }

    public final String getAlgorithm() {
        return "NH";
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

    public C8949eyd3OXAZgV getKeyParams() {
        return this.params;
    }

    public short[] getSecretData() {
        return C3607eyd3OXAZgV.OooO0oO(this.params.o0000OO);
    }

    public int hashCode() {
        return C3607eyd3OXAZgV.OooOooO(C3607eyd3OXAZgV.OooO0oO(this.params.o0000OO));
    }

    public BCNHPrivateKey(C9106HISPj7KHQ7 hISPj7KHQ7) {
        this.params = hISPj7KHQ7;
    }
}
