package org.bouncycastle.pqc.jcajce.provider.sphincsplus;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oOO.C8892OooO0oo;
import oOOO0O0O.oOO000oo.BsUTWEAMAI;
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;
import oOOO0O0O.oOO0oOoO.C9143HISPj7KHQ7;
import oOOO0O0O.oOO0oOoO.C9144OyIbF7L6XB;
import oOOO0O0O.oOO0oOoO.C9146SJowARcXwM;
import oOOO0O0O.oOO0oOoO.C9148cWbN6pumKk;
import org.bouncycastle.pqc.jcajce.interfaces.SPHINCSPlusPrivateKey;
import org.bouncycastle.pqc.jcajce.interfaces.SPHINCSPlusPublicKey;

public class BCSPHINCSPlusPrivateKey implements SPHINCSPlusPrivateKey {
    private static final long serialVersionUID = 1;
    private transient C8829OooOOo0 attributes;
    private transient C9146SJowARcXwM params;

    public BCSPHINCSPlusPrivateKey(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        init(bsUTWEAMAI);
    }

    private void init(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        this.attributes = bsUTWEAMAI.OooO00o();
        this.params = (C9146SJowARcXwM) C8258OooOO0.OooOO0O(bsUTWEAMAI);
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
        if (obj instanceof BCSPHINCSPlusPrivateKey) {
            return Arrays.equals(this.params.getEncoded(), ((BCSPHINCSPlusPrivateKey) obj).params.getEncoded());
        }
        return false;
    }

    public final String getAlgorithm() {
        return "SPHINCS+";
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

    public C8892OooO0oo getParameterSpec() {
        return C8892OooO0oo.HISPj7KHQ7(((C9148cWbN6pumKk) this.params.o0000OO).eyd3OXAZgV());
    }

    public SPHINCSPlusPublicKey getPublicKey() {
        C9146SJowARcXwM sJowARcXwM = this.params;
        C9143HISPj7KHQ7 hISPj7KHQ7 = sJowARcXwM.o0000OOo;
        return new BCSPHINCSPlusPublicKey(new C9144OyIbF7L6XB((C9148cWbN6pumKk) sJowARcXwM.o0000OO, C3607eyd3OXAZgV.OooOOO0(hISPj7KHQ7.HISPj7KHQ7, hISPj7KHQ7.Wja3o2vx62)));
    }

    public int hashCode() {
        return C3607eyd3OXAZgV.OooOoO(this.params.getEncoded());
    }

    public BCSPHINCSPlusPrivateKey(C9146SJowARcXwM sJowARcXwM) {
        this.params = sJowARcXwM;
    }
}
