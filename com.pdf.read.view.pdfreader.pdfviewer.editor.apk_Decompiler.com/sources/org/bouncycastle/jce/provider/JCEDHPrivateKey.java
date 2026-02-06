package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO000oo.C8899Wja3o2vx62;
import oOOO0O0O.oOO000oo.DxDJysLV5r;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO00OOo.C8917HISPj7KHQ7;
import oOOO0O0O.oOO00OOo.C8922OooO0o;
import oOOO0O0O.oOO0O0OO.BsUTWEAMAI;
import oOOO0O0O.oOO0OO.Wja3o2vx62;
import oOOO0O0O.ooooOOo0.C10031DxDJysLV5r;

public class JCEDHPrivateKey implements DHPrivateKey, Wja3o2vx62 {
    static final long serialVersionUID = 311058815616901812L;
    private Wja3o2vx62 attrCarrier = new BsUTWEAMAI();
    private DHParameterSpec dhSpec;
    private oOOO0O0O.oOO000oo.BsUTWEAMAI info;
    BigInteger x;

    public JCEDHPrivateKey() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.x = (BigInteger) objectInputStream.readObject();
        this.dhSpec = new DHParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), objectInputStream.readInt());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getX());
        objectOutputStream.writeObject(this.dhSpec.getP());
        objectOutputStream.writeObject(this.dhSpec.getG());
        objectOutputStream.writeInt(this.dhSpec.getL());
    }

    public String getAlgorithm() {
        return "DH";
    }

    public C8877cWbN6pumKk getBagAttribute(C8812OooO oooO) {
        return this.attrCarrier.getBagAttribute(oooO);
    }

    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    public byte[] getEncoded() {
        try {
            oOOO0O0O.oOO000oo.BsUTWEAMAI bsUTWEAMAI = this.info;
            return bsUTWEAMAI != null ? bsUTWEAMAI.SJowARcXwM() : new oOOO0O0O.oOO000oo.BsUTWEAMAI(new HISPj7KHQ7(DxDJysLV5r.OooOooo, new C8899Wja3o2vx62(this.dhSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL())), new C8816OooO0Oo(getX()), (C8829OooOOo0) null, (byte[]) null).SJowARcXwM();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public DHParameterSpec getParams() {
        return this.dhSpec;
    }

    public BigInteger getX() {
        return this.x;
    }

    public void setBagAttribute(C8812OooO oooO, C8877cWbN6pumKk cwbn6pumkk) {
        this.attrCarrier.setBagAttribute(oooO, cwbn6pumkk);
    }

    public JCEDHPrivateKey(DHPrivateKey dHPrivateKey) {
        this.x = dHPrivateKey.getX();
        this.dhSpec = dHPrivateKey.getParams();
    }

    public JCEDHPrivateKey(DHPrivateKeySpec dHPrivateKeySpec) {
        this.x = dHPrivateKeySpec.getX();
        this.dhSpec = new DHParameterSpec(dHPrivateKeySpec.getP(), dHPrivateKeySpec.getG());
    }

    public JCEDHPrivateKey(oOOO0O0O.oOO000oo.BsUTWEAMAI bsUTWEAMAI) throws IOException {
        DHParameterSpec dHParameterSpec;
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(bsUTWEAMAI.OooO0Oo().OooO0OO());
        C8816OooO0Oo OooOO0O = C8816OooO0Oo.OooOO0O(bsUTWEAMAI.OooO0oO());
        C8812OooO OooO00o = bsUTWEAMAI.OooO0Oo().OooO00o();
        this.info = bsUTWEAMAI;
        this.x = OooOO0O.OooOOO0();
        if (OooO00o.OooO0oO(DxDJysLV5r.OooOooo)) {
            C8899Wja3o2vx62 OooO00o2 = C8899Wja3o2vx62.OooO00o(OooOOO0);
            BigInteger OooO0O0 = OooO00o2.OooO0O0();
            C8816OooO0Oo oooO0Oo = OooO00o2.o0000OO;
            C8816OooO0Oo oooO0Oo2 = OooO00o2.o0000OO0;
            if (OooO0O0 != null) {
                dHParameterSpec = new DHParameterSpec(oooO0Oo2.OooOO0o(), oooO0Oo.OooOO0o(), OooO00o2.OooO0O0().intValue());
            } else {
                this.dhSpec = new DHParameterSpec(oooO0Oo2.OooOO0o(), oooO0Oo.OooOO0o());
                return;
            }
        } else if (OooO00o.OooO0oO(C8922OooO0o.o00000oO)) {
            C8917HISPj7KHQ7 OooO0O02 = C8917HISPj7KHQ7.OooO0O0(OooOOO0);
            dHParameterSpec = new DHParameterSpec(OooO0O02.OooO0OO().OooOOO0(), OooO0O02.OooO00o().OooOOO0());
        } else {
            throw new IllegalArgumentException("unknown algorithm type: " + OooO00o);
        }
        this.dhSpec = dHParameterSpec;
    }

    public JCEDHPrivateKey(C10031DxDJysLV5r dxDJysLV5r) {
        this.x = dxDJysLV5r.Wja3o2vx62();
        this.dhSpec = new DHParameterSpec(dxDJysLV5r.HISPj7KHQ7().BsUTWEAMAI(), dxDJysLV5r.HISPj7KHQ7().HISPj7KHQ7(), dxDJysLV5r.HISPj7KHQ7().eyd3OXAZgV());
    }
}
