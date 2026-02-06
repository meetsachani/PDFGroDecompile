package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import com.ironsource.d9;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPrivateKey;
import java.security.spec.DSAParameterSpec;
import java.security.spec.DSAPrivateKeySpec;
import java.util.Enumeration;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO00OOo.C8922OooO0o;
import oOOO0O0O.oOO0O0OO.BsUTWEAMAI;
import oOOO0O0O.oOO0OO.Wja3o2vx62;
import oOOO0O0O.oOOO00oO.OooO00o;
import oOOO0O0O.ooooOOo0.C10057OyIbF7L6XB;
import oOOO0O0O.ooooOoOO.C10063HISPj7KHQ7;

public class BCDSAPrivateKey implements DSAPrivateKey, Wja3o2vx62 {
    private static final long serialVersionUID = -4677259546958385734L;
    private transient BsUTWEAMAI attrCarrier = new BsUTWEAMAI();
    private transient DSAParams dsaSpec;
    private BigInteger x;

    public BCDSAPrivateKey() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.dsaSpec = new DSAParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject());
        this.attrCarrier = new BsUTWEAMAI();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.dsaSpec.getP());
        objectOutputStream.writeObject(this.dsaSpec.getQ());
        objectOutputStream.writeObject(this.dsaSpec.getG());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DSAPrivateKey)) {
            return false;
        }
        DSAPrivateKey dSAPrivateKey = (DSAPrivateKey) obj;
        return getX().equals(dSAPrivateKey.getX()) && getParams().getG().equals(dSAPrivateKey.getParams().getG()) && getParams().getP().equals(dSAPrivateKey.getParams().getP()) && getParams().getQ().equals(dSAPrivateKey.getParams().getQ());
    }

    public String getAlgorithm() {
        return "DSA";
    }

    public C8877cWbN6pumKk getBagAttribute(C8812OooO oooO) {
        return this.attrCarrier.getBagAttribute(oooO);
    }

    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    public byte[] getEncoded() {
        C8812OooO oooO = C8922OooO0o.o00000O;
        BigInteger p = this.dsaSpec.getP();
        BigInteger q = this.dsaSpec.getQ();
        BigInteger g = this.dsaSpec.getG();
        C8816OooO0Oo oooO0Oo = new C8816OooO0Oo(p);
        C8816OooO0Oo oooO0Oo2 = new C8816OooO0Oo(q);
        C8816OooO0Oo oooO0Oo3 = new C8816OooO0Oo(g);
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(3);
        sJowARcXwM.HISPj7KHQ7(oooO0Oo);
        sJowARcXwM.HISPj7KHQ7(oooO0Oo2);
        sJowARcXwM.HISPj7KHQ7(oooO0Oo3);
        return oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo(new HISPj7KHQ7(oooO, new C8862OoooOoO(sJowARcXwM)), new C8816OooO0Oo(getX()));
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public DSAParams getParams() {
        return this.dsaSpec;
    }

    public BigInteger getX() {
        return this.x;
    }

    public int hashCode() {
        return ((getX().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getQ().hashCode();
    }

    public void setBagAttribute(C8812OooO oooO, C8877cWbN6pumKk cwbn6pumkk) {
        this.attrCarrier.setBagAttribute(oooO, cwbn6pumkk);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("DSA Private Key [");
        String Wja3o2vx62 = OooO00o.Wja3o2vx62();
        BigInteger modPow = getParams().getG().modPow(this.x, getParams().getP());
        stringBuffer.append(C10063HISPj7KHQ7.HISPj7KHQ7(modPow, getParams()));
        stringBuffer.append(d9.i.e);
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("            Y: ");
        stringBuffer.append(modPow.toString(16));
        stringBuffer.append(Wja3o2vx62);
        return stringBuffer.toString();
    }

    public BCDSAPrivateKey(DSAPrivateKey dSAPrivateKey) {
        this.x = dSAPrivateKey.getX();
        this.dsaSpec = dSAPrivateKey.getParams();
    }

    public BCDSAPrivateKey(DSAPrivateKeySpec dSAPrivateKeySpec) {
        this.x = dSAPrivateKeySpec.getX();
        this.dsaSpec = new DSAParameterSpec(dSAPrivateKeySpec.getP(), dSAPrivateKeySpec.getQ(), dSAPrivateKeySpec.getG());
    }

    public BCDSAPrivateKey(oOOO0O0O.oOO000oo.BsUTWEAMAI bsUTWEAMAI) throws IOException {
        oOOO0O0O.oOO00OOO.OooO00o OooO00o = oOOO0O0O.oOO00OOO.OooO00o.OooO00o(bsUTWEAMAI.OooO0Oo().OooO0OO());
        this.x = ((C8816OooO0Oo) bsUTWEAMAI.OooO0oO()).OooOOO0();
        this.dsaSpec = new DSAParameterSpec(OooO00o.o0000OO0.OooOO0o(), OooO00o.o0000OO.OooOO0o(), OooO00o.o0000OOO.OooOO0o());
    }

    public BCDSAPrivateKey(C10057OyIbF7L6XB oyIbF7L6XB) {
        throw null;
    }
}
