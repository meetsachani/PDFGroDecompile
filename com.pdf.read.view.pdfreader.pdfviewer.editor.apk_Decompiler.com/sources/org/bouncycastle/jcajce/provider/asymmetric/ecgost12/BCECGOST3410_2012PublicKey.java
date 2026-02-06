package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO.R7N8DF4OVS;
import oOOO0O0O.oO.eyd3OXAZgV;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oO0oooOo.C8878eyd3OXAZgV;
import oOOO0O0O.oOO00.HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO00OOo.C8919OooO0O0;
import oOOO0O0O.oOO00OOo.C8924OyIbF7L6XB;
import oOOO0O0O.oOO00OOo.C8928cWbN6pumKk;
import oOOO0O0O.oOO0OOo.OooO;
import oOOO0O0O.oOO0OOo.SJowARcXwM;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.ooooOOo0.C10036OooO0OO;
import oOOO0O0O.ooooOOo0.C10040OooO0oO;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class BCECGOST3410_2012PublicKey implements ECPublicKey, org.bouncycastle.jce.interfaces.ECPublicKey {
    static final long serialVersionUID = 7026240464295649314L;
    private String algorithm;
    private transient C10040OooO0oO ecPublicKey;
    private transient ECParameterSpec ecSpec;
    private transient R7N8DF4OVS gostParams;
    private boolean withCompression;

    public BCECGOST3410_2012PublicKey(String str, C10040OooO0oO oooO0oO) {
        this.algorithm = str;
        this.ecPublicKey = oooO0oO;
        this.ecSpec = null;
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve, C10036OooO0OO oooO0OO) {
        return new ECParameterSpec(ellipticCurve, Wja3o2vx62.OooO(oooO0OO.Wja3o2vx62()), oooO0OO.DxDJysLV5r(), oooO0OO.eyd3OXAZgV().intValue());
    }

    private void extractBytes(byte[] bArr, int i, int i2, BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length < i) {
            byte[] bArr2 = new byte[i];
            System.arraycopy(byteArray, 0, bArr2, i - byteArray.length, byteArray.length);
            byteArray = bArr2;
        }
        for (int i3 = 0; i3 != i; i3++) {
            bArr[i2 + i3] = byteArray[(byteArray.length - 1) - i3];
        }
    }

    private void populateFromPubKeyInfo(OooOOO oooOOO) {
        C8812OooO OooO00o = oooOOO.OooO00o().OooO00o();
        C8878eyd3OXAZgV OooO0Oo = oooOOO.OooO0Oo();
        this.algorithm = "ECGOST3410-2012";
        try {
            byte[] bArr = ((C8821OooOO0) C8825OooOOO0.OooO0oo(OooO0Oo.OooOO0o())).o0000OO0;
            int i = OooO00o.OooO0oO(HISPj7KHQ7.DxDJysLV5r) ? 64 : 32;
            int i2 = i * 2;
            byte[] bArr2 = new byte[(i2 + 1)];
            bArr2[0] = 4;
            for (int i3 = 1; i3 <= i; i3++) {
                bArr2[i3] = bArr[i - i3];
                bArr2[i3 + i] = bArr[i2 - i3];
            }
            R7N8DF4OVS OooO0OO = R7N8DF4OVS.OooO0OO(oooOOO.OooO00o().OooO0OO());
            this.gostParams = OooO0OO;
            oOOO0O0O.oOO0OOOO.Wja3o2vx62 OooOO0O = DxDJysLV5r.OooOO0O(eyd3OXAZgV.BsUTWEAMAI(OooO0OO.OooO0Oo()));
            SJowARcXwM HISPj7KHQ7 = OooOO0O.HISPj7KHQ7();
            EllipticCurve OooO0oO = Wja3o2vx62.OooO0oO(HISPj7KHQ7);
            this.ecPublicKey = new C10040OooO0oO(HISPj7KHQ7.BsUTWEAMAI(bArr2), C9591OooOO0o.OooOOOO((oOOO0O0O.oOO0O0o0.HISPj7KHQ7) null, OooOO0O));
            this.ecSpec = new oOOO0O0O.oOO0OOOO.eyd3OXAZgV(eyd3OXAZgV.BsUTWEAMAI(this.gostParams.OooO0Oo()), OooO0oO, Wja3o2vx62.OooO(OooOO0O.Wja3o2vx62()), OooOO0O.DxDJysLV5r(), OooOO0O.eyd3OXAZgV());
        } catch (IOException unused) {
            throw new IllegalArgumentException("error recovering public key");
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        populateFromPubKeyInfo(OooOOO.OooO0OO(C8825OooOOO0.OooO0oo((byte[]) objectInputStream.readObject())));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public C10040OooO0oO engineGetKeyParameters() {
        return this.ecPublicKey;
    }

    public oOOO0O0O.oOO0OOOO.DxDJysLV5r engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? Wja3o2vx62.OooOOO0(eCParameterSpec) : ((oOOO0O0O.oOO0OOO.Wja3o2vx62) BouncyCastleProvider.CONFIGURATION).eyd3OXAZgV();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCECGOST3410_2012PublicKey)) {
            return false;
        }
        BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey = (BCECGOST3410_2012PublicKey) obj;
        return this.ecPublicKey.Wja3o2vx62().DxDJysLV5r(bCECGOST3410_2012PublicKey.ecPublicKey.Wja3o2vx62()) && engineGetSpec().equals(bCECGOST3410_2012PublicKey.engineGetSpec());
    }

    public String getAlgorithm() {
        return this.algorithm;
    }

    public byte[] getEncoded() {
        int i;
        C8812OooO oooO;
        C8877cWbN6pumKk cwbn6pumkk;
        OooO Wja3o2vx62 = this.ecPublicKey.Wja3o2vx62();
        Wja3o2vx62.Wja3o2vx62();
        BigInteger OooOO0O = Wja3o2vx62.Wja3o2vx62.OooOO0O();
        BigInteger OooOO0O2 = this.ecPublicKey.Wja3o2vx62().BsUTWEAMAI().OooOO0O();
        boolean z = OooOO0O.bitLength() > 256;
        C8877cWbN6pumKk gostParams2 = getGostParams();
        if (gostParams2 == null) {
            ECParameterSpec eCParameterSpec = this.ecSpec;
            if (eCParameterSpec instanceof oOOO0O0O.oOO0OOOO.eyd3OXAZgV) {
                C8812OooO R7N8DF4OVS = eyd3OXAZgV.R7N8DF4OVS(((oOOO0O0O.oOO0OOOO.eyd3OXAZgV) eCParameterSpec).HISPj7KHQ7());
                if (z) {
                    C8812OooO oooO2 = HISPj7KHQ7.Wja3o2vx62;
                } else {
                    cwbn6pumkk = new R7N8DF4OVS(R7N8DF4OVS, HISPj7KHQ7.HISPj7KHQ7);
                }
            } else {
                SJowARcXwM OooO0oo = Wja3o2vx62.OooO0oo(eCParameterSpec.getCurve());
                cwbn6pumkk = new C8928cWbN6pumKk(new C8924OyIbF7L6XB(OooO0oo, new C8919OooO0O0(Wja3o2vx62.OooOO0O(OooO0oo, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf((long) this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
            }
            gostParams2 = cwbn6pumkk;
        }
        int i2 = 64;
        if (z) {
            oooO = HISPj7KHQ7.DxDJysLV5r;
            i = 64;
            i2 = 128;
        } else {
            oooO = HISPj7KHQ7.eyd3OXAZgV;
            i = 32;
        }
        byte[] bArr = new byte[i2];
        int i3 = i2 / 2;
        extractBytes(bArr, i3, 0, OooOO0O);
        extractBytes(bArr, i3, i, OooOO0O2);
        try {
            return oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOooo(new OooOOO(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(oooO, gostParams2), (C8817OooO0o) new C8821OooOO0(bArr)));
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "X.509";
    }

    public R7N8DF4OVS getGostParams() {
        if (this.gostParams == null && (this.ecSpec instanceof oOOO0O0O.oOO0OOOO.eyd3OXAZgV)) {
            OooO Wja3o2vx62 = this.ecPublicKey.Wja3o2vx62();
            Wja3o2vx62.Wja3o2vx62();
            this.gostParams = Wja3o2vx62.Wja3o2vx62.OooOO0O().bitLength() > 256 ? new R7N8DF4OVS(eyd3OXAZgV.R7N8DF4OVS(((oOOO0O0O.oOO0OOOO.eyd3OXAZgV) this.ecSpec).HISPj7KHQ7()), HISPj7KHQ7.Wja3o2vx62) : new R7N8DF4OVS(eyd3OXAZgV.R7N8DF4OVS(((oOOO0O0O.oOO0OOOO.eyd3OXAZgV) this.ecSpec).HISPj7KHQ7()), HISPj7KHQ7.HISPj7KHQ7);
        }
        return this.gostParams;
    }

    public oOOO0O0O.oOO0OOOO.DxDJysLV5r getParameters() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        if (eCParameterSpec == null) {
            return null;
        }
        return Wja3o2vx62.OooOOO0(eCParameterSpec);
    }

    public ECParameterSpec getParams() {
        return this.ecSpec;
    }

    public OooO getQ() {
        return this.ecSpec == null ? this.ecPublicKey.Wja3o2vx62().OooO0o().eyd3OXAZgV() : this.ecPublicKey.Wja3o2vx62();
    }

    public ECPoint getW() {
        return Wja3o2vx62.OooO(this.ecPublicKey.Wja3o2vx62());
    }

    public int hashCode() {
        return this.ecPublicKey.Wja3o2vx62().hashCode() ^ engineGetSpec().hashCode();
    }

    public void setPointFormat(String str) {
        this.withCompression = !"UNCOMPRESSED".equalsIgnoreCase(str);
    }

    public String toString() {
        return C9591OooOO0o.Oooo000(this.algorithm, this.ecPublicKey.Wja3o2vx62(), engineGetSpec());
    }

    public BCECGOST3410_2012PublicKey(String str, C10040OooO0oO oooO0oO, ECParameterSpec eCParameterSpec) {
        this.algorithm = "ECGOST3410-2012";
        C10036OooO0OO HISPj7KHQ7 = oooO0oO.HISPj7KHQ7();
        this.algorithm = str;
        this.ecPublicKey = oooO0oO;
        if (eCParameterSpec == null) {
            SJowARcXwM HISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7();
            HISPj7KHQ7.BsUTWEAMAI();
            this.ecSpec = createSpec(Wja3o2vx62.OooO0oO(HISPj7KHQ72), HISPj7KHQ7);
            return;
        }
        this.ecSpec = eCParameterSpec;
    }

    public BCECGOST3410_2012PublicKey(String str, C10040OooO0oO oooO0oO, oOOO0O0O.oOO0OOOO.DxDJysLV5r dxDJysLV5r) {
        ECParameterSpec OooOO0o;
        this.algorithm = "ECGOST3410-2012";
        C10036OooO0OO HISPj7KHQ7 = oooO0oO.HISPj7KHQ7();
        this.algorithm = str;
        this.ecPublicKey = oooO0oO;
        if (dxDJysLV5r == null) {
            SJowARcXwM HISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7();
            HISPj7KHQ7.BsUTWEAMAI();
            OooOO0o = createSpec(Wja3o2vx62.OooO0oO(HISPj7KHQ72), HISPj7KHQ7);
        } else {
            OooOO0o = Wja3o2vx62.OooOO0o(Wja3o2vx62.OooO0oO(dxDJysLV5r.HISPj7KHQ7()), dxDJysLV5r);
        }
        this.ecSpec = OooOO0o;
    }

    public BCECGOST3410_2012PublicKey(ECPublicKey eCPublicKey) {
        this.algorithm = "ECGOST3410-2012";
        this.algorithm = eCPublicKey.getAlgorithm();
        ECParameterSpec params = eCPublicKey.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new C10040OooO0oO(Wja3o2vx62.OooOO0(params, eCPublicKey.getW()), Wja3o2vx62.OooOoO0((oOOO0O0O.oOO0O0o0.HISPj7KHQ7) null, eCPublicKey.getParams()));
    }

    public BCECGOST3410_2012PublicKey(ECPublicKeySpec eCPublicKeySpec) {
        this.algorithm = "ECGOST3410-2012";
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new C10040OooO0oO(Wja3o2vx62.OooOO0(params, eCPublicKeySpec.getW()), Wja3o2vx62.OooOoO0((oOOO0O0O.oOO0O0o0.HISPj7KHQ7) null, eCPublicKeySpec.getParams()));
    }

    public BCECGOST3410_2012PublicKey(OooOOO oooOOO) {
        this.algorithm = "ECGOST3410-2012";
        populateFromPubKeyInfo(oooOOO);
    }

    public BCECGOST3410_2012PublicKey(oOOO0O0O.oOO0OOOO.R7N8DF4OVS r7n8df4ovs, oOOO0O0O.oOO0O0o0.HISPj7KHQ7 hISPj7KHQ7) {
        this.algorithm = "ECGOST3410-2012";
        throw null;
    }

    public BCECGOST3410_2012PublicKey(BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey) {
        this.algorithm = "ECGOST3410-2012";
        this.ecPublicKey = bCECGOST3410_2012PublicKey.ecPublicKey;
        this.ecSpec = bCECGOST3410_2012PublicKey.ecSpec;
        this.withCompression = bCECGOST3410_2012PublicKey.withCompression;
        this.gostParams = bCECGOST3410_2012PublicKey.gostParams;
    }
}
