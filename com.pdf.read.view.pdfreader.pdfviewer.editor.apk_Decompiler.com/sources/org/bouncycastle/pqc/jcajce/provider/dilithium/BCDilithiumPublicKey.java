package org.bouncycastle.pqc.jcajce.provider.dilithium;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOO.eyd3OXAZgV;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO0o0o.C9073DxDJysLV5r;
import oOOO0O0O.oOO0oOoo.C9151Wja3o2vx62;
import org.bouncycastle.pqc.jcajce.interfaces.DilithiumPublicKey;

public class BCDilithiumPublicKey implements DilithiumPublicKey {
    private static final long serialVersionUID = 1;
    private transient C9073DxDJysLV5r params;

    public BCDilithiumPublicKey(OooOOO oooOOO) throws IOException {
        init(oooOOO);
    }

    private void init(OooOOO oooOOO) throws IOException {
        this.params = (C9073DxDJysLV5r) C9151Wja3o2vx62.HISPj7KHQ7(oooOOO);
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
        if (!(obj instanceof BCDilithiumPublicKey)) {
            return false;
        }
        C9073DxDJysLV5r dxDJysLV5r = this.params;
        byte[] OooOOO0 = C3607eyd3OXAZgV.OooOOO0(dxDJysLV5r.o0000OO, dxDJysLV5r.o0000OOO);
        C9073DxDJysLV5r dxDJysLV5r2 = ((BCDilithiumPublicKey) obj).params;
        return Arrays.equals(OooOOO0, C3607eyd3OXAZgV.OooOOO0(dxDJysLV5r2.o0000OO, dxDJysLV5r2.o0000OOO));
    }

    public final String getAlgorithm() {
        return "Dilithium";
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

    public C9073DxDJysLV5r getKeyParams() {
        return this.params;
    }

    public eyd3OXAZgV getParameterSpec() {
        return eyd3OXAZgV.HISPj7KHQ7(this.params.HISPj7KHQ7().HISPj7KHQ7());
    }

    public int hashCode() {
        C9073DxDJysLV5r dxDJysLV5r = this.params;
        return C3607eyd3OXAZgV.OooOoO(C3607eyd3OXAZgV.OooOOO0(dxDJysLV5r.o0000OO, dxDJysLV5r.o0000OOO));
    }

    public BCDilithiumPublicKey(C9073DxDJysLV5r dxDJysLV5r) {
        this.params = dxDJysLV5r;
    }
}
