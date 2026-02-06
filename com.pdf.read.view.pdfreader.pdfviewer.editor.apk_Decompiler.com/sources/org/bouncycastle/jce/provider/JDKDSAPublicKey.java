package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAParameterSpec;
import java.security.spec.DSAPublicKeySpec;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8854OoooO;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.OooO00o;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO00OOo.C8922OooO0o;
import oOOO0O0O.ooooOOo0.C10034OooO00o;

public class JDKDSAPublicKey implements DSAPublicKey {
    private static final long serialVersionUID = 1752452449903495175L;
    private DSAParams dsaSpec;
    private BigInteger y;

    public JDKDSAPublicKey(BigInteger bigInteger, DSAParameterSpec dSAParameterSpec) {
        this.y = bigInteger;
        this.dsaSpec = dSAParameterSpec;
    }

    private boolean isNotNull(C8877cWbN6pumKk cwbn6pumkk) {
        return cwbn6pumkk != null && !C8854OoooO.o0000OO0.OooO0o(cwbn6pumkk);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.y = (BigInteger) objectInputStream.readObject();
        this.dsaSpec = new DSAParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(this.y);
        objectOutputStream.writeObject(this.dsaSpec.getP());
        objectOutputStream.writeObject(this.dsaSpec.getQ());
        objectOutputStream.writeObject(this.dsaSpec.getG());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DSAPublicKey)) {
            return false;
        }
        DSAPublicKey dSAPublicKey = (DSAPublicKey) obj;
        return getY().equals(dSAPublicKey.getY()) && getParams().getG().equals(dSAPublicKey.getParams().getG()) && getParams().getP().equals(dSAPublicKey.getParams().getP()) && getParams().getQ().equals(dSAPublicKey.getParams().getQ());
    }

    public String getAlgorithm() {
        return "DSA";
    }

    public byte[] getEncoded() {
        try {
            DSAParams dSAParams = this.dsaSpec;
            return dSAParams == null ? new OooOOO(new HISPj7KHQ7(C8922OooO0o.o00000O), (C8817OooO0o) new C8816OooO0Oo(this.y)).SJowARcXwM() : new OooOOO(new HISPj7KHQ7(C8922OooO0o.o00000O, new OooO00o(dSAParams.getP(), this.dsaSpec.getQ(), this.dsaSpec.getG())), (C8817OooO0o) new C8816OooO0Oo(this.y)).SJowARcXwM();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "X.509";
    }

    public DSAParams getParams() {
        return this.dsaSpec;
    }

    public BigInteger getY() {
        return this.y;
    }

    public int hashCode() {
        return ((getY().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getQ().hashCode();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("DSA Public Key");
        String Wja3o2vx62 = oOOO0O0O.oOOO00oO.OooO00o.Wja3o2vx62();
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("            y: ");
        stringBuffer.append(getY().toString(16));
        stringBuffer.append(Wja3o2vx62);
        return stringBuffer.toString();
    }

    public JDKDSAPublicKey(DSAPublicKey dSAPublicKey) {
        this.y = dSAPublicKey.getY();
        this.dsaSpec = dSAPublicKey.getParams();
    }

    public JDKDSAPublicKey(DSAPublicKeySpec dSAPublicKeySpec) {
        this.y = dSAPublicKeySpec.getY();
        this.dsaSpec = new DSAParameterSpec(dSAPublicKeySpec.getP(), dSAPublicKeySpec.getQ(), dSAPublicKeySpec.getG());
    }

    public JDKDSAPublicKey(OooOOO oooOOO) {
        try {
            this.y = ((C8816OooO0Oo) oooOOO.OooO0o0()).OooOOO0();
            if (isNotNull(oooOOO.OooO00o().OooO0OO())) {
                OooO00o OooO00o = OooO00o.OooO00o(oooOOO.OooO00o().OooO0OO());
                this.dsaSpec = new DSAParameterSpec(OooO00o.o0000OO0.OooOO0o(), OooO00o.o0000OO.OooOO0o(), OooO00o.o0000OOO.OooOO0o());
            }
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in DSA public key");
        }
    }

    public JDKDSAPublicKey(C10034OooO00o oooO00o) {
        this.y = oooO00o.Wja3o2vx62();
        this.dsaSpec = new DSAParameterSpec(oooO00o.HISPj7KHQ7().Wja3o2vx62(), oooO00o.HISPj7KHQ7().eyd3OXAZgV(), oooO00o.HISPj7KHQ7().HISPj7KHQ7());
    }
}
