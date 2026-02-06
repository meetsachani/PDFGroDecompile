package org.bouncycastle.jcajce.provider.asymmetric.ecgost;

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
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO00OOo.C8919OooO0O0;
import oOOO0O0O.oOO00OOo.C8924OyIbF7L6XB;
import oOOO0O0O.oOO00OOo.C8928cWbN6pumKk;
import oOOO0O0O.oOO0O0o0.HISPj7KHQ7;
import oOOO0O0O.oOO0OOo.OooO;
import oOOO0O0O.oOO0OOo.SJowARcXwM;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.ooooOOo0.C10036OooO0OO;
import oOOO0O0O.ooooOOo0.C10040OooO0oO;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class BCECGOST3410PublicKey implements ECPublicKey, org.bouncycastle.jce.interfaces.ECPublicKey {
    static final long serialVersionUID = 7026240464295649314L;
    private String algorithm;
    private transient C10040OooO0oO ecPublicKey;
    private transient ECParameterSpec ecSpec;
    private transient C8877cWbN6pumKk gostParams;
    private boolean withCompression;

    public BCECGOST3410PublicKey(String str, C10040OooO0oO oooO0oO) {
        this.algorithm = str;
        this.ecPublicKey = oooO0oO;
        this.ecSpec = null;
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve, C10036OooO0OO oooO0OO) {
        return new ECParameterSpec(ellipticCurve, Wja3o2vx62.OooO(oooO0OO.Wja3o2vx62()), oooO0OO.DxDJysLV5r(), oooO0OO.eyd3OXAZgV().intValue());
    }

    private void extractBytes(byte[] bArr, int i, BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length < 32) {
            byte[] bArr2 = new byte[32];
            System.arraycopy(byteArray, 0, bArr2, 32 - byteArray.length, byteArray.length);
            byteArray = bArr2;
        }
        for (int i2 = 0; i2 != 32; i2++) {
            bArr[i + i2] = byteArray[(byteArray.length - 1) - i2];
        }
    }

    private void populateFromPubKeyInfo(OooOOO oooOOO) {
        C8812OooO oooO;
        C8878eyd3OXAZgV OooO0Oo = oooOOO.OooO0Oo();
        this.algorithm = "ECGOST3410";
        try {
            byte[] bArr = ((C8821OooOO0) C8825OooOOO0.OooO0oo(OooO0Oo.OooOO0o())).o0000OO0;
            byte[] bArr2 = new byte[65];
            bArr2[0] = 4;
            for (int i = 1; i <= 32; i++) {
                bArr2[i] = bArr[32 - i];
                bArr2[i + 32] = bArr[64 - i];
            }
            boolean z = oooOOO.OooO00o().OooO0OO() instanceof C8812OooO;
            C8877cWbN6pumKk OooO0OO = oooOOO.OooO00o().OooO0OO();
            if (z) {
                oooO = C8812OooO.OooOOOO(OooO0OO);
                this.gostParams = oooO;
            } else {
                R7N8DF4OVS OooO0OO2 = R7N8DF4OVS.OooO0OO(OooO0OO);
                this.gostParams = OooO0OO2;
                oooO = OooO0OO2.OooO0Oo();
            }
            oOOO0O0O.oOO0OOOO.Wja3o2vx62 OooOO0O = DxDJysLV5r.OooOO0O(eyd3OXAZgV.BsUTWEAMAI(oooO));
            SJowARcXwM HISPj7KHQ7 = OooOO0O.HISPj7KHQ7();
            EllipticCurve OooO0oO = Wja3o2vx62.OooO0oO(HISPj7KHQ7);
            this.ecPublicKey = new C10040OooO0oO(HISPj7KHQ7.BsUTWEAMAI(bArr2), C9591OooOO0o.OooOOOO((HISPj7KHQ7) null, OooOO0O));
            this.ecSpec = new oOOO0O0O.oOO0OOOO.eyd3OXAZgV(eyd3OXAZgV.BsUTWEAMAI(oooO), OooO0oO, Wja3o2vx62.OooO(OooOO0O.Wja3o2vx62()), OooOO0O.DxDJysLV5r(), OooOO0O.eyd3OXAZgV());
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
        if (!(obj instanceof BCECGOST3410PublicKey)) {
            return false;
        }
        BCECGOST3410PublicKey bCECGOST3410PublicKey = (BCECGOST3410PublicKey) obj;
        return this.ecPublicKey.Wja3o2vx62().DxDJysLV5r(bCECGOST3410PublicKey.ecPublicKey.Wja3o2vx62()) && engineGetSpec().equals(bCECGOST3410PublicKey.engineGetSpec());
    }

    public String getAlgorithm() {
        return this.algorithm;
    }

    public byte[] getEncoded() {
        C8877cWbN6pumKk cwbn6pumkk;
        C8877cWbN6pumKk gostParams2 = getGostParams();
        if (gostParams2 == null) {
            ECParameterSpec eCParameterSpec = this.ecSpec;
            if (eCParameterSpec instanceof oOOO0O0O.oOO0OOOO.eyd3OXAZgV) {
                cwbn6pumkk = new R7N8DF4OVS(eyd3OXAZgV.R7N8DF4OVS(((oOOO0O0O.oOO0OOOO.eyd3OXAZgV) eCParameterSpec).HISPj7KHQ7()), oOOO0O0O.oO.HISPj7KHQ7.OooO0Oo);
            } else {
                SJowARcXwM OooO0oo = Wja3o2vx62.OooO0oo(eCParameterSpec.getCurve());
                cwbn6pumkk = new C8928cWbN6pumKk(new C8924OyIbF7L6XB(OooO0oo, new C8919OooO0O0(Wja3o2vx62.OooOO0O(OooO0oo, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf((long) this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
            }
            gostParams2 = cwbn6pumkk;
        }
        OooO Wja3o2vx62 = this.ecPublicKey.Wja3o2vx62();
        Wja3o2vx62.Wja3o2vx62();
        BigInteger OooOO0O = Wja3o2vx62.Wja3o2vx62.OooOO0O();
        BigInteger OooOO0O2 = this.ecPublicKey.Wja3o2vx62().BsUTWEAMAI().OooOO0O();
        byte[] bArr = new byte[64];
        extractBytes(bArr, 0, OooOO0O);
        extractBytes(bArr, 32, OooOO0O2);
        try {
            return oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOooo(new OooOOO(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(oOOO0O0O.oO.HISPj7KHQ7.OooO00o, gostParams2), (C8817OooO0o) new C8821OooOO0(bArr)));
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "X.509";
    }

    public C8877cWbN6pumKk getGostParams() {
        if (this.gostParams == null) {
            ECParameterSpec eCParameterSpec = this.ecSpec;
            if (eCParameterSpec instanceof oOOO0O0O.oOO0OOOO.eyd3OXAZgV) {
                this.gostParams = new R7N8DF4OVS(eyd3OXAZgV.R7N8DF4OVS(((oOOO0O0O.oOO0OOOO.eyd3OXAZgV) eCParameterSpec).HISPj7KHQ7()), oOOO0O0O.oO.HISPj7KHQ7.OooO0Oo);
            }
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

    public BCECGOST3410PublicKey(String str, C10040OooO0oO oooO0oO, ECParameterSpec eCParameterSpec) {
        this.algorithm = "ECGOST3410";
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

    public BCECGOST3410PublicKey(String str, C10040OooO0oO oooO0oO, oOOO0O0O.oOO0OOOO.DxDJysLV5r dxDJysLV5r) {
        ECParameterSpec OooOO0o;
        this.algorithm = "ECGOST3410";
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

    public BCECGOST3410PublicKey(ECPublicKey eCPublicKey) {
        this.algorithm = "ECGOST3410";
        this.algorithm = eCPublicKey.getAlgorithm();
        ECParameterSpec params = eCPublicKey.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new C10040OooO0oO(Wja3o2vx62.OooOO0(params, eCPublicKey.getW()), Wja3o2vx62.OooOoO0((HISPj7KHQ7) null, eCPublicKey.getParams()));
    }

    public BCECGOST3410PublicKey(ECPublicKeySpec eCPublicKeySpec) {
        this.algorithm = "ECGOST3410";
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new C10040OooO0oO(Wja3o2vx62.OooOO0(params, eCPublicKeySpec.getW()), Wja3o2vx62.OooOoO0((HISPj7KHQ7) null, eCPublicKeySpec.getParams()));
    }

    public BCECGOST3410PublicKey(OooOOO oooOOO) {
        this.algorithm = "ECGOST3410";
        populateFromPubKeyInfo(oooOOO);
    }

    public BCECGOST3410PublicKey(oOOO0O0O.oOO0OOOO.R7N8DF4OVS r7n8df4ovs, HISPj7KHQ7 hISPj7KHQ7) {
        this.algorithm = "ECGOST3410";
        throw null;
    }

    public BCECGOST3410PublicKey(BCECGOST3410PublicKey bCECGOST3410PublicKey) {
        this.algorithm = "ECGOST3410";
        this.ecPublicKey = bCECGOST3410PublicKey.ecPublicKey;
        this.ecSpec = bCECGOST3410PublicKey.ecSpec;
        this.withCompression = bCECGOST3410PublicKey.withCompression;
        this.gostParams = bCECGOST3410PublicKey.gostParams;
    }
}
