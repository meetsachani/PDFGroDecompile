package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import java.util.Enumeration;
import oOOO0O0O.oO.R7N8DF4OVS;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oO0oooOo.C8878eyd3OXAZgV;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO0O0OO.BsUTWEAMAI;
import oOOO0O0O.oOO0OO.Wja3o2vx62;
import oOOO0O0O.oOO0OOOO.DxDJysLV5r;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.ooooOOo0.C10038OooO0o;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class BCECGOST3410_2012PrivateKey implements ECPrivateKey, org.bouncycastle.jce.interfaces.ECPrivateKey, Wja3o2vx62 {
    static final long serialVersionUID = 7245981689601667138L;
    private String algorithm = "ECGOST3410-2012";
    private transient BsUTWEAMAI attrCarrier = new BsUTWEAMAI();
    private transient BigInteger d;
    private transient ECParameterSpec ecSpec;
    private transient R7N8DF4OVS gostParams;
    private transient C8878eyd3OXAZgV publicKey;
    private boolean withCompression;

    public BCECGOST3410_2012PrivateKey() {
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

    private C8878eyd3OXAZgV getPublicKeyDetails(BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey) {
        return OooOOO.OooO0OO(bCECGOST3410_2012PublicKey.getEncoded()).OooO0Oo();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: byte[]} */
    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v1, types: [java.security.spec.ECParameterSpec] */
    /* JADX WARNING: type inference failed for: r2v10 */
    /* JADX WARNING: type inference failed for: r3v13, types: [oOOO0O0O.oOO0OOOO.eyd3OXAZgV] */
    /* JADX WARNING: type inference failed for: r3v14, types: [oOOO0O0O.oOO0OOOO.eyd3OXAZgV] */
    /* JADX WARNING: type inference failed for: r2v11 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void populateFromPrivKeyInfo(oOOO0O0O.oOO000oo.BsUTWEAMAI r10) throws java.io.IOException {
        /*
            r9 = this;
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r0 = r10.OooO0Oo()
            oOOO0O0O.oO0oooOo.cWbN6pumKk r0 = r0.OooO0OO()
            oOOO0O0O.oO0oooOo.OooOOO0 r0 = r0.BsUTWEAMAI()
            boolean r1 = r0 instanceof oOOO0O0O.oO0oooOo.C8827OooOOOo
            r2 = 0
            if (r1 == 0) goto L_0x00c9
            oOOO0O0O.oO0oooOo.OooOOOo r1 = oOOO0O0O.oO0oooOo.C8827OooOOOo.OooOOO0(r0)
            int r1 = r1.size()
            r3 = 2
            if (r1 == r3) goto L_0x0027
            oOOO0O0O.oO0oooOo.OooOOOo r0 = oOOO0O0O.oO0oooOo.C8827OooOOOo.OooOOO0(r0)
            int r0 = r0.size()
            r1 = 3
            if (r0 != r1) goto L_0x00c9
        L_0x0027:
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r0 = r10.OooO0Oo()
            oOOO0O0O.oO0oooOo.cWbN6pumKk r0 = r0.OooO0OO()
            oOOO0O0O.oO.R7N8DF4OVS r0 = oOOO0O0O.oO.R7N8DF4OVS.OooO0OO(r0)
            r9.gostParams = r0
            oOOO0O0O.oO0oooOo.OooO r0 = r0.OooO0Oo()
            java.lang.String r0 = oOOO0O0O.oO.eyd3OXAZgV.BsUTWEAMAI(r0)
            oOOO0O0O.oOO0OOOO.Wja3o2vx62 r0 = oOOO0O0O.o0000O0.DxDJysLV5r.OooOO0O(r0)
            oOOO0O0O.oOO0OOo.SJowARcXwM r1 = r0.HISPj7KHQ7()
            java.security.spec.EllipticCurve r5 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0oO(r1)
            oOOO0O0O.oOO0OOOO.eyd3OXAZgV r1 = new oOOO0O0O.oOO0OOOO.eyd3OXAZgV
            oOOO0O0O.oO.R7N8DF4OVS r3 = r9.gostParams
            oOOO0O0O.oO0oooOo.OooO r3 = r3.OooO0Oo()
            java.lang.String r4 = oOOO0O0O.oO.eyd3OXAZgV.BsUTWEAMAI(r3)
            oOOO0O0O.oOO0OOo.OooO r3 = r0.Wja3o2vx62()
            java.security.spec.ECPoint r6 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO(r3)
            java.math.BigInteger r7 = r0.DxDJysLV5r()
            java.math.BigInteger r8 = r0.eyd3OXAZgV()
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8)
            r9.ecSpec = r1
            oOOO0O0O.oO0oooOo.o000oOoO r0 = r10.OooO0OO()
            byte[] r0 = r0.o0000OO0
            int r1 = r0.length
            r3 = 32
            r4 = 0
            r5 = 1
            if (r1 == r3) goto L_0x00b3
            int r1 = r0.length
            r3 = 64
            if (r1 != r3) goto L_0x007e
            goto L_0x00b3
        L_0x007e:
            oOOO0O0O.oO0oooOo.OooOOO0 r10 = r10.OooO0oO()
            boolean r0 = r10 instanceof oOOO0O0O.oO0oooOo.C8816OooO0Oo
            if (r0 == 0) goto L_0x0092
            oOOO0O0O.oO0oooOo.OooO0Oo r10 = oOOO0O0O.oO0oooOo.C8816OooO0Oo.OooOO0O(r10)
            java.math.BigInteger r10 = r10.OooOO0o()
            r9.d = r10
            goto L_0x0192
        L_0x0092:
            oOOO0O0O.oO0oooOo.OooOO0 r10 = oOOO0O0O.oO0oooOo.C8821OooOO0.OooOO0O(r10)
            byte[] r10 = r10.o0000OO0
            java.math.BigInteger r0 = new java.math.BigInteger
            if (r10 != 0) goto L_0x009d
            goto L_0x00ac
        L_0x009d:
            int r1 = r10.length
            byte[] r2 = new byte[r1]
        L_0x00a0:
            int r1 = r1 + -1
            if (r1 < 0) goto L_0x00ac
            int r3 = r4 + 1
            byte r4 = r10[r4]
            r2[r1] = r4
            r4 = r3
            goto L_0x00a0
        L_0x00ac:
            r0.<init>(r5, r2)
            r9.d = r0
            goto L_0x0192
        L_0x00b3:
            java.math.BigInteger r10 = new java.math.BigInteger
            int r1 = r0.length
            byte[] r2 = new byte[r1]
        L_0x00b8:
            int r1 = r1 + -1
            if (r1 < 0) goto L_0x00c4
            int r3 = r4 + 1
            byte r4 = r0[r4]
            r2[r1] = r4
            r4 = r3
            goto L_0x00b8
        L_0x00c4:
            r10.<init>(r5, r2)
            goto L_0x017f
        L_0x00c9:
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r0 = r10.OooO0Oo()
            oOOO0O0O.oO0oooOo.cWbN6pumKk r0 = r0.OooO0OO()
            oOOO0O0O.oOO00OOo.cWbN6pumKk r0 = oOOO0O0O.oOO00OOo.C8928cWbN6pumKk.OooO00o(r0)
            boolean r1 = r0.OooO0Oo()
            if (r1 == 0) goto L_0x0139
            oOOO0O0O.oO0oooOo.OooOOO0 r0 = r0.OooO0O0()
            oOOO0O0O.oO0oooOo.OooO r0 = oOOO0O0O.oO0oooOo.C8812OooO.OooOOOO(r0)
            oOOO0O0O.oOO00OOo.OyIbF7L6XB r1 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOOo(r0)
            if (r1 != 0) goto L_0x0113
            oOOO0O0O.oOO00OOo.OyIbF7L6XB r1 = oOOO0O0O.oO.eyd3OXAZgV.DxDJysLV5r(r0)
            oOOO0O0O.oOO0OOo.SJowARcXwM r2 = r1.OooO00o()
            r1.OooO0o()
            java.security.spec.EllipticCurve r5 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0oO(r2)
            oOOO0O0O.oOO0OOOO.eyd3OXAZgV r2 = new oOOO0O0O.oOO0OOOO.eyd3OXAZgV
            java.lang.String r4 = oOOO0O0O.oO.eyd3OXAZgV.BsUTWEAMAI(r0)
            oOOO0O0O.oOO0OOo.OooO r0 = r1.OooO0O0()
            java.security.spec.ECPoint r6 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO(r0)
            java.math.BigInteger r7 = r1.OooO0o0()
            java.math.BigInteger r8 = r1.OooO0OO()
            r3 = r2
            r3.<init>(r4, r5, r6, r7, r8)
            goto L_0x013f
        L_0x0113:
            oOOO0O0O.oOO0OOo.SJowARcXwM r2 = r1.OooO00o()
            r1.OooO0o()
            java.security.spec.EllipticCurve r5 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0oO(r2)
            oOOO0O0O.oOO0OOOO.eyd3OXAZgV r2 = new oOOO0O0O.oOO0OOOO.eyd3OXAZgV
            java.lang.String r4 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOOO(r0)
            oOOO0O0O.oOO0OOo.OooO r0 = r1.OooO0O0()
            java.security.spec.ECPoint r6 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO(r0)
            java.math.BigInteger r7 = r1.OooO0o0()
            java.math.BigInteger r8 = r1.OooO0OO()
            r3 = r2
            r3.<init>(r4, r5, r6, r7, r8)
            goto L_0x013f
        L_0x0139:
            boolean r1 = r0.OooO0OO()
            if (r1 == 0) goto L_0x0142
        L_0x013f:
            r9.ecSpec = r2
            goto L_0x016f
        L_0x0142:
            oOOO0O0O.oO0oooOo.OooOOO0 r0 = r0.OooO0O0()
            oOOO0O0O.oOO00OOo.OyIbF7L6XB r0 = oOOO0O0O.oOO00OOo.C8924OyIbF7L6XB.OooO0Oo(r0)
            oOOO0O0O.oOO0OOo.SJowARcXwM r1 = r0.OooO00o()
            r0.OooO0o()
            java.security.spec.EllipticCurve r1 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0oO(r1)
            java.security.spec.ECParameterSpec r2 = new java.security.spec.ECParameterSpec
            oOOO0O0O.oOO0OOo.OooO r3 = r0.OooO0O0()
            java.security.spec.ECPoint r3 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO(r3)
            java.math.BigInteger r4 = r0.OooO0o0()
            java.math.BigInteger r0 = r0.OooO0OO()
            int r0 = r0.intValue()
            r2.<init>(r1, r3, r4, r0)
            goto L_0x013f
        L_0x016f:
            oOOO0O0O.oO0oooOo.OooOOO0 r10 = r10.OooO0oO()
            boolean r0 = r10 instanceof oOOO0O0O.oO0oooOo.C8816OooO0Oo
            if (r0 == 0) goto L_0x0182
            oOOO0O0O.oO0oooOo.OooO0Oo r10 = oOOO0O0O.oO0oooOo.C8816OooO0Oo.OooOO0O(r10)
            java.math.BigInteger r10 = r10.OooOOO0()
        L_0x017f:
            r9.d = r10
            goto L_0x0192
        L_0x0182:
            oOOO0O0O.oOO00O00.HISPj7KHQ7 r10 = oOOO0O0O.oOO00O00.HISPj7KHQ7.OooO00o(r10)
            java.math.BigInteger r0 = r10.OooO0O0()
            r9.d = r0
            oOOO0O0O.oO0oooOo.eyd3OXAZgV r10 = r10.OooO0OO()
            r9.publicKey = r10
        L_0x0192:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ecgost12.BCECGOST3410_2012PrivateKey.populateFromPrivKeyInfo(oOOO0O0O.oOO000oo.BsUTWEAMAI):void");
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        populateFromPrivKeyInfo(oOOO0O0O.oOO000oo.BsUTWEAMAI.OooO0O0(C8825OooOOO0.OooO0oo((byte[]) objectInputStream.readObject())));
        this.attrCarrier = new BsUTWEAMAI();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public DxDJysLV5r engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOOO0(eCParameterSpec) : ((oOOO0O0O.oOO0OOO.Wja3o2vx62) BouncyCastleProvider.CONFIGURATION).eyd3OXAZgV();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCECGOST3410_2012PrivateKey)) {
            return false;
        }
        BCECGOST3410_2012PrivateKey bCECGOST3410_2012PrivateKey = (BCECGOST3410_2012PrivateKey) obj;
        return getD().equals(bCECGOST3410_2012PrivateKey.getD()) && engineGetSpec().equals(bCECGOST3410_2012PrivateKey.engineGetSpec());
    }

    public String getAlgorithm() {
        return this.algorithm;
    }

    public C8877cWbN6pumKk getBagAttribute(C8812OooO oooO) {
        return this.attrCarrier.getBagAttribute(oooO);
    }

    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    public BigInteger getD() {
        return this.d;
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x00cc  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00d8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] getEncoded() {
        /*
            r11 = this;
            java.math.BigInteger r0 = r11.d
            int r0 = r0.bitLength()
            r1 = 256(0x100, float:3.59E-43)
            r2 = 0
            if (r0 <= r1) goto L_0x000d
            r0 = 1
            goto L_0x000e
        L_0x000d:
            r0 = r2
        L_0x000e:
            if (r0 == 0) goto L_0x0013
            oOOO0O0O.oO0oooOo.OooO r1 = oOOO0O0O.oOO00.HISPj7KHQ7.DxDJysLV5r
            goto L_0x0015
        L_0x0013:
            oOOO0O0O.oO0oooOo.OooO r1 = oOOO0O0O.oOO00.HISPj7KHQ7.eyd3OXAZgV
        L_0x0015:
            if (r0 == 0) goto L_0x001a
            r0 = 64
            goto L_0x001c
        L_0x001a:
            r0 = 32
        L_0x001c:
            oOOO0O0O.oO.R7N8DF4OVS r3 = r11.gostParams
            r4 = 0
            if (r3 == 0) goto L_0x0041
            byte[] r3 = new byte[r0]
            java.math.BigInteger r5 = r11.getS()
            r11.extractBytes(r3, r0, r2, r5)
            oOOO0O0O.oOO000oo.BsUTWEAMAI r0 = new oOOO0O0O.oOO000oo.BsUTWEAMAI     // Catch:{ IOException -> 0x0040 }
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r2 = new oOOO0O0O.oOO00OOO.HISPj7KHQ7     // Catch:{ IOException -> 0x0040 }
            oOOO0O0O.oO.R7N8DF4OVS r5 = r11.gostParams     // Catch:{ IOException -> 0x0040 }
            r2.<init>(r1, r5)     // Catch:{ IOException -> 0x0040 }
            oOOO0O0O.oO0oooOo.o000oOoO r1 = new oOOO0O0O.oO0oooOo.o000oOoO     // Catch:{ IOException -> 0x0040 }
            r1.<init>(r3)     // Catch:{ IOException -> 0x0040 }
            r0.<init>(r2, r1, r4, r4)     // Catch:{ IOException -> 0x0040 }
            byte[] r0 = r0.SJowARcXwM()     // Catch:{ IOException -> 0x0040 }
            return r0
        L_0x0040:
            return r4
        L_0x0041:
            java.security.spec.ECParameterSpec r0 = r11.ecSpec
            boolean r2 = r0 instanceof oOOO0O0O.oOO0OOOO.eyd3OXAZgV
            if (r2 == 0) goto L_0x0076
            oOOO0O0O.oOO0OOOO.eyd3OXAZgV r0 = (oOOO0O0O.oOO0OOOO.eyd3OXAZgV) r0
            java.lang.String r0 = r0.HISPj7KHQ7()
            oOOO0O0O.oO0oooOo.OooO r0 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOOoo(r0)
            if (r0 != 0) goto L_0x0060
            oOOO0O0O.oO0oooOo.OooO r0 = new oOOO0O0O.oO0oooOo.OooO
            java.security.spec.ECParameterSpec r2 = r11.ecSpec
            oOOO0O0O.oOO0OOOO.eyd3OXAZgV r2 = (oOOO0O0O.oOO0OOOO.eyd3OXAZgV) r2
            java.lang.String r2 = r2.HISPj7KHQ7()
            r0.<init>(r2)
        L_0x0060:
            oOOO0O0O.oOO00OOo.cWbN6pumKk r2 = new oOOO0O0O.oOO00OOo.cWbN6pumKk
            r2.<init>((oOOO0O0O.oO0oooOo.C8812OooO) r0)
        L_0x0065:
            oOOO0O0O.oOO0O0o0.HISPj7KHQ7 r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.CONFIGURATION
            java.security.spec.ECParameterSpec r3 = r11.ecSpec
            java.math.BigInteger r3 = r3.getOrder()
            java.math.BigInteger r5 = r11.getS()
            int r0 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOo0(r0, r3, r5)
            goto L_0x00c8
        L_0x0076:
            if (r0 != 0) goto L_0x0088
            oOOO0O0O.oOO00OOo.cWbN6pumKk r2 = new oOOO0O0O.oOO00OOo.cWbN6pumKk
            r2.<init>()
            oOOO0O0O.oOO0O0o0.HISPj7KHQ7 r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.CONFIGURATION
            java.math.BigInteger r3 = r11.getS()
            int r0 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOo0(r0, r4, r3)
            goto L_0x00c8
        L_0x0088:
            java.security.spec.EllipticCurve r0 = r0.getCurve()
            oOOO0O0O.oOO0OOo.SJowARcXwM r6 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0oo(r0)
            oOOO0O0O.oOO00OOo.OyIbF7L6XB r0 = new oOOO0O0O.oOO00OOo.OyIbF7L6XB
            oOOO0O0O.oOO00OOo.OooO0O0 r7 = new oOOO0O0O.oOO00OOo.OooO0O0
            java.security.spec.ECParameterSpec r2 = r11.ecSpec
            java.security.spec.ECPoint r2 = r2.getGenerator()
            oOOO0O0O.oOO0OOo.OooO r2 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOO0O(r6, r2)
            boolean r3 = r11.withCompression
            r7.<init>((oOOO0O0O.oOO0OOo.OooO) r2, (boolean) r3)
            java.security.spec.ECParameterSpec r2 = r11.ecSpec
            java.math.BigInteger r8 = r2.getOrder()
            java.security.spec.ECParameterSpec r2 = r11.ecSpec
            int r2 = r2.getCofactor()
            long r2 = (long) r2
            java.math.BigInteger r9 = java.math.BigInteger.valueOf(r2)
            java.security.spec.ECParameterSpec r2 = r11.ecSpec
            java.security.spec.EllipticCurve r2 = r2.getCurve()
            byte[] r10 = r2.getSeed()
            r5 = r0
            r5.<init>(r6, r7, r8, r9, r10)
            oOOO0O0O.oOO00OOo.cWbN6pumKk r2 = new oOOO0O0O.oOO00OOo.cWbN6pumKk
            r2.<init>((oOOO0O0O.oOO00OOo.C8924OyIbF7L6XB) r0)
            goto L_0x0065
        L_0x00c8:
            oOOO0O0O.oO0oooOo.eyd3OXAZgV r3 = r11.publicKey
            if (r3 == 0) goto L_0x00d8
            oOOO0O0O.oOO00O00.HISPj7KHQ7 r3 = new oOOO0O0O.oOO00O00.HISPj7KHQ7
            java.math.BigInteger r5 = r11.getS()
            oOOO0O0O.oO0oooOo.eyd3OXAZgV r6 = r11.publicKey
            r3.<init>(r0, r5, r6, r2)
            goto L_0x00e1
        L_0x00d8:
            oOOO0O0O.oOO00O00.HISPj7KHQ7 r3 = new oOOO0O0O.oOO00O00.HISPj7KHQ7
            java.math.BigInteger r5 = r11.getS()
            r3.<init>(r0, r5, r4, r2)
        L_0x00e1:
            oOOO0O0O.oOO000oo.BsUTWEAMAI r0 = new oOOO0O0O.oOO000oo.BsUTWEAMAI     // Catch:{ IOException -> 0x00f8 }
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r5 = new oOOO0O0O.oOO00OOO.HISPj7KHQ7     // Catch:{ IOException -> 0x00f8 }
            oOOO0O0O.oO0oooOo.OooOOO0 r2 = r2.BsUTWEAMAI()     // Catch:{ IOException -> 0x00f8 }
            r5.<init>(r1, r2)     // Catch:{ IOException -> 0x00f8 }
            oOOO0O0O.oO0oooOo.OooOOO0 r1 = r3.BsUTWEAMAI()     // Catch:{ IOException -> 0x00f8 }
            r0.<init>(r5, r1, r4, r4)     // Catch:{ IOException -> 0x00f8 }
            byte[] r0 = r0.SJowARcXwM()     // Catch:{ IOException -> 0x00f8 }
            return r0
        L_0x00f8:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ecgost12.BCECGOST3410_2012PrivateKey.getEncoded():byte[]");
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public DxDJysLV5r getParameters() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        if (eCParameterSpec == null) {
            return null;
        }
        return oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOOO0(eCParameterSpec);
    }

    public ECParameterSpec getParams() {
        return this.ecSpec;
    }

    public BigInteger getS() {
        return this.d;
    }

    public int hashCode() {
        return getD().hashCode() ^ engineGetSpec().hashCode();
    }

    public void setBagAttribute(C8812OooO oooO, C8877cWbN6pumKk cwbn6pumkk) {
        this.attrCarrier.setBagAttribute(oooO, cwbn6pumkk);
    }

    public void setPointFormat(String str) {
        this.withCompression = !"UNCOMPRESSED".equalsIgnoreCase(str);
    }

    public String toString() {
        return C9591OooOO0o.OooOooo(this.algorithm, this.d, engineGetSpec());
    }

    public BCECGOST3410_2012PrivateKey(String str, C10038OooO0o oooO0o) {
        this.algorithm = str;
        throw null;
    }

    public BCECGOST3410_2012PrivateKey(String str, C10038OooO0o oooO0o, BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey, ECParameterSpec eCParameterSpec) {
        throw null;
    }

    public BCECGOST3410_2012PrivateKey(String str, C10038OooO0o oooO0o, BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey, DxDJysLV5r dxDJysLV5r) {
        throw null;
    }

    public BCECGOST3410_2012PrivateKey(ECPrivateKey eCPrivateKey) {
        this.d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
    }

    public BCECGOST3410_2012PrivateKey(ECPrivateKeySpec eCPrivateKeySpec) {
        this.d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
    }

    public BCECGOST3410_2012PrivateKey(oOOO0O0O.oOO000oo.BsUTWEAMAI bsUTWEAMAI) throws IOException {
        populateFromPrivKeyInfo(bsUTWEAMAI);
    }

    public BCECGOST3410_2012PrivateKey(oOOO0O0O.oOO0OOOO.BsUTWEAMAI bsUTWEAMAI) {
        throw null;
    }

    public BCECGOST3410_2012PrivateKey(BCECGOST3410_2012PrivateKey bCECGOST3410_2012PrivateKey) {
        this.d = bCECGOST3410_2012PrivateKey.d;
        this.ecSpec = bCECGOST3410_2012PrivateKey.ecSpec;
        this.withCompression = bCECGOST3410_2012PrivateKey.withCompression;
        this.attrCarrier = bCECGOST3410_2012PrivateKey.attrCarrier;
        this.publicKey = bCECGOST3410_2012PrivateKey.publicKey;
        this.gostParams = bCECGOST3410_2012PrivateKey.gostParams;
    }
}
