package org.bouncycastle.pqc.jcajce.provider.falcon;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oOO.DxDJysLV5r;
import oOOO0O0O.oOO000oo.BsUTWEAMAI;
import oOOO0O0O.oOO0o0oo.C9082DxDJysLV5r;
import oOOO0O0O.oOO0o0oo.C9085eyd3OXAZgV;
import org.bouncycastle.pqc.jcajce.interfaces.FalconPrivateKey;
import org.bouncycastle.pqc.jcajce.interfaces.FalconPublicKey;

public class BCFalconPrivateKey implements FalconPrivateKey {
    private static final long serialVersionUID = 1;
    private transient C8829OooOOo0 attributes;
    private transient C9085eyd3OXAZgV params;

    public BCFalconPrivateKey(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        init(bsUTWEAMAI);
    }

    private void init(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        this.attributes = bsUTWEAMAI.OooO00o();
        this.params = (C9085eyd3OXAZgV) C8258OooOO0.OooOO0O(bsUTWEAMAI);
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
        if (obj instanceof BCFalconPrivateKey) {
            return Arrays.equals(this.params.getEncoded(), ((BCFalconPrivateKey) obj).params.getEncoded());
        }
        return false;
    }

    public final String getAlgorithm() {
        return "Falcon";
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

    public C9085eyd3OXAZgV getKeyParams() {
        return this.params;
    }

    public DxDJysLV5r getParameterSpec() {
        return DxDJysLV5r.HISPj7KHQ7(this.params.HISPj7KHQ7().Wja3o2vx62());
    }

    public FalconPublicKey getPublicKey() {
        return new BCFalconPublicKey(new C9082DxDJysLV5r(this.params.HISPj7KHQ7(), this.params.eyd3OXAZgV()));
    }

    public int hashCode() {
        return C3607eyd3OXAZgV.OooOoO(this.params.getEncoded());
    }

    public BCFalconPrivateKey(C9085eyd3OXAZgV eyd3oxazgv) {
        this.params = eyd3oxazgv;
    }
}
