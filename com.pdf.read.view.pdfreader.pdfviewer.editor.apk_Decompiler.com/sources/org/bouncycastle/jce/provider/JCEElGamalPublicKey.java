package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oOO000oO.C8896HISPj7KHQ7;
import oOOO0O0O.oOO000oO.C8897Wja3o2vx62;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO0OOOO.OyIbF7L6XB;
import oOOO0O0O.oOO0OOOO.cWbN6pumKk;
import oOOO0O0O.ooooOOo0.C10046OooOOO0;
import org.bouncycastle.jce.interfaces.ElGamalPublicKey;

public class JCEElGamalPublicKey implements ElGamalPublicKey, DHPublicKey {
    static final long serialVersionUID = 8712728417091216948L;
    private cWbN6pumKk elSpec;
    private BigInteger y;

    public JCEElGamalPublicKey(BigInteger bigInteger, cWbN6pumKk cwbn6pumkk) {
        this.y = bigInteger;
        this.elSpec = cwbn6pumkk;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.y = (BigInteger) objectInputStream.readObject();
        this.elSpec = new cWbN6pumKk((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getY());
        objectOutputStream.writeObject(this.elSpec.Wja3o2vx62());
        objectOutputStream.writeObject(this.elSpec.HISPj7KHQ7());
    }

    public String getAlgorithm() {
        return "ElGamal";
    }

    public byte[] getEncoded() {
        return Wja3o2vx62.OooOooO(new HISPj7KHQ7(C8897Wja3o2vx62.OyIbF7L6XB, new C8896HISPj7KHQ7(this.elSpec.Wja3o2vx62(), this.elSpec.HISPj7KHQ7())), new C8816OooO0Oo(this.y));
    }

    public String getFormat() {
        return "X.509";
    }

    public cWbN6pumKk getParameters() {
        return this.elSpec;
    }

    public DHParameterSpec getParams() {
        return new DHParameterSpec(this.elSpec.Wja3o2vx62(), this.elSpec.HISPj7KHQ7());
    }

    public BigInteger getY() {
        return this.y;
    }

    public JCEElGamalPublicKey(DHPublicKey dHPublicKey) {
        this.y = dHPublicKey.getY();
        this.elSpec = new cWbN6pumKk(dHPublicKey.getParams().getP(), dHPublicKey.getParams().getG());
    }

    public JCEElGamalPublicKey(DHPublicKeySpec dHPublicKeySpec) {
        this.y = dHPublicKeySpec.getY();
        this.elSpec = new cWbN6pumKk(dHPublicKeySpec.getP(), dHPublicKeySpec.getG());
    }

    public JCEElGamalPublicKey(OooOOO oooOOO) {
        C8896HISPj7KHQ7 OooO00o = C8896HISPj7KHQ7.OooO00o(oooOOO.OooO00o().OooO0OO());
        try {
            this.y = ((C8816OooO0Oo) oooOOO.OooO0o0()).OooOOO0();
            this.elSpec = new cWbN6pumKk(OooO00o.o0000OO0.OooOO0o(), OooO00o.o0000OO.OooOO0o());
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in DSA public key");
        }
    }

    public JCEElGamalPublicKey(OyIbF7L6XB oyIbF7L6XB) {
        throw null;
    }

    public JCEElGamalPublicKey(C10046OooOOO0 oooOOO0) {
        throw null;
    }

    public JCEElGamalPublicKey(ElGamalPublicKey elGamalPublicKey) {
        this.y = elGamalPublicKey.getY();
        this.elSpec = elGamalPublicKey.getParameters();
    }
}
