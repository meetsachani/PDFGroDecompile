package org.bouncycastle.jcajce.provider.asymmetric.dh;

import com.ironsource.d9;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO000oo.C8899Wja3o2vx62;
import oOOO0O0O.oOO000oo.DxDJysLV5r;
import oOOO0O0O.oOO00OOo.C8916DxDJysLV5r;
import oOOO0O0O.oOO00OOo.C8922OooO0o;
import oOOO0O0O.oOO00OOo.C8929eyd3OXAZgV;
import oOOO0O0O.oOO0O0OO.BsUTWEAMAI;
import oOOO0O0O.oOO0OO.Wja3o2vx62;
import oOOO0O0O.oOO0OO0.HISPj7KHQ7;
import oOOO0O0O.oOOO00oO.C9190BsUTWEAMAI;
import oOOO0O0O.oOOO00oO.OooO00o;
import oOOO0O0O.ooooOOo0.C10031DxDJysLV5r;
import oOOO0O0O.ooooOOo0.C10058R7N8DF4OVS;
import oOOO0O0O.ooooOOo0.C10062eyd3OXAZgV;

public class BCDHPrivateKey implements DHPrivateKey, Wja3o2vx62 {
    static final long serialVersionUID = 311058815616901812L;
    private transient BsUTWEAMAI attrCarrier = new BsUTWEAMAI();
    private transient C10031DxDJysLV5r dhPrivateKey;
    private transient DHParameterSpec dhSpec;
    private transient oOOO0O0O.oOO000oo.BsUTWEAMAI info;
    private BigInteger x;

    public BCDHPrivateKey() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.dhSpec = new DHParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), objectInputStream.readInt());
        this.info = null;
        this.attrCarrier = new BsUTWEAMAI();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.dhSpec.getP());
        objectOutputStream.writeObject(this.dhSpec.getG());
        objectOutputStream.writeInt(this.dhSpec.getL());
    }

    public C10031DxDJysLV5r engineGetKeyParameters() {
        C10031DxDJysLV5r dxDJysLV5r = this.dhPrivateKey;
        if (dxDJysLV5r != null) {
            return dxDJysLV5r;
        }
        DHParameterSpec dHParameterSpec = this.dhSpec;
        return dHParameterSpec instanceof HISPj7KHQ7 ? new C10031DxDJysLV5r(this.x, ((HISPj7KHQ7) dHParameterSpec).HISPj7KHQ7()) : new C10031DxDJysLV5r(this.x, new C10062eyd3OXAZgV(dHParameterSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL()));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DHPrivateKey)) {
            return false;
        }
        DHPrivateKey dHPrivateKey = (DHPrivateKey) obj;
        return getX().equals(dHPrivateKey.getX()) && getParams().getG().equals(dHPrivateKey.getParams().getG()) && getParams().getP().equals(dHPrivateKey.getParams().getP()) && getParams().getL() == dHPrivateKey.getParams().getL();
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
        oOOO0O0O.oOO000oo.BsUTWEAMAI bsUTWEAMAI;
        try {
            oOOO0O0O.oOO000oo.BsUTWEAMAI bsUTWEAMAI2 = this.info;
            if (bsUTWEAMAI2 != null) {
                return bsUTWEAMAI2.SJowARcXwM();
            }
            DHParameterSpec dHParameterSpec = this.dhSpec;
            if (!(dHParameterSpec instanceof HISPj7KHQ7) || ((HISPj7KHQ7) dHParameterSpec).Wja3o2vx62() == null) {
                bsUTWEAMAI = new oOOO0O0O.oOO000oo.BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(DxDJysLV5r.OooOooo, new C8899Wja3o2vx62(this.dhSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL()).BsUTWEAMAI()), new C8816OooO0Oo(getX()), (C8829OooOOo0) null, (byte[]) null);
            } else {
                C10062eyd3OXAZgV HISPj7KHQ7 = ((HISPj7KHQ7) this.dhSpec).HISPj7KHQ7();
                C10058R7N8DF4OVS cWbN6pumKk = HISPj7KHQ7.cWbN6pumKk();
                bsUTWEAMAI = new oOOO0O0O.oOO000oo.BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(C8922OooO0o.o00000oO, new C8929eyd3OXAZgV(HISPj7KHQ7.BsUTWEAMAI(), HISPj7KHQ7.HISPj7KHQ7(), HISPj7KHQ7.R7N8DF4OVS(), HISPj7KHQ7.Wja3o2vx62(), cWbN6pumKk != null ? new C8916DxDJysLV5r(cWbN6pumKk.Wja3o2vx62(), cWbN6pumKk.HISPj7KHQ7()) : null).BsUTWEAMAI()), new C8816OooO0Oo(getX()), (C8829OooOOo0) null, (byte[]) null);
            }
            return bsUTWEAMAI.SJowARcXwM();
        } catch (Exception unused) {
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

    public int hashCode() {
        return ((getX().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getL();
    }

    public void setBagAttribute(C8812OooO oooO, C8877cWbN6pumKk cwbn6pumkk) {
        this.attrCarrier.setBagAttribute(oooO, cwbn6pumkk);
    }

    public String toString() {
        BigInteger bigInteger = this.x;
        C10062eyd3OXAZgV eyd3oxazgv = new C10062eyd3OXAZgV(this.dhSpec.getP(), this.dhSpec.getG(), 0);
        StringBuffer stringBuffer = new StringBuffer("DH Private Key [");
        String Wja3o2vx62 = OooO00o.Wja3o2vx62();
        BigInteger modPow = eyd3oxazgv.HISPj7KHQ7().modPow(bigInteger, eyd3oxazgv.BsUTWEAMAI());
        stringBuffer.append(new C9190BsUTWEAMAI(C3607eyd3OXAZgV.OooOOO(modPow.toByteArray(), eyd3oxazgv.BsUTWEAMAI().toByteArray(), eyd3oxazgv.HISPj7KHQ7().toByteArray())).toString());
        stringBuffer.append(d9.i.e);
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("              Y: ");
        stringBuffer.append(modPow.toString(16));
        stringBuffer.append(Wja3o2vx62);
        return stringBuffer.toString();
    }

    public BCDHPrivateKey(DHPrivateKey dHPrivateKey) {
        this.x = dHPrivateKey.getX();
        this.dhSpec = dHPrivateKey.getParams();
    }

    public BCDHPrivateKey(DHPrivateKeySpec dHPrivateKeySpec) {
        this.x = dHPrivateKeySpec.getX();
        this.dhSpec = new DHParameterSpec(dHPrivateKeySpec.getP(), dHPrivateKeySpec.getG());
    }

    public BCDHPrivateKey(oOOO0O0O.oOO000oo.BsUTWEAMAI bsUTWEAMAI) throws IOException {
        C10031DxDJysLV5r dxDJysLV5r;
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(bsUTWEAMAI.OooO0Oo().OooO0OO());
        C8812OooO OooO00o = bsUTWEAMAI.OooO0Oo().OooO00o();
        this.info = bsUTWEAMAI;
        this.x = ((C8816OooO0Oo) bsUTWEAMAI.OooO0oO()).OooOOO0();
        if (OooO00o.OooO0oO(DxDJysLV5r.OooOooo)) {
            C8899Wja3o2vx62 OooO00o2 = C8899Wja3o2vx62.OooO00o(OooOOO0);
            BigInteger OooO0O0 = OooO00o2.OooO0O0();
            C8816OooO0Oo oooO0Oo = OooO00o2.o0000OO;
            C8816OooO0Oo oooO0Oo2 = OooO00o2.o0000OO0;
            if (OooO0O0 != null) {
                this.dhSpec = new DHParameterSpec(oooO0Oo2.OooOO0o(), oooO0Oo.OooOO0o(), OooO00o2.OooO0O0().intValue());
                dxDJysLV5r = new C10031DxDJysLV5r(this.x, new C10062eyd3OXAZgV(oooO0Oo2.OooOO0o(), oooO0Oo.OooOO0o(), OooO00o2.OooO0O0().intValue()));
            } else {
                this.dhSpec = new DHParameterSpec(oooO0Oo2.OooOO0o(), oooO0Oo.OooOO0o());
                this.dhPrivateKey = new C10031DxDJysLV5r(this.x, new C10062eyd3OXAZgV(oooO0Oo2.OooOO0o(), oooO0Oo.OooOO0o(), 0));
                return;
            }
        } else if (OooO00o.OooO0oO(C8922OooO0o.o00000oO)) {
            C8929eyd3OXAZgV eyd3oxazgv = OooOOO0 != null ? new C8929eyd3OXAZgV(C8827OooOOOo.OooOOO0(OooOOO0)) : null;
            this.dhSpec = new HISPj7KHQ7(0, 0, eyd3oxazgv.OooO0OO(), eyd3oxazgv.OooO0Oo(), eyd3oxazgv.OooO00o(), eyd3oxazgv.OooO0O0());
            dxDJysLV5r = new C10031DxDJysLV5r(this.x, new C10062eyd3OXAZgV(eyd3oxazgv.OooO0OO(), eyd3oxazgv.OooO00o(), eyd3oxazgv.OooO0Oo(), 160, 0, eyd3oxazgv.OooO0O0(), (C10058R7N8DF4OVS) null));
        } else {
            throw new IllegalArgumentException("unknown algorithm type: " + OooO00o);
        }
        this.dhPrivateKey = dxDJysLV5r;
    }

    public BCDHPrivateKey(C10031DxDJysLV5r dxDJysLV5r) {
        this.x = dxDJysLV5r.Wja3o2vx62();
        this.dhSpec = new HISPj7KHQ7(dxDJysLV5r.HISPj7KHQ7());
    }
}
