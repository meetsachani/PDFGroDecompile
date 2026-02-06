package org.bouncycastle.jcajce.provider.asymmetric.dstu;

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

public class BCDSTU4145PrivateKey implements ECPrivateKey, org.bouncycastle.jce.interfaces.ECPrivateKey, Wja3o2vx62 {
    static final long serialVersionUID = 7245981689601667138L;
    private String algorithm = "DSTU4145";
    private transient BsUTWEAMAI attrCarrier = new BsUTWEAMAI();
    private transient BigInteger d;
    private transient ECParameterSpec ecSpec;
    private transient C8878eyd3OXAZgV publicKey;
    private boolean withCompression;

    public BCDSTU4145PrivateKey() {
    }

    private C8878eyd3OXAZgV getPublicKeyDetails(BCDSTU4145PublicKey bCDSTU4145PublicKey) {
        try {
            return OooOOO.OooO0OO(C8825OooOOO0.OooO0oo(bCDSTU4145PublicKey.getEncoded())).OooO0Oo();
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: oOOO0O0O.oOO0OOOO.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v0, resolved type: oOOO0O0O.oOO0OOOO.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: oOOO0O0O.oOO0OOOO.DxDJysLV5r} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: java.security.spec.ECParameterSpec} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: oOOO0O0O.oOO0OOOO.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v15, resolved type: oOOO0O0O.oOO0OOOO.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v16, resolved type: oOOO0O0O.oOO0OOOO.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v8, resolved type: oOOO0O0O.oOO0OOOO.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v9, resolved type: oOOO0O0O.oOO0OOOO.eyd3OXAZgV} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0183  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x018e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void populateFromPrivKeyInfo(oOOO0O0O.oOO000oo.BsUTWEAMAI r12) throws java.io.IOException {
        /*
            r11 = this;
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r0 = r12.OooO0Oo()
            oOOO0O0O.oO0oooOo.cWbN6pumKk r0 = r0.OooO0OO()
            oOOO0O0O.oOO00OOo.cWbN6pumKk r0 = oOOO0O0O.oOO00OOo.C8928cWbN6pumKk.OooO00o(r0)
            boolean r1 = r0.OooO0Oo()
            if (r1 == 0) goto L_0x0070
            oOOO0O0O.oO0oooOo.OooOOO0 r0 = r0.OooO0O0()
            oOOO0O0O.oO0oooOo.OooO r0 = oOOO0O0O.oO0oooOo.C8812OooO.OooOOOO(r0)
            oOOO0O0O.oOO00OOo.OyIbF7L6XB r1 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOOo(r0)
            if (r1 != 0) goto L_0x004a
            oOOO0O0O.ooooOOo0.OooO0OO r1 = oOOO0O0O.oOO00O0O.eyd3OXAZgV.HISPj7KHQ7(r0)
            oOOO0O0O.oOO0OOo.SJowARcXwM r2 = r1.HISPj7KHQ7()
            r1.BsUTWEAMAI()
            java.security.spec.EllipticCurve r5 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0oO(r2)
            oOOO0O0O.oOO0OOOO.eyd3OXAZgV r2 = new oOOO0O0O.oOO0OOOO.eyd3OXAZgV
            java.lang.String r4 = r0.OooOOO()
            oOOO0O0O.oOO0OOo.OooO r0 = r1.Wja3o2vx62()
            java.security.spec.ECPoint r6 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO(r0)
            java.math.BigInteger r7 = r1.DxDJysLV5r()
            java.math.BigInteger r8 = r1.eyd3OXAZgV()
            r3 = r2
            r3.<init>(r4, r5, r6, r7, r8)
            goto L_0x00b8
        L_0x004a:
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
            goto L_0x00b8
        L_0x0070:
            boolean r1 = r0.OooO0OO()
            if (r1 == 0) goto L_0x007b
            r0 = 0
            r11.ecSpec = r0
            goto L_0x017b
        L_0x007b:
            oOOO0O0O.oO0oooOo.OooOOO0 r1 = r0.OooO0O0()
            oOOO0O0O.oO0oooOo.OooOOOo r1 = oOOO0O0O.oO0oooOo.C8827OooOOOo.OooOOO0(r1)
            r2 = 0
            oOOO0O0O.oO0oooOo.cWbN6pumKk r2 = r1.OooOOOO(r2)
            boolean r2 = r2 instanceof oOOO0O0O.oO0oooOo.C8816OooO0Oo
            if (r2 == 0) goto L_0x00bc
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
        L_0x00b8:
            r11.ecSpec = r2
            goto L_0x017b
        L_0x00bc:
            oOOO0O0O.oOO00O0O.DxDJysLV5r r0 = oOOO0O0O.oOO00O0O.DxDJysLV5r.OooO0Oo(r1)
            boolean r1 = r0.OooO0o()
            if (r1 == 0) goto L_0x00ed
            oOOO0O0O.oO0oooOo.OooO r0 = r0.OooO0o0()
            oOOO0O0O.ooooOOo0.OooO0OO r1 = oOOO0O0O.oOO00O0O.eyd3OXAZgV.HISPj7KHQ7(r0)
            oOOO0O0O.oOO0OOOO.Wja3o2vx62 r9 = new oOOO0O0O.oOO0OOOO.Wja3o2vx62
            java.lang.String r3 = r0.OooOOO()
            oOOO0O0O.oOO0OOo.SJowARcXwM r4 = r1.HISPj7KHQ7()
            oOOO0O0O.oOO0OOo.OooO r5 = r1.Wja3o2vx62()
            java.math.BigInteger r6 = r1.DxDJysLV5r()
            java.math.BigInteger r7 = r1.eyd3OXAZgV()
            byte[] r8 = r1.BsUTWEAMAI()
            r2 = r9
            r2.<init>(r3, r4, r5, r6, r7, r8)
            goto L_0x0158
        L_0x00ed:
            oOOO0O0O.oOO00O0O.Wja3o2vx62 r0 = r0.OooO0OO()
            oOOO0O0O.oO0oooOo.OooOO0 r1 = r0.o0000OOo
            byte[] r1 = r1.o0000OO0
            byte[] r1 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0o(r1)
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r2 = r12.OooO0Oo()
            oOOO0O0O.oO0oooOo.OooO r2 = r2.OooO00o()
            oOOO0O0O.oO0oooOo.OooO r3 = oOOO0O0O.oOO00O0O.BsUTWEAMAI.HISPj7KHQ7
            boolean r2 = r2.OooO0oO(r3)
            if (r2 == 0) goto L_0x010c
            r11.reverseBytes(r1)
        L_0x010c:
            oOOO0O0O.oOO0OOo.R7N8DF4OVS r2 = new oOOO0O0O.oOO0OOo.R7N8DF4OVS
            oOOO0O0O.oOO00O0O.HISPj7KHQ7 r4 = r0.o0000OO
            int r5 = r4.OooO0o0()
            int r6 = r4.OooO0O0()
            int r7 = r4.OooO0OO()
            int r8 = r4.OooO0Oo()
            oOOO0O0O.oO0oooOo.OooO0Oo r4 = r0.o0000OOO
            java.math.BigInteger r9 = r4.OooOOO0()
            java.math.BigInteger r10 = new java.math.BigInteger
            r4 = 1
            r10.<init>(r4, r1)
            r4 = r2
            r4.<init>((int) r5, (int) r6, (int) r7, (int) r8, (java.math.BigInteger) r9, (java.math.BigInteger) r10)
            oOOO0O0O.oO0oooOo.OooOO0 r1 = r0.o0000Oo
            byte[] r1 = r1.o0000OO0
            byte[] r1 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0o(r1)
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r4 = r12.OooO0Oo()
            oOOO0O0O.oO0oooOo.OooO r4 = r4.OooO00o()
            boolean r3 = r4.OooO0oO(r3)
            if (r3 == 0) goto L_0x0149
            r11.reverseBytes(r1)
        L_0x0149:
            oOOO0O0O.oOO0OOOO.DxDJysLV5r r9 = new oOOO0O0O.oOO0OOOO.DxDJysLV5r
            oOOO0O0O.oOO0OOo.OooO r1 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOOo(r2, r1)
            oOOO0O0O.oO0oooOo.OooO0Oo r0 = r0.o0000Oo0
            java.math.BigInteger r0 = r0.OooOOO0()
            r9.<init>(r2, r1, r0)
        L_0x0158:
            oOOO0O0O.oOO0OOo.SJowARcXwM r0 = r9.HISPj7KHQ7()
            java.security.spec.EllipticCurve r0 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0oO(r0)
            java.security.spec.ECParameterSpec r1 = new java.security.spec.ECParameterSpec
            oOOO0O0O.oOO0OOo.OooO r2 = r9.Wja3o2vx62()
            java.security.spec.ECPoint r2 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO(r2)
            java.math.BigInteger r3 = r9.DxDJysLV5r()
            java.math.BigInteger r4 = r9.eyd3OXAZgV()
            int r4 = r4.intValue()
            r1.<init>(r0, r2, r3, r4)
            r11.ecSpec = r1
        L_0x017b:
            oOOO0O0O.oO0oooOo.OooOOO0 r12 = r12.OooO0oO()
            boolean r0 = r12 instanceof oOOO0O0O.oO0oooOo.C8816OooO0Oo
            if (r0 == 0) goto L_0x018e
            oOOO0O0O.oO0oooOo.OooO0Oo r12 = oOOO0O0O.oO0oooOo.C8816OooO0Oo.OooOO0O(r12)
            java.math.BigInteger r12 = r12.OooOOO0()
            r11.d = r12
            goto L_0x019e
        L_0x018e:
            oOOO0O0O.oOO00O00.HISPj7KHQ7 r12 = oOOO0O0O.oOO00O00.HISPj7KHQ7.OooO00o(r12)
            java.math.BigInteger r0 = r12.OooO0O0()
            r11.d = r0
            oOOO0O0O.oO0oooOo.eyd3OXAZgV r12 = r12.OooO0OO()
            r11.publicKey = r12
        L_0x019e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.dstu.BCDSTU4145PrivateKey.populateFromPrivKeyInfo(oOOO0O0O.oOO000oo.BsUTWEAMAI):void");
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        populateFromPrivKeyInfo(oOOO0O0O.oOO000oo.BsUTWEAMAI.OooO0O0(C8825OooOOO0.OooO0oo((byte[]) objectInputStream.readObject())));
        this.attrCarrier = new BsUTWEAMAI();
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

    public DxDJysLV5r engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOOO0(eCParameterSpec) : ((oOOO0O0O.oOO0OOO.Wja3o2vx62) BouncyCastleProvider.CONFIGURATION).eyd3OXAZgV();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCDSTU4145PrivateKey)) {
            return false;
        }
        BCDSTU4145PrivateKey bCDSTU4145PrivateKey = (BCDSTU4145PrivateKey) obj;
        return getD().equals(bCDSTU4145PrivateKey.getD()) && engineGetSpec().equals(bCDSTU4145PrivateKey.engineGetSpec());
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

    /* JADX WARNING: Removed duplicated region for block: B:12:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x00ab A[Catch:{ IOException -> 0x00d9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00c0 A[Catch:{ IOException -> 0x00d9 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] getEncoded() {
        /*
            r9 = this;
            java.security.spec.ECParameterSpec r0 = r9.ecSpec
            boolean r1 = r0 instanceof oOOO0O0O.oOO0OOOO.eyd3OXAZgV
            r2 = 0
            if (r1 == 0) goto L_0x0036
            oOOO0O0O.oOO0OOOO.eyd3OXAZgV r0 = (oOOO0O0O.oOO0OOOO.eyd3OXAZgV) r0
            java.lang.String r0 = r0.HISPj7KHQ7()
            oOOO0O0O.oO0oooOo.OooO r0 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOOoo(r0)
            if (r0 != 0) goto L_0x0020
            oOOO0O0O.oO0oooOo.OooO r0 = new oOOO0O0O.oO0oooOo.OooO
            java.security.spec.ECParameterSpec r1 = r9.ecSpec
            oOOO0O0O.oOO0OOOO.eyd3OXAZgV r1 = (oOOO0O0O.oOO0OOOO.eyd3OXAZgV) r1
            java.lang.String r1 = r1.HISPj7KHQ7()
            r0.<init>(r1)
        L_0x0020:
            oOOO0O0O.oOO00OOo.cWbN6pumKk r1 = new oOOO0O0O.oOO00OOo.cWbN6pumKk
            r1.<init>((oOOO0O0O.oO0oooOo.C8812OooO) r0)
        L_0x0025:
            oOOO0O0O.oOO0O0o0.HISPj7KHQ7 r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.CONFIGURATION
            java.security.spec.ECParameterSpec r3 = r9.ecSpec
            java.math.BigInteger r3 = r3.getOrder()
            java.math.BigInteger r4 = r9.getS()
            int r0 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOo0(r0, r3, r4)
            goto L_0x0088
        L_0x0036:
            if (r0 != 0) goto L_0x0048
            oOOO0O0O.oOO00OOo.cWbN6pumKk r1 = new oOOO0O0O.oOO00OOo.cWbN6pumKk
            r1.<init>()
            oOOO0O0O.oOO0O0o0.HISPj7KHQ7 r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.CONFIGURATION
            java.math.BigInteger r3 = r9.getS()
            int r0 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOo0(r0, r2, r3)
            goto L_0x0088
        L_0x0048:
            java.security.spec.EllipticCurve r0 = r0.getCurve()
            oOOO0O0O.oOO0OOo.SJowARcXwM r4 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0oo(r0)
            oOOO0O0O.oOO00OOo.OyIbF7L6XB r0 = new oOOO0O0O.oOO00OOo.OyIbF7L6XB
            oOOO0O0O.oOO00OOo.OooO0O0 r5 = new oOOO0O0O.oOO00OOo.OooO0O0
            java.security.spec.ECParameterSpec r1 = r9.ecSpec
            java.security.spec.ECPoint r1 = r1.getGenerator()
            oOOO0O0O.oOO0OOo.OooO r1 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOO0O(r4, r1)
            boolean r3 = r9.withCompression
            r5.<init>((oOOO0O0O.oOO0OOo.OooO) r1, (boolean) r3)
            java.security.spec.ECParameterSpec r1 = r9.ecSpec
            java.math.BigInteger r6 = r1.getOrder()
            java.security.spec.ECParameterSpec r1 = r9.ecSpec
            int r1 = r1.getCofactor()
            long r7 = (long) r1
            java.math.BigInteger r7 = java.math.BigInteger.valueOf(r7)
            java.security.spec.ECParameterSpec r1 = r9.ecSpec
            java.security.spec.EllipticCurve r1 = r1.getCurve()
            byte[] r8 = r1.getSeed()
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8)
            oOOO0O0O.oOO00OOo.cWbN6pumKk r1 = new oOOO0O0O.oOO00OOo.cWbN6pumKk
            r1.<init>((oOOO0O0O.oOO00OOo.C8924OyIbF7L6XB) r0)
            goto L_0x0025
        L_0x0088:
            oOOO0O0O.oO0oooOo.eyd3OXAZgV r3 = r9.publicKey
            if (r3 == 0) goto L_0x0098
            oOOO0O0O.oOO00O00.HISPj7KHQ7 r3 = new oOOO0O0O.oOO00O00.HISPj7KHQ7
            java.math.BigInteger r4 = r9.getS()
            oOOO0O0O.oO0oooOo.eyd3OXAZgV r5 = r9.publicKey
            r3.<init>(r0, r4, r5, r1)
            goto L_0x00a1
        L_0x0098:
            oOOO0O0O.oOO00O00.HISPj7KHQ7 r3 = new oOOO0O0O.oOO00O00.HISPj7KHQ7
            java.math.BigInteger r4 = r9.getS()
            r3.<init>(r0, r4, r2, r1)
        L_0x00a1:
            java.lang.String r0 = r9.algorithm     // Catch:{ IOException -> 0x00d9 }
            java.lang.String r4 = "DSTU4145"
            boolean r0 = r0.equals(r4)     // Catch:{ IOException -> 0x00d9 }
            if (r0 == 0) goto L_0x00c0
            oOOO0O0O.oOO000oo.BsUTWEAMAI r0 = new oOOO0O0O.oOO000oo.BsUTWEAMAI     // Catch:{ IOException -> 0x00d9 }
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r4 = new oOOO0O0O.oOO00OOO.HISPj7KHQ7     // Catch:{ IOException -> 0x00d9 }
            oOOO0O0O.oO0oooOo.OooO r5 = oOOO0O0O.oOO00O0O.BsUTWEAMAI.Wja3o2vx62     // Catch:{ IOException -> 0x00d9 }
            oOOO0O0O.oO0oooOo.OooOOO0 r1 = r1.BsUTWEAMAI()     // Catch:{ IOException -> 0x00d9 }
            r4.<init>(r5, r1)     // Catch:{ IOException -> 0x00d9 }
            oOOO0O0O.oO0oooOo.OooOOO0 r1 = r3.BsUTWEAMAI()     // Catch:{ IOException -> 0x00d9 }
            r0.<init>(r4, r1, r2, r2)     // Catch:{ IOException -> 0x00d9 }
            goto L_0x00d4
        L_0x00c0:
            oOOO0O0O.oOO000oo.BsUTWEAMAI r0 = new oOOO0O0O.oOO000oo.BsUTWEAMAI     // Catch:{ IOException -> 0x00d9 }
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r4 = new oOOO0O0O.oOO00OOO.HISPj7KHQ7     // Catch:{ IOException -> 0x00d9 }
            oOOO0O0O.oO0oooOo.OooO r5 = oOOO0O0O.oOO00OOo.C8922OooO0o.OooooOo     // Catch:{ IOException -> 0x00d9 }
            oOOO0O0O.oO0oooOo.OooOOO0 r1 = r1.BsUTWEAMAI()     // Catch:{ IOException -> 0x00d9 }
            r4.<init>(r5, r1)     // Catch:{ IOException -> 0x00d9 }
            oOOO0O0O.oO0oooOo.OooOOO0 r1 = r3.BsUTWEAMAI()     // Catch:{ IOException -> 0x00d9 }
            r0.<init>(r4, r1, r2, r2)     // Catch:{ IOException -> 0x00d9 }
        L_0x00d4:
            byte[] r0 = r0.SJowARcXwM()     // Catch:{ IOException -> 0x00d9 }
            return r0
        L_0x00d9:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.dstu.BCDSTU4145PrivateKey.getEncoded():byte[]");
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

    public BCDSTU4145PrivateKey(String str, C10038OooO0o oooO0o) {
        this.algorithm = str;
        throw null;
    }

    public BCDSTU4145PrivateKey(String str, C10038OooO0o oooO0o, BCDSTU4145PublicKey bCDSTU4145PublicKey, ECParameterSpec eCParameterSpec) {
        throw null;
    }

    public BCDSTU4145PrivateKey(String str, C10038OooO0o oooO0o, BCDSTU4145PublicKey bCDSTU4145PublicKey, DxDJysLV5r dxDJysLV5r) {
        throw null;
    }

    public BCDSTU4145PrivateKey(ECPrivateKey eCPrivateKey) {
        this.d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
    }

    public BCDSTU4145PrivateKey(ECPrivateKeySpec eCPrivateKeySpec) {
        this.d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
    }

    public BCDSTU4145PrivateKey(oOOO0O0O.oOO000oo.BsUTWEAMAI bsUTWEAMAI) throws IOException {
        populateFromPrivKeyInfo(bsUTWEAMAI);
    }

    public BCDSTU4145PrivateKey(oOOO0O0O.oOO0OOOO.BsUTWEAMAI bsUTWEAMAI) {
        throw null;
    }

    public BCDSTU4145PrivateKey(BCDSTU4145PrivateKey bCDSTU4145PrivateKey) {
        this.d = bCDSTU4145PrivateKey.d;
        this.ecSpec = bCDSTU4145PrivateKey.ecSpec;
        this.withCompression = bCDSTU4145PrivateKey.withCompression;
        this.attrCarrier = bCDSTU4145PrivateKey.attrCarrier;
        this.publicKey = bCDSTU4145PrivateKey.publicKey;
    }
}
