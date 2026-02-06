package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import oOOO0O0O.oO.HISPj7KHQ7;
import oOOO0O0O.oO.R7N8DF4OVS;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO00OOo.C8919OooO0O0;
import oOOO0O0O.oOO00OOo.C8922OooO0o;
import oOOO0O0O.oOO00OOo.C8924OyIbF7L6XB;
import oOOO0O0O.oOO00OOo.C8928cWbN6pumKk;
import oOOO0O0O.oOO0OOOO.DxDJysLV5r;
import oOOO0O0O.oOO0OOOO.eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.OooO;
import oOOO0O0O.oOO0OOo.SJowARcXwM;
import oOOO0O0O.oOOO00oO.OooO00o;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.ooooOOo0.C10036OooO0OO;
import oOOO0O0O.ooooOOo0.C10040OooO0oO;

public class JCEECPublicKey implements ECPublicKey, org.bouncycastle.jce.interfaces.ECPublicKey {
    private String algorithm;
    private ECParameterSpec ecSpec;
    private R7N8DF4OVS gostParams;
    private OooO q;
    private boolean withCompression;

    public JCEECPublicKey(String str, ECPublicKeySpec eCPublicKeySpec) {
        this.algorithm = str;
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.ecSpec = params;
        this.q = Wja3o2vx62.OooOO0(params, eCPublicKeySpec.getW());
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

    /* JADX WARNING: type inference failed for: r15v6, types: [oOOO0O0O.oO0oooOo.OooOOO0] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void populateFromPubKeyInfo(oOOO0O0O.oOO00OOO.OooOOO r15) {
        /*
            r14 = this;
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r0 = r15.OooO00o()
            oOOO0O0O.oO0oooOo.OooO r1 = r0.OooO00o()
            oOOO0O0O.oO0oooOo.OooO r2 = oOOO0O0O.oO.HISPj7KHQ7.OooO00o
            boolean r1 = r1.OooO0oO(r2)
            java.lang.String r2 = "error recovering public key"
            r3 = 4
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L_0x0092
            oOOO0O0O.oO0oooOo.eyd3OXAZgV r15 = r15.OooO0Oo()
            java.lang.String r1 = "ECGOST3410"
            r14.algorithm = r1
            byte[] r15 = r15.OooOO0o()     // Catch:{ IOException -> 0x008c }
            oOOO0O0O.oO0oooOo.OooOOO0 r15 = oOOO0O0O.oO0oooOo.C8825OooOOO0.OooO0oo(r15)     // Catch:{ IOException -> 0x008c }
            oOOO0O0O.oO0oooOo.OooOO0 r15 = (oOOO0O0O.oO0oooOo.C8821OooOO0) r15     // Catch:{ IOException -> 0x008c }
            byte[] r15 = r15.o0000OO0
            r1 = 65
            byte[] r1 = new byte[r1]
            r1[r4] = r3
        L_0x002f:
            r2 = 32
            if (r5 > r2) goto L_0x0044
            int r2 = 32 - r5
            byte r2 = r15[r2]
            r1[r5] = r2
            int r2 = r5 + 32
            int r3 = 64 - r5
            byte r3 = r15[r3]
            r1[r2] = r3
            int r5 = r5 + 1
            goto L_0x002f
        L_0x0044:
            oOOO0O0O.oO0oooOo.cWbN6pumKk r15 = r0.OooO0OO()
            oOOO0O0O.oO.R7N8DF4OVS r15 = oOOO0O0O.oO.R7N8DF4OVS.OooO0OO(r15)
            r14.gostParams = r15
            oOOO0O0O.oO0oooOo.OooO r15 = r15.OooO0Oo()
            java.lang.String r15 = oOOO0O0O.oO.eyd3OXAZgV.BsUTWEAMAI(r15)
            oOOO0O0O.oOO0OOOO.Wja3o2vx62 r15 = oOOO0O0O.o0000O0.DxDJysLV5r.OooOO0O(r15)
            oOOO0O0O.oOO0OOo.SJowARcXwM r0 = r15.HISPj7KHQ7()
            java.security.spec.EllipticCurve r4 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0oO(r0)
            oOOO0O0O.oOO0OOo.OooO r0 = r0.BsUTWEAMAI(r1)
            r14.q = r0
            oOOO0O0O.oOO0OOOO.eyd3OXAZgV r0 = new oOOO0O0O.oOO0OOOO.eyd3OXAZgV
            oOOO0O0O.oO.R7N8DF4OVS r1 = r14.gostParams
            oOOO0O0O.oO0oooOo.OooO r1 = r1.OooO0Oo()
            java.lang.String r3 = oOOO0O0O.oO.eyd3OXAZgV.BsUTWEAMAI(r1)
            oOOO0O0O.oOO0OOo.OooO r1 = r15.Wja3o2vx62()
            java.security.spec.ECPoint r5 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO(r1)
            java.math.BigInteger r6 = r15.DxDJysLV5r()
            java.math.BigInteger r7 = r15.eyd3OXAZgV()
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            r14.ecSpec = r0
            goto L_0x015a
        L_0x008c:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException
            r15.<init>(r2)
            throw r15
        L_0x0092:
            oOOO0O0O.oO0oooOo.cWbN6pumKk r0 = r0.OooO0OO()
            oOOO0O0O.oOO00OOo.cWbN6pumKk r0 = oOOO0O0O.oOO00OOo.C8928cWbN6pumKk.OooO00o(r0)
            boolean r1 = r0.OooO0Oo()
            if (r1 == 0) goto L_0x00d2
            oOOO0O0O.oO0oooOo.OooOOO0 r0 = r0.OooO0O0()
            oOOO0O0O.oO0oooOo.OooO r0 = (oOOO0O0O.oO0oooOo.C8812OooO) r0
            oOOO0O0O.oOO00OOo.OyIbF7L6XB r1 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOOo(r0)
            oOOO0O0O.oOO0OOo.SJowARcXwM r6 = r1.OooO00o()
            r1.OooO0o()
            java.security.spec.EllipticCurve r9 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0oO(r6)
            oOOO0O0O.oOO0OOOO.eyd3OXAZgV r13 = new oOOO0O0O.oOO0OOOO.eyd3OXAZgV
            java.lang.String r8 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOOO(r0)
            oOOO0O0O.oOO0OOo.OooO r0 = r1.OooO0O0()
            java.security.spec.ECPoint r10 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO(r0)
            java.math.BigInteger r11 = r1.OooO0o0()
            java.math.BigInteger r12 = r1.OooO0OO()
            r7 = r13
            r7.<init>(r8, r9, r10, r11, r12)
            r14.ecSpec = r13
            goto L_0x0116
        L_0x00d2:
            boolean r1 = r0.OooO0OO()
            if (r1 == 0) goto L_0x00e8
            r0 = 0
            r14.ecSpec = r0
            oOOO0O0O.oOO0O0o0.HISPj7KHQ7 r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.CONFIGURATION
            oOOO0O0O.oOO0OOO.Wja3o2vx62 r0 = (oOOO0O0O.oOO0OOO.Wja3o2vx62) r0
            oOOO0O0O.oOO0OOOO.DxDJysLV5r r0 = r0.eyd3OXAZgV()
            oOOO0O0O.oOO0OOo.SJowARcXwM r6 = r0.HISPj7KHQ7()
            goto L_0x0116
        L_0x00e8:
            oOOO0O0O.oO0oooOo.OooOOO0 r0 = r0.OooO0O0()
            oOOO0O0O.oOO00OOo.OyIbF7L6XB r0 = oOOO0O0O.oOO00OOo.C8924OyIbF7L6XB.OooO0Oo(r0)
            oOOO0O0O.oOO0OOo.SJowARcXwM r6 = r0.OooO00o()
            r0.OooO0o()
            java.security.spec.EllipticCurve r1 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0oO(r6)
            java.security.spec.ECParameterSpec r7 = new java.security.spec.ECParameterSpec
            oOOO0O0O.oOO0OOo.OooO r8 = r0.OooO0O0()
            java.security.spec.ECPoint r8 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO(r8)
            java.math.BigInteger r9 = r0.OooO0o0()
            java.math.BigInteger r0 = r0.OooO0OO()
            int r0 = r0.intValue()
            r7.<init>(r1, r8, r9, r0)
            r14.ecSpec = r7
        L_0x0116:
            oOOO0O0O.oO0oooOo.eyd3OXAZgV r15 = r15.OooO0Oo()
            byte[] r15 = r15.OooOO0o()
            oOOO0O0O.oO0oooOo.o000oOoO r0 = new oOOO0O0O.oO0oooOo.o000oOoO
            r0.<init>(r15)
            byte r1 = r15[r4]
            if (r1 != r3) goto L_0x014f
            byte r1 = r15[r5]
            int r3 = r15.length
            r4 = 2
            int r3 = r3 - r4
            if (r1 != r3) goto L_0x014f
            byte r1 = r15[r4]
            r3 = 3
            if (r1 == r4) goto L_0x0135
            if (r1 != r3) goto L_0x014f
        L_0x0135:
            int r1 = r6.OyIbF7L6XB()
            int r1 = r1 + 7
            int r1 = r1 / 8
            int r4 = r15.length
            int r4 = r4 - r3
            if (r1 < r4) goto L_0x014f
            oOOO0O0O.oO0oooOo.OooOOO0 r15 = oOOO0O0O.oO0oooOo.C8825OooOOO0.OooO0oo(r15)     // Catch:{ IOException -> 0x0149 }
            r0 = r15
            oOOO0O0O.oO0oooOo.OooOO0 r0 = (oOOO0O0O.oO0oooOo.C8821OooOO0) r0     // Catch:{ IOException -> 0x0149 }
            goto L_0x014f
        L_0x0149:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException
            r15.<init>(r2)
            throw r15
        L_0x014f:
            oOOO0O0O.oOO00OOo.OooO0O0 r15 = new oOOO0O0O.oOO00OOo.OooO0O0
            r15.<init>((oOOO0O0O.oOO0OOo.SJowARcXwM) r6, (oOOO0O0O.oO0oooOo.C8821OooOO0) r0)
            oOOO0O0O.oOO0OOo.OooO r15 = r15.OooO00o()
            r14.q = r15
        L_0x015a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.JCEECPublicKey.populateFromPubKeyInfo(oOOO0O0O.oOO00OOO.OooOOO):void");
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        populateFromPubKeyInfo(OooOOO.OooO0OO(C8825OooOOO0.OooO0oo((byte[]) objectInputStream.readObject())));
        this.algorithm = (String) objectInputStream.readObject();
        this.withCompression = objectInputStream.readBoolean();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getEncoded());
        objectOutputStream.writeObject(this.algorithm);
        objectOutputStream.writeBoolean(this.withCompression);
    }

    public OooO engineGetQ() {
        return this.q;
    }

    public DxDJysLV5r engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? Wja3o2vx62.OooOOO0(eCParameterSpec) : ((oOOO0O0O.oOO0OOO.Wja3o2vx62) BouncyCastleProvider.CONFIGURATION).eyd3OXAZgV();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof JCEECPublicKey)) {
            return false;
        }
        JCEECPublicKey jCEECPublicKey = (JCEECPublicKey) obj;
        return engineGetQ().DxDJysLV5r(jCEECPublicKey.engineGetQ()) && engineGetSpec().equals(jCEECPublicKey.engineGetSpec());
    }

    public String getAlgorithm() {
        return this.algorithm;
    }

    public byte[] getEncoded() {
        OooOOO oooOOO;
        C8928cWbN6pumKk cwbn6pumkk;
        C8877cWbN6pumKk cwbn6pumkk2;
        if (this.algorithm.equals("ECGOST3410")) {
            C8877cWbN6pumKk cwbn6pumkk3 = this.gostParams;
            if (cwbn6pumkk3 == null) {
                ECParameterSpec eCParameterSpec = this.ecSpec;
                if (eCParameterSpec instanceof eyd3OXAZgV) {
                    cwbn6pumkk2 = new R7N8DF4OVS(oOOO0O0O.oO.eyd3OXAZgV.R7N8DF4OVS(((eyd3OXAZgV) eCParameterSpec).HISPj7KHQ7()), HISPj7KHQ7.OooO0Oo);
                } else {
                    SJowARcXwM OooO0oo = Wja3o2vx62.OooO0oo(eCParameterSpec.getCurve());
                    cwbn6pumkk2 = new C8928cWbN6pumKk(new C8924OyIbF7L6XB(OooO0oo, new C8919OooO0O0(Wja3o2vx62.OooOO0O(OooO0oo, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf((long) this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
                }
                cwbn6pumkk3 = cwbn6pumkk2;
            }
            OooO oooO = this.q;
            oooO.Wja3o2vx62();
            BigInteger OooOO0O = oooO.Wja3o2vx62.OooOO0O();
            BigInteger OooOO0O2 = this.q.BsUTWEAMAI().OooOO0O();
            byte[] bArr = new byte[64];
            extractBytes(bArr, 0, OooOO0O);
            extractBytes(bArr, 32, OooOO0O2);
            try {
                oooOOO = new OooOOO(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(HISPj7KHQ7.OooO00o, cwbn6pumkk3), (C8817OooO0o) new C8821OooOO0(bArr));
            } catch (IOException unused) {
                return null;
            }
        } else {
            ECParameterSpec eCParameterSpec2 = this.ecSpec;
            if (eCParameterSpec2 instanceof eyd3OXAZgV) {
                C8812OooO OooOOoo = C9591OooOO0o.OooOOoo(((eyd3OXAZgV) eCParameterSpec2).HISPj7KHQ7());
                if (OooOOoo == null) {
                    OooOOoo = new C8812OooO(((eyd3OXAZgV) this.ecSpec).HISPj7KHQ7());
                }
                cwbn6pumkk = new C8928cWbN6pumKk(OooOOoo);
            } else if (eCParameterSpec2 == null) {
                cwbn6pumkk = new C8928cWbN6pumKk();
            } else {
                SJowARcXwM OooO0oo2 = Wja3o2vx62.OooO0oo(eCParameterSpec2.getCurve());
                cwbn6pumkk = new C8928cWbN6pumKk(new C8924OyIbF7L6XB(OooO0oo2, new C8919OooO0O0(Wja3o2vx62.OooOO0O(OooO0oo2, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf((long) this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
            }
            oooOOO = new OooOOO(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(C8922OooO0o.OooooOo, cwbn6pumkk), getQ().SJowARcXwM(this.withCompression));
        }
        return oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOooo(oooOOO);
    }

    public String getFormat() {
        return "X.509";
    }

    public DxDJysLV5r getParameters() {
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
        return this.ecSpec == null ? this.q.OooO0o().eyd3OXAZgV() : this.q;
    }

    public ECPoint getW() {
        return Wja3o2vx62.OooO(this.q);
    }

    public int hashCode() {
        return engineGetQ().hashCode() ^ engineGetSpec().hashCode();
    }

    public void setPointFormat(String str) {
        this.withCompression = !"UNCOMPRESSED".equalsIgnoreCase(str);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("EC Public Key");
        String Wja3o2vx62 = OooO00o.Wja3o2vx62();
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("            X: ");
        OooO oooO = this.q;
        oooO.Wja3o2vx62();
        stringBuffer.append(oooO.Wja3o2vx62.OooOO0O().toString(16));
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("            Y: ");
        stringBuffer.append(this.q.BsUTWEAMAI().OooOO0O().toString(16));
        stringBuffer.append(Wja3o2vx62);
        return stringBuffer.toString();
    }

    public JCEECPublicKey(String str, oOOO0O0O.oOO0OOOO.R7N8DF4OVS r7n8df4ovs) {
        this.algorithm = str;
        throw null;
    }

    public JCEECPublicKey(String str, C10040OooO0oO oooO0oO) {
        this.algorithm = str;
        this.q = oooO0oO.Wja3o2vx62();
        this.ecSpec = null;
    }

    public JCEECPublicKey(String str, C10040OooO0oO oooO0oO, ECParameterSpec eCParameterSpec) {
        this.algorithm = "EC";
        C10036OooO0OO HISPj7KHQ7 = oooO0oO.HISPj7KHQ7();
        this.algorithm = str;
        this.q = oooO0oO.Wja3o2vx62();
        if (eCParameterSpec == null) {
            SJowARcXwM HISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7();
            HISPj7KHQ7.BsUTWEAMAI();
            this.ecSpec = createSpec(Wja3o2vx62.OooO0oO(HISPj7KHQ72), HISPj7KHQ7);
            return;
        }
        this.ecSpec = eCParameterSpec;
    }

    public JCEECPublicKey(String str, C10040OooO0oO oooO0oO, DxDJysLV5r dxDJysLV5r) {
        ECParameterSpec OooOO0o;
        this.algorithm = "EC";
        C10036OooO0OO HISPj7KHQ7 = oooO0oO.HISPj7KHQ7();
        this.algorithm = str;
        this.q = oooO0oO.Wja3o2vx62();
        if (dxDJysLV5r == null) {
            SJowARcXwM HISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7();
            HISPj7KHQ7.BsUTWEAMAI();
            OooOO0o = createSpec(Wja3o2vx62.OooO0oO(HISPj7KHQ72), HISPj7KHQ7);
        } else {
            OooOO0o = Wja3o2vx62.OooOO0o(Wja3o2vx62.OooO0oO(dxDJysLV5r.HISPj7KHQ7()), dxDJysLV5r);
        }
        this.ecSpec = OooOO0o;
    }

    public JCEECPublicKey(String str, JCEECPublicKey jCEECPublicKey) {
        this.algorithm = str;
        this.q = jCEECPublicKey.q;
        this.ecSpec = jCEECPublicKey.ecSpec;
        this.withCompression = jCEECPublicKey.withCompression;
        this.gostParams = jCEECPublicKey.gostParams;
    }

    public JCEECPublicKey(ECPublicKey eCPublicKey) {
        this.algorithm = "EC";
        this.algorithm = eCPublicKey.getAlgorithm();
        ECParameterSpec params = eCPublicKey.getParams();
        this.ecSpec = params;
        this.q = Wja3o2vx62.OooOO0(params, eCPublicKey.getW());
    }

    public JCEECPublicKey(OooOOO oooOOO) {
        this.algorithm = "EC";
        populateFromPubKeyInfo(oooOOO);
    }
}
