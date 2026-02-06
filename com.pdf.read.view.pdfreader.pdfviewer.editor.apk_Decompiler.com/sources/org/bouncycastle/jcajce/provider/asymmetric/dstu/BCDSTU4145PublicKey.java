package org.bouncycastle.jcajce.provider.asymmetric.dstu;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO00O0O.BsUTWEAMAI;
import oOOO0O0O.oOO00O0O.DxDJysLV5r;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO00OOo.C8919OooO0O0;
import oOOO0O0O.oOO00OOo.C8924OyIbF7L6XB;
import oOOO0O0O.oOO00OOo.C8928cWbN6pumKk;
import oOOO0O0O.oOO0OOOO.R7N8DF4OVS;
import oOOO0O0O.oOO0OOOO.eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.OooO;
import oOOO0O0O.oOO0OOo.SJowARcXwM;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.ooooOOo0.C10036OooO0OO;
import oOOO0O0O.ooooOOo0.C10040OooO0oO;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class BCDSTU4145PublicKey implements ECPublicKey, org.bouncycastle.jce.interfaces.ECPublicKey {
    static final long serialVersionUID = 7026240464295649314L;
    private String algorithm;
    private transient DxDJysLV5r dstuParams;
    private transient C10040OooO0oO ecPublicKey;
    private transient ECParameterSpec ecSpec;
    private boolean withCompression;

    public BCDSTU4145PublicKey(String str, C10040OooO0oO oooO0oO) {
        this.algorithm = str;
        this.ecPublicKey = oooO0oO;
        this.ecSpec = null;
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve, C10036OooO0OO oooO0OO) {
        return new ECParameterSpec(ellipticCurve, Wja3o2vx62.OooO(oooO0OO.Wja3o2vx62()), oooO0OO.DxDJysLV5r(), oooO0OO.eyd3OXAZgV().intValue());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: java.security.spec.ECParameterSpec} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: oOOO0O0O.oOO0OOOO.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v22, resolved type: oOOO0O0O.oOO0OOOO.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v9, resolved type: oOOO0O0O.oOO0OOOO.eyd3OXAZgV} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void populateFromPubKeyInfo(oOOO0O0O.oOO00OOO.OooOOO r14) {
        /*
            r13 = this;
            oOOO0O0O.oO0oooOo.eyd3OXAZgV r0 = r14.OooO0Oo()
            java.lang.String r1 = "DSTU4145"
            r13.algorithm = r1
            byte[] r0 = r0.OooOO0o()     // Catch:{ IOException -> 0x017f }
            oOOO0O0O.oO0oooOo.OooOOO0 r0 = oOOO0O0O.oO0oooOo.C8825OooOOO0.OooO0oo(r0)     // Catch:{ IOException -> 0x017f }
            oOOO0O0O.oO0oooOo.OooOO0 r0 = (oOOO0O0O.oO0oooOo.C8821OooOO0) r0     // Catch:{ IOException -> 0x017f }
            byte[] r0 = r0.o0000OO0
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r1 = r14.OooO00o()
            oOOO0O0O.oO0oooOo.OooO r1 = r1.OooO00o()
            oOOO0O0O.oO0oooOo.OooO r2 = oOOO0O0O.oOO00O0O.BsUTWEAMAI.HISPj7KHQ7
            boolean r1 = r1.OooO0oO(r2)
            if (r1 == 0) goto L_0x0027
            r13.reverseBytes(r0)
        L_0x0027:
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r1 = r14.OooO00o()
            oOOO0O0O.oO0oooOo.cWbN6pumKk r1 = r1.OooO0OO()
            oOOO0O0O.oO0oooOo.OooOOOo r1 = oOOO0O0O.oO0oooOo.C8827OooOOOo.OooOOO0(r1)
            r3 = 0
            oOOO0O0O.oO0oooOo.cWbN6pumKk r3 = r1.OooOOOO(r3)
            boolean r3 = r3 instanceof oOOO0O0O.oO0oooOo.C8816OooO0Oo
            r4 = 0
            if (r3 == 0) goto L_0x005d
            oOOO0O0O.oOO00OOo.OyIbF7L6XB r14 = oOOO0O0O.oOO00OOo.C8924OyIbF7L6XB.OooO0Oo(r1)
            oOOO0O0O.oOO0OOOO.DxDJysLV5r r1 = new oOOO0O0O.oOO0OOOO.DxDJysLV5r
            oOOO0O0O.oOO0OOo.SJowARcXwM r6 = r14.OooO00o()
            oOOO0O0O.oOO0OOo.OooO r7 = r14.OooO0O0()
            java.math.BigInteger r8 = r14.OooO0o0()
            java.math.BigInteger r9 = r14.OooO0OO()
            byte[] r10 = r14.OooO0o()
            r5 = r1
            r5.<init>(r6, r7, r8, r9, r10)
            goto L_0x0101
        L_0x005d:
            oOOO0O0O.oOO00O0O.DxDJysLV5r r1 = oOOO0O0O.oOO00O0O.DxDJysLV5r.OooO0Oo(r1)
            r13.dstuParams = r1
            boolean r1 = r1.OooO0o()
            if (r1 == 0) goto L_0x0094
            oOOO0O0O.oOO00O0O.DxDJysLV5r r14 = r13.dstuParams
            oOOO0O0O.oO0oooOo.OooO r14 = r14.OooO0o0()
            oOOO0O0O.ooooOOo0.OooO0OO r1 = oOOO0O0O.oOO00O0O.eyd3OXAZgV.HISPj7KHQ7(r14)
            oOOO0O0O.oOO0OOOO.Wja3o2vx62 r2 = new oOOO0O0O.oOO0OOOO.Wja3o2vx62
            java.lang.String r6 = r14.OooOOO()
            oOOO0O0O.oOO0OOo.SJowARcXwM r7 = r1.HISPj7KHQ7()
            oOOO0O0O.oOO0OOo.OooO r8 = r1.Wja3o2vx62()
            java.math.BigInteger r9 = r1.DxDJysLV5r()
            java.math.BigInteger r10 = r1.eyd3OXAZgV()
            byte[] r11 = r1.BsUTWEAMAI()
            r5 = r2
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r1 = r2
        L_0x0092:
            r14 = r4
            goto L_0x0101
        L_0x0094:
            oOOO0O0O.oOO00O0O.DxDJysLV5r r1 = r13.dstuParams
            oOOO0O0O.oOO00O0O.Wja3o2vx62 r1 = r1.OooO0OO()
            oOOO0O0O.oO0oooOo.OooOO0 r3 = r1.o0000OOo
            byte[] r3 = r3.o0000OO0
            byte[] r3 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0o(r3)
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r5 = r14.OooO00o()
            oOOO0O0O.oO0oooOo.OooO r5 = r5.OooO00o()
            boolean r5 = r5.OooO0oO(r2)
            if (r5 == 0) goto L_0x00b3
            r13.reverseBytes(r3)
        L_0x00b3:
            oOOO0O0O.oOO0OOo.R7N8DF4OVS r5 = new oOOO0O0O.oOO0OOo.R7N8DF4OVS
            oOOO0O0O.oOO00O0O.HISPj7KHQ7 r6 = r1.o0000OO
            int r7 = r6.OooO0o0()
            int r8 = r6.OooO0O0()
            int r9 = r6.OooO0OO()
            int r10 = r6.OooO0Oo()
            oOOO0O0O.oO0oooOo.OooO0Oo r6 = r1.o0000OOO
            java.math.BigInteger r11 = r6.OooOOO0()
            java.math.BigInteger r12 = new java.math.BigInteger
            r6 = 1
            r12.<init>(r6, r3)
            r6 = r5
            r6.<init>((int) r7, (int) r8, (int) r9, (int) r10, (java.math.BigInteger) r11, (java.math.BigInteger) r12)
            oOOO0O0O.oO0oooOo.OooOO0 r3 = r1.o0000Oo
            byte[] r3 = r3.o0000OO0
            byte[] r3 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0o(r3)
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r14 = r14.OooO00o()
            oOOO0O0O.oO0oooOo.OooO r14 = r14.OooO00o()
            boolean r14 = r14.OooO0oO(r2)
            if (r14 == 0) goto L_0x00f0
            r13.reverseBytes(r3)
        L_0x00f0:
            oOOO0O0O.oOO0OOOO.DxDJysLV5r r14 = new oOOO0O0O.oOO0OOOO.DxDJysLV5r
            oOOO0O0O.oOO0OOo.OooO r2 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOOo(r5, r3)
            oOOO0O0O.oO0oooOo.OooO0Oo r1 = r1.o0000Oo0
            java.math.BigInteger r1 = r1.OooOOO0()
            r14.<init>(r5, r2, r1)
            r1 = r14
            goto L_0x0092
        L_0x0101:
            oOOO0O0O.oOO0OOo.SJowARcXwM r2 = r1.HISPj7KHQ7()
            java.security.spec.EllipticCurve r7 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0oO(r2)
            oOOO0O0O.oOO00O0O.DxDJysLV5r r3 = r13.dstuParams
            if (r3 == 0) goto L_0x014a
            oOOO0O0O.oOO0OOo.OooO r14 = r1.Wja3o2vx62()
            java.security.spec.ECPoint r8 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO(r14)
            oOOO0O0O.oOO00O0O.DxDJysLV5r r14 = r13.dstuParams
            boolean r14 = r14.OooO0o()
            if (r14 == 0) goto L_0x0138
            oOOO0O0O.oOO00O0O.DxDJysLV5r r14 = r13.dstuParams
            oOOO0O0O.oO0oooOo.OooO r14 = r14.OooO0o0()
            java.lang.String r6 = r14.OooOOO()
            oOOO0O0O.oOO0OOOO.eyd3OXAZgV r14 = new oOOO0O0O.oOO0OOOO.eyd3OXAZgV
            java.math.BigInteger r9 = r1.DxDJysLV5r()
            java.math.BigInteger r10 = r1.eyd3OXAZgV()
            r5 = r14
            r5.<init>(r6, r7, r8, r9, r10)
        L_0x0135:
            r13.ecSpec = r14
            goto L_0x016d
        L_0x0138:
            java.security.spec.ECParameterSpec r14 = new java.security.spec.ECParameterSpec
            java.math.BigInteger r3 = r1.DxDJysLV5r()
            java.math.BigInteger r1 = r1.eyd3OXAZgV()
            int r1 = r1.intValue()
            r14.<init>(r7, r8, r3, r1)
            goto L_0x0135
        L_0x014a:
            java.security.spec.ECParameterSpec r1 = new java.security.spec.ECParameterSpec
            oOOO0O0O.oOO0OOo.SJowARcXwM r3 = r14.OooO00o()
            java.security.spec.EllipticCurve r3 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0oO(r3)
            oOOO0O0O.oOO0OOo.OooO r5 = r14.OooO0O0()
            java.security.spec.ECPoint r5 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO(r5)
            java.math.BigInteger r6 = r14.OooO0o0()
            java.math.BigInteger r14 = r14.OooO0OO()
            int r14 = r14.intValue()
            r1.<init>(r3, r5, r6, r14)
            r13.ecSpec = r1
        L_0x016d:
            oOOO0O0O.ooooOOo0.OooO0oO r14 = new oOOO0O0O.ooooOOo0.OooO0oO
            oOOO0O0O.oOO0OOo.OooO r0 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOOo(r2, r0)
            java.security.spec.ECParameterSpec r1 = r13.ecSpec
            oOOO0O0O.ooooOOo0.OooO0OO r1 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOoO0(r4, r1)
            r14.<init>(r0, r1)
            r13.ecPublicKey = r14
            return
        L_0x017f:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "error recovering public key"
            r14.<init>(r0)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.dstu.BCDSTU4145PublicKey.populateFromPubKeyInfo(oOOO0O0O.oOO00OOO.OooOOO):void");
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        populateFromPubKeyInfo(OooOOO.OooO0OO(C8825OooOOO0.OooO0oo((byte[]) objectInputStream.readObject())));
    }

    private void reverseBytes(byte[] bArr) {
        for (int i = 0; i < bArr.length / 2; i++) {
            byte b2 = bArr[i];
            bArr[i] = bArr[(bArr.length - 1) - i];
            bArr[(bArr.length - 1) - i] = b2;
        }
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
        if (!(obj instanceof BCDSTU4145PublicKey)) {
            return false;
        }
        BCDSTU4145PublicKey bCDSTU4145PublicKey = (BCDSTU4145PublicKey) obj;
        return this.ecPublicKey.Wja3o2vx62().DxDJysLV5r(bCDSTU4145PublicKey.ecPublicKey.Wja3o2vx62()) && engineGetSpec().equals(bCDSTU4145PublicKey.engineGetSpec());
    }

    public String getAlgorithm() {
        return this.algorithm;
    }

    public byte[] getEncoded() {
        C8877cWbN6pumKk cwbn6pumkk = this.dstuParams;
        if (cwbn6pumkk == null) {
            ECParameterSpec eCParameterSpec = this.ecSpec;
            if (eCParameterSpec instanceof eyd3OXAZgV) {
                cwbn6pumkk = new DxDJysLV5r(new C8812OooO(((eyd3OXAZgV) this.ecSpec).HISPj7KHQ7()));
            } else {
                SJowARcXwM OooO0oo = Wja3o2vx62.OooO0oo(eCParameterSpec.getCurve());
                cwbn6pumkk = new C8928cWbN6pumKk(new C8924OyIbF7L6XB(OooO0oo, new C8919OooO0O0(Wja3o2vx62.OooOO0O(OooO0oo, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf((long) this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
            }
        }
        OooO OooO0o = this.ecPublicKey.Wja3o2vx62().OooO0o();
        OooO0o.Wja3o2vx62();
        C8982OooO0Oo oooO0Oo = OooO0o.Wja3o2vx62;
        byte[] BsUTWEAMAI = oooO0Oo.BsUTWEAMAI();
        if (!oooO0Oo.OyIbF7L6XB()) {
            if (C4651Wja3o2vx62.Ooooo0o(OooO0o.BsUTWEAMAI().DxDJysLV5r(oooO0Oo)).SJowARcXwM()) {
                int length = BsUTWEAMAI.length - 1;
                BsUTWEAMAI[length] = (byte) (BsUTWEAMAI[length] | 1);
            } else {
                int length2 = BsUTWEAMAI.length - 1;
                BsUTWEAMAI[length2] = (byte) (BsUTWEAMAI[length2] & 254);
            }
        }
        try {
            return oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOooo(new OooOOO(new HISPj7KHQ7(BsUTWEAMAI.Wja3o2vx62, cwbn6pumkk), (C8817OooO0o) new C8821OooOO0(BsUTWEAMAI)));
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "X.509";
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
        OooO Wja3o2vx62 = this.ecPublicKey.Wja3o2vx62();
        return this.ecSpec == null ? Wja3o2vx62.OooO0o().eyd3OXAZgV() : Wja3o2vx62;
    }

    public byte[] getSbox() {
        DxDJysLV5r dxDJysLV5r = this.dstuParams;
        return dxDJysLV5r != null ? dxDJysLV5r.OooO00o() : DxDJysLV5r.OooO0O0();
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

    public BCDSTU4145PublicKey(String str, C10040OooO0oO oooO0oO, ECParameterSpec eCParameterSpec) {
        this.algorithm = "DSTU4145";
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

    public BCDSTU4145PublicKey(String str, C10040OooO0oO oooO0oO, oOOO0O0O.oOO0OOOO.DxDJysLV5r dxDJysLV5r) {
        ECParameterSpec OooOO0o;
        this.algorithm = "DSTU4145";
        C10036OooO0OO HISPj7KHQ7 = oooO0oO.HISPj7KHQ7();
        this.algorithm = str;
        if (dxDJysLV5r == null) {
            SJowARcXwM HISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7();
            HISPj7KHQ7.BsUTWEAMAI();
            OooOO0o = createSpec(Wja3o2vx62.OooO0oO(HISPj7KHQ72), HISPj7KHQ7);
        } else {
            OooOO0o = Wja3o2vx62.OooOO0o(Wja3o2vx62.OooO0oO(dxDJysLV5r.HISPj7KHQ7()), dxDJysLV5r);
        }
        this.ecSpec = OooOO0o;
        this.ecPublicKey = oooO0oO;
    }

    public BCDSTU4145PublicKey(ECPublicKeySpec eCPublicKeySpec) {
        this.algorithm = "DSTU4145";
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new C10040OooO0oO(Wja3o2vx62.OooOO0(params, eCPublicKeySpec.getW()), Wja3o2vx62.OooOoO0((oOOO0O0O.oOO0O0o0.HISPj7KHQ7) null, this.ecSpec));
    }

    public BCDSTU4145PublicKey(OooOOO oooOOO) {
        this.algorithm = "DSTU4145";
        populateFromPubKeyInfo(oooOOO);
    }

    public BCDSTU4145PublicKey(R7N8DF4OVS r7n8df4ovs, oOOO0O0O.oOO0O0o0.HISPj7KHQ7 hISPj7KHQ7) {
        this.algorithm = "DSTU4145";
        throw null;
    }

    public BCDSTU4145PublicKey(BCDSTU4145PublicKey bCDSTU4145PublicKey) {
        this.algorithm = "DSTU4145";
        this.ecPublicKey = bCDSTU4145PublicKey.ecPublicKey;
        this.ecSpec = bCDSTU4145PublicKey.ecSpec;
        this.withCompression = bCDSTU4145PublicKey.withCompression;
        this.dstuParams = bCDSTU4145PublicKey.dstuParams;
    }
}
