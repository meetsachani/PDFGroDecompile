package org.bouncycastle.pqc.jcajce.provider.mceliece;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;
import oOOO0O0O.oOO0OO0O.DxDJysLV5r;
import oOOO0O0O.oOO0o0Oo.C9066DxDJysLV5r;
import oOOO0O0O.oOO0o0Oo.cWbN6pumKk;
import oOOO0O0O.oOO0oOoo.C9151Wja3o2vx62;
import oOOO0O0O.oOOO000o.eyd3OXAZgV;
import oOOO0O0O.ooooOOo0.C10032HISPj7KHQ7;

public class BCMcElieceCCA2PublicKey implements C8949eyd3OXAZgV, PublicKey {
    private static final long serialVersionUID = 1;
    private transient eyd3OXAZgV params;

    public BCMcElieceCCA2PublicKey(eyd3OXAZgV eyd3oxazgv) {
        this.params = eyd3oxazgv;
    }

    private void init(OooOOO oooOOO) throws IOException {
        this.params = (eyd3OXAZgV) C9151Wja3o2vx62.HISPj7KHQ7(oooOOO);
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
        if (obj == null || !(obj instanceof BCMcElieceCCA2PublicKey)) {
            return false;
        }
        BCMcElieceCCA2PublicKey bCMcElieceCCA2PublicKey = (BCMcElieceCCA2PublicKey) obj;
        return this.params.DxDJysLV5r() == bCMcElieceCCA2PublicKey.getN() && this.params.BsUTWEAMAI() == bCMcElieceCCA2PublicKey.getT() && this.params.Wja3o2vx62().equals(bCMcElieceCCA2PublicKey.getG());
    }

    public String getAlgorithm() {
        return "McEliece-CCA2";
    }

    public byte[] getEncoded() {
        try {
            return new OooOOO(new HISPj7KHQ7(cWbN6pumKk.eyd3OXAZgV), (C8817OooO0o) new C9066DxDJysLV5r(this.params.DxDJysLV5r(), this.params.BsUTWEAMAI(), this.params.Wja3o2vx62(), DxDJysLV5r.HISPj7KHQ7(this.params.HISPj7KHQ7()))).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "X.509";
    }

    public oOOO0O0O.oOOO00Oo.HISPj7KHQ7 getG() {
        return this.params.Wja3o2vx62();
    }

    public int getK() {
        return this.params.eyd3OXAZgV();
    }

    public C10032HISPj7KHQ7 getKeyParams() {
        return this.params;
    }

    public int getN() {
        return this.params.DxDJysLV5r();
    }

    public int getT() {
        return this.params.BsUTWEAMAI();
    }

    public int hashCode() {
        int DxDJysLV5r = this.params.DxDJysLV5r();
        return this.params.Wja3o2vx62().hashCode() + (((this.params.BsUTWEAMAI() * 37) + DxDJysLV5r) * 37);
    }

    public String toString() {
        StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o("McEliecePublicKey:\n length of the code         : " + this.params.DxDJysLV5r() + "\n", " error correction capability: ");
        OooOO0o.append(this.params.BsUTWEAMAI());
        OooOO0o.append("\n");
        StringBuilder OooOO0o2 = C2371HISPj7KHQ7.OooOO0o(OooOO0o.toString(), " generator matrix           : ");
        OooOO0o2.append(this.params.Wja3o2vx62().toString());
        return OooOO0o2.toString();
    }
}
