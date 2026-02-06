package org.bouncycastle.pqc.jcajce.provider.mceliece;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oOO000oo.BsUTWEAMAI;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO0OO0O.DxDJysLV5r;
import oOOO0O0O.oOO0o0Oo.C9072eyd3OXAZgV;
import oOOO0O0O.oOO0o0Oo.cWbN6pumKk;
import oOOO0O0O.oOOO000o.Wja3o2vx62;
import oOOO0O0O.ooooOOo0.C10032HISPj7KHQ7;

public class BCMcElieceCCA2PrivateKey implements PrivateKey {
    private static final long serialVersionUID = 1;
    private transient Wja3o2vx62 params;

    public BCMcElieceCCA2PrivateKey(Wja3o2vx62 wja3o2vx62) {
        this.params = wja3o2vx62;
    }

    private void init(BsUTWEAMAI bsUTWEAMAI) throws IOException {
        this.params = (Wja3o2vx62) C8258OooOO0.OooOO0O(bsUTWEAMAI);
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
        if (obj == null || !(obj instanceof BCMcElieceCCA2PrivateKey)) {
            return false;
        }
        BCMcElieceCCA2PrivateKey bCMcElieceCCA2PrivateKey = (BCMcElieceCCA2PrivateKey) obj;
        return getN() == bCMcElieceCCA2PrivateKey.getN() && getK() == bCMcElieceCCA2PrivateKey.getK() && getField().equals(bCMcElieceCCA2PrivateKey.getField()) && getGoppaPoly().equals(bCMcElieceCCA2PrivateKey.getGoppaPoly()) && getP().equals(bCMcElieceCCA2PrivateKey.getP()) && getH().equals(bCMcElieceCCA2PrivateKey.getH());
    }

    public String getAlgorithm() {
        return "McEliece-CCA2";
    }

    public byte[] getEncoded() {
        try {
            return new BsUTWEAMAI(new HISPj7KHQ7(cWbN6pumKk.eyd3OXAZgV), new C9072eyd3OXAZgV(getN(), getK(), getField(), getGoppaPoly(), getP(), DxDJysLV5r.HISPj7KHQ7(this.params.HISPj7KHQ7())), (C8829OooOOo0) null, (byte[]) null).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public oOOO0O0O.oOOO00Oo.Wja3o2vx62 getField() {
        return this.params.Wja3o2vx62();
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public oOOO0O0O.oOOO00Oo.BsUTWEAMAI getGoppaPoly() {
        return this.params.eyd3OXAZgV();
    }

    public oOOO0O0O.oOOO00Oo.HISPj7KHQ7 getH() {
        return this.params.DxDJysLV5r();
    }

    public int getK() {
        return this.params.BsUTWEAMAI();
    }

    public C10032HISPj7KHQ7 getKeyParams() {
        return this.params;
    }

    public int getN() {
        return this.params.R7N8DF4OVS();
    }

    public oOOO0O0O.oOOO00Oo.DxDJysLV5r getP() {
        return this.params.cWbN6pumKk();
    }

    public oOOO0O0O.oOOO00Oo.BsUTWEAMAI[] getQInv() {
        return this.params.SJowARcXwM();
    }

    public int getT() {
        return this.params.eyd3OXAZgV().cWbN6pumKk();
    }

    public int hashCode() {
        int R7N8DF4OVS = this.params.R7N8DF4OVS();
        int hashCode = this.params.Wja3o2vx62().hashCode();
        int hashCode2 = this.params.eyd3OXAZgV().hashCode();
        int hashCode3 = this.params.cWbN6pumKk().hashCode();
        return this.params.DxDJysLV5r().hashCode() + ((hashCode3 + ((hashCode2 + ((hashCode + ((R7N8DF4OVS + (this.params.BsUTWEAMAI() * 37)) * 37)) * 37)) * 37)) * 37);
    }
}
