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
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO000oO.C8896HISPj7KHQ7;
import oOOO0O0O.oOO000oO.C8897Wja3o2vx62;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO0O0OO.BsUTWEAMAI;
import oOOO0O0O.oOO0OO.Wja3o2vx62;
import oOOO0O0O.oOO0OOOO.SJowARcXwM;
import oOOO0O0O.oOO0OOOO.cWbN6pumKk;
import oOOO0O0O.ooooOOo0.C10044OooOO0o;
import org.bouncycastle.jce.interfaces.ElGamalPrivateKey;

public class JCEElGamalPrivateKey implements ElGamalPrivateKey, DHPrivateKey, Wja3o2vx62 {
    static final long serialVersionUID = 4819350091141529678L;
    private BsUTWEAMAI attrCarrier = new BsUTWEAMAI();
    cWbN6pumKk elSpec;
    BigInteger x;

    public JCEElGamalPrivateKey() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.x = (BigInteger) objectInputStream.readObject();
        this.elSpec = new cWbN6pumKk((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getX());
        objectOutputStream.writeObject(this.elSpec.Wja3o2vx62());
        objectOutputStream.writeObject(this.elSpec.HISPj7KHQ7());
    }

    public String getAlgorithm() {
        return "ElGamal";
    }

    public C8877cWbN6pumKk getBagAttribute(C8812OooO oooO) {
        return this.attrCarrier.getBagAttribute(oooO);
    }

    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    public byte[] getEncoded() {
        return oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo(new HISPj7KHQ7(C8897Wja3o2vx62.OyIbF7L6XB, new C8896HISPj7KHQ7(this.elSpec.Wja3o2vx62(), this.elSpec.HISPj7KHQ7())), new C8816OooO0Oo(getX()));
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public cWbN6pumKk getParameters() {
        return this.elSpec;
    }

    public DHParameterSpec getParams() {
        return new DHParameterSpec(this.elSpec.Wja3o2vx62(), this.elSpec.HISPj7KHQ7());
    }

    public BigInteger getX() {
        return this.x;
    }

    public void setBagAttribute(C8812OooO oooO, C8877cWbN6pumKk cwbn6pumkk) {
        this.attrCarrier.setBagAttribute(oooO, cwbn6pumkk);
    }

    public JCEElGamalPrivateKey(DHPrivateKey dHPrivateKey) {
        this.x = dHPrivateKey.getX();
        this.elSpec = new cWbN6pumKk(dHPrivateKey.getParams().getP(), dHPrivateKey.getParams().getG());
    }

    public JCEElGamalPrivateKey(DHPrivateKeySpec dHPrivateKeySpec) {
        this.x = dHPrivateKeySpec.getX();
        this.elSpec = new cWbN6pumKk(dHPrivateKeySpec.getP(), dHPrivateKeySpec.getG());
    }

    public JCEElGamalPrivateKey(oOOO0O0O.oOO000oo.BsUTWEAMAI bsUTWEAMAI) throws IOException {
        C8896HISPj7KHQ7 OooO00o = C8896HISPj7KHQ7.OooO00o(bsUTWEAMAI.OooO0Oo().OooO0OO());
        this.x = C8816OooO0Oo.OooOO0O(bsUTWEAMAI.OooO0oO()).OooOOO0();
        this.elSpec = new cWbN6pumKk(OooO00o.o0000OO0.OooOO0o(), OooO00o.o0000OO.OooOO0o());
    }

    public JCEElGamalPrivateKey(SJowARcXwM sJowARcXwM) {
        throw null;
    }

    public JCEElGamalPrivateKey(C10044OooOO0o oooOO0o) {
        throw null;
    }

    public JCEElGamalPrivateKey(ElGamalPrivateKey elGamalPrivateKey) {
        this.x = elGamalPrivateKey.getX();
        this.elSpec = elGamalPrivateKey.getParameters();
    }
}
