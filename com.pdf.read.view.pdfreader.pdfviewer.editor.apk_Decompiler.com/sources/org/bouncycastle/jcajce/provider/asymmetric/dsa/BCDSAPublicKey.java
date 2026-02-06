package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import com.ironsource.d9;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAParameterSpec;
import java.security.spec.DSAPublicKeySpec;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8854OoooO;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO00OOo.C8922OooO0o;
import oOOO0O0O.oOOO00oO.OooO00o;
import oOOO0O0O.ooooOOo0.C10034OooO00o;
import oOOO0O0O.ooooOoOO.C10063HISPj7KHQ7;

public class BCDSAPublicKey implements DSAPublicKey {
    private static BigInteger ZERO = BigInteger.valueOf(0);
    private static final long serialVersionUID = 1752452449903495175L;
    private transient DSAParams dsaSpec;
    private transient C10034OooO00o lwKeyParams;
    private BigInteger y;

    public BCDSAPublicKey(DSAPublicKey dSAPublicKey) {
        this.y = dSAPublicKey.getY();
        this.dsaSpec = dSAPublicKey.getParams();
        this.lwKeyParams = new C10034OooO00o(this.y, C10063HISPj7KHQ7.Wja3o2vx62(this.dsaSpec));
    }

    private boolean isNotNull(C8877cWbN6pumKk cwbn6pumkk) {
        return cwbn6pumkk != null && !C8854OoooO.o0000OO0.OooO0oO(cwbn6pumkk.BsUTWEAMAI());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        BigInteger bigInteger = (BigInteger) objectInputStream.readObject();
        if (bigInteger.equals(ZERO)) {
            this.dsaSpec = null;
        } else {
            this.dsaSpec = new DSAParameterSpec(bigInteger, (BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject());
        }
        this.lwKeyParams = new C10034OooO00o(this.y, C10063HISPj7KHQ7.Wja3o2vx62(this.dsaSpec));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        BigInteger g;
        objectOutputStream.defaultWriteObject();
        DSAParams dSAParams = this.dsaSpec;
        if (dSAParams == null) {
            g = ZERO;
        } else {
            objectOutputStream.writeObject(dSAParams.getP());
            objectOutputStream.writeObject(this.dsaSpec.getQ());
            g = this.dsaSpec.getG();
        }
        objectOutputStream.writeObject(g);
    }

    public C10034OooO00o engineGetKeyParameters() {
        return this.lwKeyParams;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DSAPublicKey)) {
            return false;
        }
        DSAPublicKey dSAPublicKey = (DSAPublicKey) obj;
        return this.dsaSpec != null ? getY().equals(dSAPublicKey.getY()) && dSAPublicKey.getParams() != null && getParams().getG().equals(dSAPublicKey.getParams().getG()) && getParams().getP().equals(dSAPublicKey.getParams().getP()) && getParams().getQ().equals(dSAPublicKey.getParams().getQ()) : getY().equals(dSAPublicKey.getY()) && dSAPublicKey.getParams() == null;
    }

    public String getAlgorithm() {
        return "DSA";
    }

    public byte[] getEncoded() {
        DSAParams dSAParams = this.dsaSpec;
        if (dSAParams == null) {
            return Wja3o2vx62.OooOooO(new HISPj7KHQ7(C8922OooO0o.o00000O), new C8816OooO0Oo(this.y));
        }
        C8812OooO oooO = C8922OooO0o.o00000O;
        BigInteger p = dSAParams.getP();
        BigInteger q = this.dsaSpec.getQ();
        BigInteger g = this.dsaSpec.getG();
        C8816OooO0Oo oooO0Oo = new C8816OooO0Oo(p);
        C8816OooO0Oo oooO0Oo2 = new C8816OooO0Oo(q);
        C8816OooO0Oo oooO0Oo3 = new C8816OooO0Oo(g);
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(3);
        sJowARcXwM.HISPj7KHQ7(oooO0Oo);
        sJowARcXwM.HISPj7KHQ7(oooO0Oo2);
        sJowARcXwM.HISPj7KHQ7(oooO0Oo3);
        return Wja3o2vx62.OooOooO(new HISPj7KHQ7(oooO, new C8862OoooOoO(sJowARcXwM)), new C8816OooO0Oo(this.y));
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
        return this.dsaSpec != null ? ((getY().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getQ().hashCode() : getY().hashCode();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("DSA Public Key [");
        String Wja3o2vx62 = OooO00o.Wja3o2vx62();
        stringBuffer.append(C10063HISPj7KHQ7.HISPj7KHQ7(this.y, getParams()));
        stringBuffer.append(d9.i.e);
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("            Y: ");
        stringBuffer.append(getY().toString(16));
        stringBuffer.append(Wja3o2vx62);
        return stringBuffer.toString();
    }

    public BCDSAPublicKey(DSAPublicKeySpec dSAPublicKeySpec) {
        this.y = dSAPublicKeySpec.getY();
        this.dsaSpec = new DSAParameterSpec(dSAPublicKeySpec.getP(), dSAPublicKeySpec.getQ(), dSAPublicKeySpec.getG());
        this.lwKeyParams = new C10034OooO00o(this.y, C10063HISPj7KHQ7.Wja3o2vx62(this.dsaSpec));
    }

    public BCDSAPublicKey(OooOOO oooOOO) {
        try {
            this.y = ((C8816OooO0Oo) oooOOO.OooO0o0()).OooOOO0();
            if (isNotNull(oooOOO.OooO00o().OooO0OO())) {
                oOOO0O0O.oOO00OOO.OooO00o OooO00o = oOOO0O0O.oOO00OOO.OooO00o.OooO00o(oooOOO.OooO00o().OooO0OO());
                this.dsaSpec = new DSAParameterSpec(OooO00o.o0000OO0.OooOO0o(), OooO00o.o0000OO.OooOO0o(), OooO00o.o0000OOO.OooOO0o());
            } else {
                this.dsaSpec = null;
            }
            this.lwKeyParams = new C10034OooO00o(this.y, C10063HISPj7KHQ7.Wja3o2vx62(this.dsaSpec));
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in DSA public key");
        }
    }

    public BCDSAPublicKey(C10034OooO00o oooO00o) {
        this.y = oooO00o.Wja3o2vx62();
        this.dsaSpec = oooO00o.HISPj7KHQ7() != null ? new DSAParameterSpec(oooO00o.HISPj7KHQ7().Wja3o2vx62(), oooO00o.HISPj7KHQ7().eyd3OXAZgV(), oooO00o.HISPj7KHQ7().HISPj7KHQ7()) : null;
        this.lwKeyParams = oooO00o;
    }
}
