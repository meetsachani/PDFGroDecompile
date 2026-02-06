package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oOO000oo.C8899Wja3o2vx62;
import oOOO0O0O.oOO000oo.DxDJysLV5r;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO00OOo.C8917HISPj7KHQ7;
import oOOO0O0O.oOO00OOo.C8922OooO0o;
import oOOO0O0O.ooooOOo0.C10030BsUTWEAMAI;

public class JCEDHPublicKey implements DHPublicKey {
    static final long serialVersionUID = -216691575254424324L;
    private DHParameterSpec dhSpec;
    private OooOOO info;
    private BigInteger y;

    public JCEDHPublicKey(BigInteger bigInteger, DHParameterSpec dHParameterSpec) {
        this.y = bigInteger;
        this.dhSpec = dHParameterSpec;
    }

    private boolean isPKCSParam(C8827OooOOOo oooOOOo) {
        if (oooOOOo.size() == 2) {
            return true;
        }
        if (oooOOOo.size() > 3) {
            return false;
        }
        return C8816OooO0Oo.OooOO0O(oooOOOo.OooOOOO(2)).OooOOO0().compareTo(BigInteger.valueOf((long) C8816OooO0Oo.OooOO0O(oooOOOo.OooOOOO(0)).OooOOO0().bitLength())) <= 0;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.y = (BigInteger) objectInputStream.readObject();
        this.dhSpec = new DHParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), objectInputStream.readInt());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getY());
        objectOutputStream.writeObject(this.dhSpec.getP());
        objectOutputStream.writeObject(this.dhSpec.getG());
        objectOutputStream.writeInt(this.dhSpec.getL());
    }

    public String getAlgorithm() {
        return "DH";
    }

    public byte[] getEncoded() {
        OooOOO oooOOO = this.info;
        return oooOOO != null ? Wja3o2vx62.OooOooo(oooOOO) : Wja3o2vx62.OooOooO(new HISPj7KHQ7(DxDJysLV5r.OooOooo, new C8899Wja3o2vx62(this.dhSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL())), new C8816OooO0Oo(this.y));
    }

    public String getFormat() {
        return "X.509";
    }

    public DHParameterSpec getParams() {
        return this.dhSpec;
    }

    public BigInteger getY() {
        return this.y;
    }

    public JCEDHPublicKey(DHPublicKey dHPublicKey) {
        this.y = dHPublicKey.getY();
        this.dhSpec = dHPublicKey.getParams();
    }

    public JCEDHPublicKey(DHPublicKeySpec dHPublicKeySpec) {
        this.y = dHPublicKeySpec.getY();
        this.dhSpec = new DHParameterSpec(dHPublicKeySpec.getP(), dHPublicKeySpec.getG());
    }

    public JCEDHPublicKey(OooOOO oooOOO) {
        this.info = oooOOO;
        try {
            this.y = ((C8816OooO0Oo) oooOOO.OooO0o0()).OooOOO0();
            C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(oooOOO.OooO0O0().OooO0OO());
            C8812OooO OooO00o = oooOOO.OooO0O0().OooO00o();
            if (OooO00o.OooO0oO(DxDJysLV5r.OooOooo) || isPKCSParam(OooOOO0)) {
                C8899Wja3o2vx62 OooO00o2 = C8899Wja3o2vx62.OooO00o(OooOOO0);
                BigInteger OooO0O0 = OooO00o2.OooO0O0();
                C8816OooO0Oo oooO0Oo = OooO00o2.o0000OO;
                C8816OooO0Oo oooO0Oo2 = OooO00o2.o0000OO0;
                if (OooO0O0 != null) {
                    this.dhSpec = new DHParameterSpec(oooO0Oo2.OooOO0o(), oooO0Oo.OooOO0o(), OooO00o2.OooO0O0().intValue());
                } else {
                    this.dhSpec = new DHParameterSpec(oooO0Oo2.OooOO0o(), oooO0Oo.OooOO0o());
                }
            } else if (OooO00o.OooO0oO(C8922OooO0o.o00000oO)) {
                C8917HISPj7KHQ7 OooO0O02 = C8917HISPj7KHQ7.OooO0O0(OooOOO0);
                this.dhSpec = new DHParameterSpec(OooO0O02.OooO0OO().OooOOO0(), OooO0O02.OooO00o().OooOOO0());
            } else {
                throw new IllegalArgumentException("unknown algorithm type: " + OooO00o);
            }
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in DH public key");
        }
    }

    public JCEDHPublicKey(C10030BsUTWEAMAI bsUTWEAMAI) {
        this.y = bsUTWEAMAI.Wja3o2vx62();
        this.dhSpec = new DHParameterSpec(bsUTWEAMAI.HISPj7KHQ7().BsUTWEAMAI(), bsUTWEAMAI.HISPj7KHQ7().HISPj7KHQ7(), bsUTWEAMAI.HISPj7KHQ7().eyd3OXAZgV());
    }
}
