package org.bouncycastle.jcajce.provider.asymmetric.ecgost;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import java.util.Enumeration;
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

public class BCECGOST3410PrivateKey implements ECPrivateKey, org.bouncycastle.jce.interfaces.ECPrivateKey, Wja3o2vx62 {
    static final long serialVersionUID = 7245981689601667138L;
    private String algorithm = "ECGOST3410";
    private transient BsUTWEAMAI attrCarrier = new BsUTWEAMAI();
    private transient BigInteger d;
    private transient ECParameterSpec ecSpec;
    private transient C8877cWbN6pumKk gostParams;
    private transient C8878eyd3OXAZgV publicKey;
    private boolean withCompression;

    public BCECGOST3410PrivateKey() {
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

    private C8878eyd3OXAZgV getPublicKeyDetails(BCECGOST3410PublicKey bCECGOST3410PublicKey) {
        try {
            return OooOOO.OooO0OO(C8825OooOOO0.OooO0oo(bCECGOST3410PublicKey.getEncoded())).OooO0Oo();
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0117  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0122  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void populateFromPrivKeyInfo(oOOO0O0O.oOO000oo.BsUTWEAMAI r10) throws java.io.IOException {
        /*
            r9 = this;
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r0 = r10.OooO0Oo()
            oOOO0O0O.oO0oooOo.cWbN6pumKk r0 = r0.OooO0OO()
            oOOO0O0O.oO0oooOo.OooOOO0 r1 = r0.BsUTWEAMAI()
            boolean r2 = r1 instanceof oOOO0O0O.oO0oooOo.C8827OooOOOo
            if (r2 == 0) goto L_0x0093
            oOOO0O0O.oO0oooOo.OooOOOo r2 = oOOO0O0O.oO0oooOo.C8827OooOOOo.OooOOO0(r1)
            int r2 = r2.size()
            r3 = 2
            if (r2 == r3) goto L_0x0026
            oOOO0O0O.oO0oooOo.OooOOOo r1 = oOOO0O0O.oO0oooOo.C8827OooOOOo.OooOOO0(r1)
            int r1 = r1.size()
            r2 = 3
            if (r1 != r2) goto L_0x0093
        L_0x0026:
            oOOO0O0O.oO.R7N8DF4OVS r0 = oOOO0O0O.oO.R7N8DF4OVS.OooO0OO(r0)
            r9.gostParams = r0
            oOOO0O0O.oO0oooOo.OooO r1 = r0.OooO0Oo()
            java.lang.String r1 = oOOO0O0O.oO.eyd3OXAZgV.BsUTWEAMAI(r1)
            oOOO0O0O.oOO0OOOO.Wja3o2vx62 r1 = oOOO0O0O.o0000O0.DxDJysLV5r.OooOO0O(r1)
            oOOO0O0O.oOO0OOo.SJowARcXwM r2 = r1.HISPj7KHQ7()
            java.security.spec.EllipticCurve r5 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0oO(r2)
            oOOO0O0O.oOO0OOOO.eyd3OXAZgV r2 = new oOOO0O0O.oOO0OOOO.eyd3OXAZgV
            oOOO0O0O.oO0oooOo.OooO r0 = r0.OooO0Oo()
            java.lang.String r4 = oOOO0O0O.oO.eyd3OXAZgV.BsUTWEAMAI(r0)
            oOOO0O0O.oOO0OOo.OooO r0 = r1.Wja3o2vx62()
            java.security.spec.ECPoint r6 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO(r0)
            java.math.BigInteger r7 = r1.DxDJysLV5r()
            java.math.BigInteger r8 = r1.eyd3OXAZgV()
            r3 = r2
            r3.<init>(r4, r5, r6, r7, r8)
            r9.ecSpec = r2
            oOOO0O0O.oO0oooOo.OooOOO0 r10 = r10.OooO0oO()
            boolean r0 = r10 instanceof oOOO0O0O.oO0oooOo.C8816OooO0Oo
            if (r0 == 0) goto L_0x0074
            oOOO0O0O.oO0oooOo.OooO0Oo r10 = oOOO0O0O.oO0oooOo.C8816OooO0Oo.OooOO0O(r10)
            java.math.BigInteger r10 = r10.OooOO0o()
            r9.d = r10
            goto L_0x0132
        L_0x0074:
            oOOO0O0O.oO0oooOo.OooOO0 r10 = oOOO0O0O.oO0oooOo.C8821OooOO0.OooOO0O(r10)
            byte[] r10 = r10.o0000OO0
            int r0 = r10.length
            byte[] r0 = new byte[r0]
            r1 = 0
        L_0x007e:
            int r2 = r10.length
            r3 = 1
            if (r1 == r2) goto L_0x008c
            int r2 = r10.length
            int r2 = r2 - r3
            int r2 = r2 - r1
            byte r2 = r10[r2]
            r0[r1] = r2
            int r1 = r1 + 1
            goto L_0x007e
        L_0x008c:
            java.math.BigInteger r10 = new java.math.BigInteger
            r10.<init>(r3, r0)
            goto L_0x011f
        L_0x0093:
            oOOO0O0O.oOO00OOo.cWbN6pumKk r0 = oOOO0O0O.oOO00OOo.C8928cWbN6pumKk.OooO00o(r0)
            boolean r1 = r0.OooO0Oo()
            if (r1 == 0) goto L_0x00d9
            oOOO0O0O.oO0oooOo.OooOOO0 r0 = r0.OooO0O0()
            oOOO0O0O.oO0oooOo.OooO r0 = oOOO0O0O.oO0oooOo.C8812OooO.OooOOOO(r0)
            oOOO0O0O.oOO00OOo.OyIbF7L6XB r1 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOOo(r0)
            if (r1 == 0) goto L_0x00d3
            java.lang.String r3 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOOO(r0)
            oOOO0O0O.oOO0OOo.SJowARcXwM r0 = r1.OooO00o()
            r1.OooO0o()
            java.security.spec.EllipticCurve r4 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0oO(r0)
            oOOO0O0O.oOO0OOOO.eyd3OXAZgV r0 = new oOOO0O0O.oOO0OOOO.eyd3OXAZgV
            oOOO0O0O.oOO0OOo.OooO r2 = r1.OooO0O0()
            java.security.spec.ECPoint r5 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO(r2)
            java.math.BigInteger r6 = r1.OooO0o0()
            java.math.BigInteger r7 = r1.OooO0OO()
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7)
        L_0x00d0:
            r9.ecSpec = r0
            goto L_0x010f
        L_0x00d3:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            r10.<init>()
            throw r10
        L_0x00d9:
            boolean r1 = r0.OooO0OO()
            if (r1 == 0) goto L_0x00e1
            r0 = 0
            goto L_0x00d0
        L_0x00e1:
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
            r9.ecSpec = r2
        L_0x010f:
            oOOO0O0O.oO0oooOo.OooOOO0 r10 = r10.OooO0oO()
            boolean r0 = r10 instanceof oOOO0O0O.oO0oooOo.C8816OooO0Oo
            if (r0 == 0) goto L_0x0122
            oOOO0O0O.oO0oooOo.OooO0Oo r10 = oOOO0O0O.oO0oooOo.C8816OooO0Oo.OooOO0O(r10)
            java.math.BigInteger r10 = r10.OooOOO0()
        L_0x011f:
            r9.d = r10
            goto L_0x0132
        L_0x0122:
            oOOO0O0O.oOO00O00.HISPj7KHQ7 r10 = oOOO0O0O.oOO00O00.HISPj7KHQ7.OooO00o(r10)
            java.math.BigInteger r0 = r10.OooO0O0()
            r9.d = r0
            oOOO0O0O.oO0oooOo.eyd3OXAZgV r10 = r10.OooO0OO()
            r9.publicKey = r10
        L_0x0132:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ecgost.BCECGOST3410PrivateKey.populateFromPrivKeyInfo(oOOO0O0O.oOO000oo.BsUTWEAMAI):void");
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
        if (!(obj instanceof BCECGOST3410PrivateKey)) {
            return false;
        }
        BCECGOST3410PrivateKey bCECGOST3410PrivateKey = (BCECGOST3410PrivateKey) obj;
        return getD().equals(bCECGOST3410PrivateKey.getD()) && engineGetSpec().equals(bCECGOST3410PrivateKey.engineGetSpec());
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

    /* JADX WARNING: Removed duplicated region for block: B:20:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00c1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] getEncoded() {
        /*
            r8 = this;
            oOOO0O0O.oO0oooOo.cWbN6pumKk r0 = r8.gostParams
            r1 = 0
            if (r0 == 0) goto L_0x002a
            r0 = 32
            byte[] r0 = new byte[r0]
            r2 = 0
            java.math.BigInteger r3 = r8.getS()
            r8.extractBytes(r0, r2, r3)
            oOOO0O0O.oOO000oo.BsUTWEAMAI r2 = new oOOO0O0O.oOO000oo.BsUTWEAMAI     // Catch:{ IOException -> 0x0029 }
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r3 = new oOOO0O0O.oOO00OOO.HISPj7KHQ7     // Catch:{ IOException -> 0x0029 }
            oOOO0O0O.oO0oooOo.OooO r4 = oOOO0O0O.oO.HISPj7KHQ7.OooO00o     // Catch:{ IOException -> 0x0029 }
            oOOO0O0O.oO0oooOo.cWbN6pumKk r5 = r8.gostParams     // Catch:{ IOException -> 0x0029 }
            r3.<init>(r4, r5)     // Catch:{ IOException -> 0x0029 }
            oOOO0O0O.oO0oooOo.o000oOoO r4 = new oOOO0O0O.oO0oooOo.o000oOoO     // Catch:{ IOException -> 0x0029 }
            r4.<init>(r0)     // Catch:{ IOException -> 0x0029 }
            r2.<init>(r3, r4, r1, r1)     // Catch:{ IOException -> 0x0029 }
            byte[] r0 = r2.SJowARcXwM()     // Catch:{ IOException -> 0x0029 }
            return r0
        L_0x0029:
            return r1
        L_0x002a:
            java.security.spec.ECParameterSpec r0 = r8.ecSpec
            boolean r2 = r0 instanceof oOOO0O0O.oOO0OOOO.eyd3OXAZgV
            if (r2 == 0) goto L_0x005f
            oOOO0O0O.oOO0OOOO.eyd3OXAZgV r0 = (oOOO0O0O.oOO0OOOO.eyd3OXAZgV) r0
            java.lang.String r0 = r0.HISPj7KHQ7()
            oOOO0O0O.oO0oooOo.OooO r0 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOOoo(r0)
            if (r0 != 0) goto L_0x0049
            oOOO0O0O.oO0oooOo.OooO r0 = new oOOO0O0O.oO0oooOo.OooO
            java.security.spec.ECParameterSpec r2 = r8.ecSpec
            oOOO0O0O.oOO0OOOO.eyd3OXAZgV r2 = (oOOO0O0O.oOO0OOOO.eyd3OXAZgV) r2
            java.lang.String r2 = r2.HISPj7KHQ7()
            r0.<init>(r2)
        L_0x0049:
            oOOO0O0O.oOO00OOo.cWbN6pumKk r2 = new oOOO0O0O.oOO00OOo.cWbN6pumKk
            r2.<init>((oOOO0O0O.oO0oooOo.C8812OooO) r0)
        L_0x004e:
            oOOO0O0O.oOO0O0o0.HISPj7KHQ7 r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.CONFIGURATION
            java.security.spec.ECParameterSpec r3 = r8.ecSpec
            java.math.BigInteger r3 = r3.getOrder()
            java.math.BigInteger r4 = r8.getS()
            int r0 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOo0(r0, r3, r4)
            goto L_0x00b1
        L_0x005f:
            if (r0 != 0) goto L_0x0071
            oOOO0O0O.oOO00OOo.cWbN6pumKk r2 = new oOOO0O0O.oOO00OOo.cWbN6pumKk
            r2.<init>()
            oOOO0O0O.oOO0O0o0.HISPj7KHQ7 r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.CONFIGURATION
            java.math.BigInteger r3 = r8.getS()
            int r0 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOo0(r0, r1, r3)
            goto L_0x00b1
        L_0x0071:
            java.security.spec.EllipticCurve r0 = r0.getCurve()
            oOOO0O0O.oOO0OOo.SJowARcXwM r3 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0oo(r0)
            oOOO0O0O.oOO00OOo.OyIbF7L6XB r0 = new oOOO0O0O.oOO00OOo.OyIbF7L6XB
            oOOO0O0O.oOO00OOo.OooO0O0 r4 = new oOOO0O0O.oOO00OOo.OooO0O0
            java.security.spec.ECParameterSpec r2 = r8.ecSpec
            java.security.spec.ECPoint r2 = r2.getGenerator()
            oOOO0O0O.oOO0OOo.OooO r2 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOO0O(r3, r2)
            boolean r5 = r8.withCompression
            r4.<init>((oOOO0O0O.oOO0OOo.OooO) r2, (boolean) r5)
            java.security.spec.ECParameterSpec r2 = r8.ecSpec
            java.math.BigInteger r5 = r2.getOrder()
            java.security.spec.ECParameterSpec r2 = r8.ecSpec
            int r2 = r2.getCofactor()
            long r6 = (long) r2
            java.math.BigInteger r6 = java.math.BigInteger.valueOf(r6)
            java.security.spec.ECParameterSpec r2 = r8.ecSpec
            java.security.spec.EllipticCurve r2 = r2.getCurve()
            byte[] r7 = r2.getSeed()
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            oOOO0O0O.oOO00OOo.cWbN6pumKk r2 = new oOOO0O0O.oOO00OOo.cWbN6pumKk
            r2.<init>((oOOO0O0O.oOO00OOo.C8924OyIbF7L6XB) r0)
            goto L_0x004e
        L_0x00b1:
            oOOO0O0O.oO0oooOo.eyd3OXAZgV r3 = r8.publicKey
            if (r3 == 0) goto L_0x00c1
            oOOO0O0O.oOO00O00.HISPj7KHQ7 r3 = new oOOO0O0O.oOO00O00.HISPj7KHQ7
            java.math.BigInteger r4 = r8.getS()
            oOOO0O0O.oO0oooOo.eyd3OXAZgV r5 = r8.publicKey
            r3.<init>(r0, r4, r5, r2)
            goto L_0x00ca
        L_0x00c1:
            oOOO0O0O.oOO00O00.HISPj7KHQ7 r3 = new oOOO0O0O.oOO00O00.HISPj7KHQ7
            java.math.BigInteger r4 = r8.getS()
            r3.<init>(r0, r4, r1, r2)
        L_0x00ca:
            oOOO0O0O.oOO000oo.BsUTWEAMAI r0 = new oOOO0O0O.oOO000oo.BsUTWEAMAI     // Catch:{ IOException -> 0x00e3 }
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r4 = new oOOO0O0O.oOO00OOO.HISPj7KHQ7     // Catch:{ IOException -> 0x00e3 }
            oOOO0O0O.oO0oooOo.OooO r5 = oOOO0O0O.oO.HISPj7KHQ7.OooO00o     // Catch:{ IOException -> 0x00e3 }
            oOOO0O0O.oO0oooOo.OooOOO0 r2 = r2.BsUTWEAMAI()     // Catch:{ IOException -> 0x00e3 }
            r4.<init>(r5, r2)     // Catch:{ IOException -> 0x00e3 }
            oOOO0O0O.oO0oooOo.OooOOO0 r2 = r3.BsUTWEAMAI()     // Catch:{ IOException -> 0x00e3 }
            r0.<init>(r4, r2, r1, r1)     // Catch:{ IOException -> 0x00e3 }
            byte[] r0 = r0.SJowARcXwM()     // Catch:{ IOException -> 0x00e3 }
            return r0
        L_0x00e3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ecgost.BCECGOST3410PrivateKey.getEncoded():byte[]");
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

    public BCECGOST3410PrivateKey(String str, C10038OooO0o oooO0o) {
        this.algorithm = str;
        throw null;
    }

    public BCECGOST3410PrivateKey(String str, C10038OooO0o oooO0o, BCECGOST3410PublicKey bCECGOST3410PublicKey, ECParameterSpec eCParameterSpec) {
        this.algorithm = str;
        throw null;
    }

    public BCECGOST3410PrivateKey(String str, C10038OooO0o oooO0o, BCECGOST3410PublicKey bCECGOST3410PublicKey, DxDJysLV5r dxDJysLV5r) {
        this.algorithm = str;
        throw null;
    }

    public BCECGOST3410PrivateKey(ECPrivateKey eCPrivateKey) {
        this.d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
    }

    public BCECGOST3410PrivateKey(ECPrivateKeySpec eCPrivateKeySpec) {
        this.d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
    }

    public BCECGOST3410PrivateKey(oOOO0O0O.oOO000oo.BsUTWEAMAI bsUTWEAMAI) throws IOException {
        populateFromPrivKeyInfo(bsUTWEAMAI);
    }

    public BCECGOST3410PrivateKey(oOOO0O0O.oOO0OOOO.BsUTWEAMAI bsUTWEAMAI) {
        throw null;
    }

    public BCECGOST3410PrivateKey(BCECGOST3410PrivateKey bCECGOST3410PrivateKey) {
        this.d = bCECGOST3410PrivateKey.d;
        this.ecSpec = bCECGOST3410PrivateKey.ecSpec;
        this.withCompression = bCECGOST3410PrivateKey.withCompression;
        this.attrCarrier = bCECGOST3410PrivateKey.attrCarrier;
        this.publicKey = bCECGOST3410PrivateKey.publicKey;
        this.gostParams = bCECGOST3410PrivateKey.gostParams;
    }
}
