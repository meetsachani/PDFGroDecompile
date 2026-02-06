package org.bouncycastle.jcajce.provider.asymmetric.dh;

import com.ironsource.d9;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oOO000oo.C8899Wja3o2vx62;
import oOOO0O0O.oOO000oo.DxDJysLV5r;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO00OOo.C8916DxDJysLV5r;
import oOOO0O0O.oOO00OOo.C8922OooO0o;
import oOOO0O0O.oOO00OOo.C8929eyd3OXAZgV;
import oOOO0O0O.oOO0OO0.HISPj7KHQ7;
import oOOO0O0O.oOOO00oO.C9190BsUTWEAMAI;
import oOOO0O0O.oOOO00oO.OooO00o;
import oOOO0O0O.ooooOOo0.C10030BsUTWEAMAI;
import oOOO0O0O.ooooOOo0.C10058R7N8DF4OVS;
import oOOO0O0O.ooooOOo0.C10062eyd3OXAZgV;

public class BCDHPublicKey implements DHPublicKey {
    static final long serialVersionUID = -216691575254424324L;
    private transient C10030BsUTWEAMAI dhPublicKey;
    private transient DHParameterSpec dhSpec;
    private transient OooOOO info;
    private BigInteger y;

    public BCDHPublicKey(BigInteger bigInteger, DHParameterSpec dHParameterSpec) {
        this.y = bigInteger;
        this.dhSpec = dHParameterSpec;
        this.dhPublicKey = dHParameterSpec instanceof HISPj7KHQ7 ? new C10030BsUTWEAMAI(bigInteger, ((HISPj7KHQ7) dHParameterSpec).HISPj7KHQ7()) : new C10030BsUTWEAMAI(bigInteger, new C10062eyd3OXAZgV(dHParameterSpec.getP(), dHParameterSpec.getG()));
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
        objectInputStream.defaultReadObject();
        this.dhSpec = new DHParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), objectInputStream.readInt());
        this.info = null;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.dhSpec.getP());
        objectOutputStream.writeObject(this.dhSpec.getG());
        objectOutputStream.writeInt(this.dhSpec.getL());
    }

    public C10030BsUTWEAMAI engineGetKeyParameters() {
        return this.dhPublicKey;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DHPublicKey)) {
            return false;
        }
        DHPublicKey dHPublicKey = (DHPublicKey) obj;
        return getY().equals(dHPublicKey.getY()) && getParams().getG().equals(dHPublicKey.getParams().getG()) && getParams().getP().equals(dHPublicKey.getParams().getP()) && getParams().getL() == dHPublicKey.getParams().getL();
    }

    public String getAlgorithm() {
        return "DH";
    }

    public byte[] getEncoded() {
        OooOOO oooOOO = this.info;
        if (oooOOO != null) {
            return Wja3o2vx62.OooOooo(oooOOO);
        }
        DHParameterSpec dHParameterSpec = this.dhSpec;
        if (!(dHParameterSpec instanceof HISPj7KHQ7) || ((HISPj7KHQ7) dHParameterSpec).Wja3o2vx62() == null) {
            return Wja3o2vx62.OooOooO(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(DxDJysLV5r.OooOooo, new C8899Wja3o2vx62(this.dhSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL()).BsUTWEAMAI()), new C8816OooO0Oo(this.y));
        }
        C10062eyd3OXAZgV HISPj7KHQ7 = ((HISPj7KHQ7) this.dhSpec).HISPj7KHQ7();
        C10058R7N8DF4OVS cWbN6pumKk = HISPj7KHQ7.cWbN6pumKk();
        return Wja3o2vx62.OooOooO(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(C8922OooO0o.o00000oO, new C8929eyd3OXAZgV(HISPj7KHQ7.BsUTWEAMAI(), HISPj7KHQ7.HISPj7KHQ7(), HISPj7KHQ7.R7N8DF4OVS(), HISPj7KHQ7.Wja3o2vx62(), cWbN6pumKk != null ? new C8916DxDJysLV5r(cWbN6pumKk.Wja3o2vx62(), cWbN6pumKk.HISPj7KHQ7()) : null).BsUTWEAMAI()), new C8816OooO0Oo(this.y));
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

    public int hashCode() {
        return ((getY().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getL();
    }

    public String toString() {
        BigInteger bigInteger = this.y;
        C10062eyd3OXAZgV eyd3oxazgv = new C10062eyd3OXAZgV(this.dhSpec.getP(), this.dhSpec.getG(), 0);
        StringBuffer stringBuffer = new StringBuffer("DH Public Key [");
        String Wja3o2vx62 = OooO00o.Wja3o2vx62();
        stringBuffer.append(new C9190BsUTWEAMAI(C3607eyd3OXAZgV.OooOOO(bigInteger.toByteArray(), eyd3oxazgv.BsUTWEAMAI().toByteArray(), eyd3oxazgv.HISPj7KHQ7().toByteArray())).toString());
        stringBuffer.append(d9.i.e);
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("             Y: ");
        stringBuffer.append(bigInteger.toString(16));
        stringBuffer.append(Wja3o2vx62);
        return stringBuffer.toString();
    }

    public BCDHPublicKey(DHPublicKey dHPublicKey) {
        this.y = dHPublicKey.getY();
        DHParameterSpec params = dHPublicKey.getParams();
        this.dhSpec = params;
        if (params instanceof HISPj7KHQ7) {
            this.dhPublicKey = new C10030BsUTWEAMAI(this.y, ((HISPj7KHQ7) params).HISPj7KHQ7());
        } else {
            this.dhPublicKey = new C10030BsUTWEAMAI(this.y, new C10062eyd3OXAZgV(this.dhSpec.getP(), this.dhSpec.getG()));
        }
    }

    public BCDHPublicKey(DHPublicKeySpec dHPublicKeySpec) {
        this.y = dHPublicKeySpec.getY();
        DHParameterSpec dHParameterSpec = new DHParameterSpec(dHPublicKeySpec.getP(), dHPublicKeySpec.getG());
        this.dhSpec = dHParameterSpec;
        if (dHParameterSpec instanceof HISPj7KHQ7) {
            this.dhPublicKey = new C10030BsUTWEAMAI(this.y, ((HISPj7KHQ7) dHParameterSpec).HISPj7KHQ7());
        } else {
            this.dhPublicKey = new C10030BsUTWEAMAI(this.y, new C10062eyd3OXAZgV(dHPublicKeySpec.getP(), dHPublicKeySpec.getG()));
        }
    }

    public BCDHPublicKey(OooOOO oooOOO) {
        C10030BsUTWEAMAI bsUTWEAMAI;
        this.info = oooOOO;
        try {
            this.y = ((C8816OooO0Oo) oooOOO.OooO0o0()).OooOOO0();
            C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(oooOOO.OooO00o().OooO0OO());
            C8812OooO OooO00o = oooOOO.OooO00o().OooO00o();
            if (OooO00o.OooO0oO(DxDJysLV5r.OooOooo) || isPKCSParam(OooOOO0)) {
                C8899Wja3o2vx62 OooO00o2 = C8899Wja3o2vx62.OooO00o(OooOOO0);
                BigInteger OooO0O0 = OooO00o2.OooO0O0();
                C8816OooO0Oo oooO0Oo = OooO00o2.o0000OO;
                C8816OooO0Oo oooO0Oo2 = OooO00o2.o0000OO0;
                if (OooO0O0 != null) {
                    this.dhSpec = new DHParameterSpec(oooO0Oo2.OooOO0o(), oooO0Oo.OooOO0o(), OooO00o2.OooO0O0().intValue());
                    bsUTWEAMAI = new C10030BsUTWEAMAI(this.y, new C10062eyd3OXAZgV(this.dhSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL()));
                } else {
                    this.dhSpec = new DHParameterSpec(oooO0Oo2.OooOO0o(), oooO0Oo.OooOO0o());
                    bsUTWEAMAI = new C10030BsUTWEAMAI(this.y, new C10062eyd3OXAZgV(this.dhSpec.getP(), this.dhSpec.getG(), 0));
                }
                this.dhPublicKey = bsUTWEAMAI;
            } else if (OooO00o.OooO0oO(C8922OooO0o.o00000oO)) {
                C8929eyd3OXAZgV eyd3oxazgv = OooOOO0 != null ? new C8929eyd3OXAZgV(C8827OooOOOo.OooOOO0(OooOOO0)) : null;
                C8916DxDJysLV5r OooO0o0 = eyd3oxazgv.OooO0o0();
                if (OooO0o0 != null) {
                    this.dhPublicKey = new C10030BsUTWEAMAI(this.y, new C10062eyd3OXAZgV(eyd3oxazgv.OooO0OO(), eyd3oxazgv.OooO00o(), eyd3oxazgv.OooO0Oo(), 160, 0, eyd3oxazgv.OooO0O0(), new C10058R7N8DF4OVS(OooO0o0.OooO0OO(), OooO0o0.OooO0O0().intValue())));
                } else {
                    this.dhPublicKey = new C10030BsUTWEAMAI(this.y, new C10062eyd3OXAZgV(eyd3oxazgv.OooO0OO(), eyd3oxazgv.OooO00o(), eyd3oxazgv.OooO0Oo(), 160, 0, eyd3oxazgv.OooO0O0(), (C10058R7N8DF4OVS) null));
                }
                this.dhSpec = new HISPj7KHQ7(this.dhPublicKey.HISPj7KHQ7());
            } else {
                throw new IllegalArgumentException("unknown algorithm type: " + OooO00o);
            }
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in DH public key");
        }
    }

    public BCDHPublicKey(C10030BsUTWEAMAI bsUTWEAMAI) {
        this.y = bsUTWEAMAI.Wja3o2vx62();
        this.dhSpec = new HISPj7KHQ7(bsUTWEAMAI.HISPj7KHQ7());
        this.dhPublicKey = bsUTWEAMAI;
    }
}
