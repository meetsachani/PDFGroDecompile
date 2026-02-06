package org.bouncycastle.jce.provider;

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
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oO0oooOo.C8878eyd3OXAZgV;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO00OOo.C8919OooO0O0;
import oOOO0O0O.oOO00OOo.C8922OooO0o;
import oOOO0O0O.oOO00OOo.C8924OyIbF7L6XB;
import oOOO0O0O.oOO00OOo.C8928cWbN6pumKk;
import oOOO0O0O.oOO0O0OO.BsUTWEAMAI;
import oOOO0O0O.oOO0OO.Wja3o2vx62;
import oOOO0O0O.oOO0OOOO.DxDJysLV5r;
import oOOO0O0O.oOO0OOOO.eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.SJowARcXwM;
import oOOO0O0O.oOOO00oO.OooO00o;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.ooooOOo0.C10038OooO0o;

public class JCEECPrivateKey implements ECPrivateKey, org.bouncycastle.jce.interfaces.ECPrivateKey, Wja3o2vx62 {
    private String algorithm = "EC";
    private BsUTWEAMAI attrCarrier = new BsUTWEAMAI();
    private BigInteger d;
    private ECParameterSpec ecSpec;
    private C8878eyd3OXAZgV publicKey;
    private boolean withCompression;

    public JCEECPrivateKey() {
    }

    private C8878eyd3OXAZgV getPublicKeyDetails(JCEECPublicKey jCEECPublicKey) {
        try {
            return OooOOO.OooO0OO(C8825OooOOO0.OooO0oo(jCEECPublicKey.getEncoded())).OooO0Oo();
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: oOOO0O0O.oOO0OOOO.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.security.spec.ECParameterSpec} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: oOOO0O0O.oOO0OOOO.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: oOOO0O0O.oOO0OOOO.eyd3OXAZgV} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0091  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void populateFromPrivKeyInfo(oOOO0O0O.oOO000oo.BsUTWEAMAI r10) throws java.io.IOException {
        /*
            r9 = this;
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r0 = r10.OooO0Oo()
            oOOO0O0O.oO0oooOo.cWbN6pumKk r0 = r0.OooO0OO()
            oOOO0O0O.oOO00OOo.cWbN6pumKk r0 = oOOO0O0O.oOO00OOo.C8928cWbN6pumKk.OooO00o(r0)
            boolean r1 = r0.OooO0Oo()
            if (r1 == 0) goto L_0x0046
            oOOO0O0O.oO0oooOo.OooOOO0 r0 = r0.OooO0O0()
            oOOO0O0O.oO0oooOo.OooO r0 = oOOO0O0O.oO0oooOo.C8812OooO.OooOOOO(r0)
            oOOO0O0O.oOO00OOo.OyIbF7L6XB r1 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOOo(r0)
            if (r1 == 0) goto L_0x007e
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
            goto L_0x007c
        L_0x0046:
            boolean r1 = r0.OooO0OO()
            if (r1 == 0) goto L_0x0050
            r0 = 0
            r9.ecSpec = r0
            goto L_0x007e
        L_0x0050:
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
        L_0x007c:
            r9.ecSpec = r2
        L_0x007e:
            oOOO0O0O.oO0oooOo.OooOOO0 r10 = r10.OooO0oO()
            boolean r0 = r10 instanceof oOOO0O0O.oO0oooOo.C8816OooO0Oo
            if (r0 == 0) goto L_0x0091
            oOOO0O0O.oO0oooOo.OooO0Oo r10 = oOOO0O0O.oO0oooOo.C8816OooO0Oo.OooOO0O(r10)
            java.math.BigInteger r10 = r10.OooOOO0()
            r9.d = r10
            goto L_0x00a4
        L_0x0091:
            oOOO0O0O.oOO00O00.Wja3o2vx62 r0 = new oOOO0O0O.oOO00O00.Wja3o2vx62
            oOOO0O0O.oO0oooOo.OooOOOo r10 = (oOOO0O0O.oO0oooOo.C8827OooOOOo) r10
            r0.<init>(r10)
            java.math.BigInteger r10 = r0.OooO00o()
            r9.d = r10
            oOOO0O0O.oO0oooOo.eyd3OXAZgV r10 = r0.OooO0O0()
            r9.publicKey = r10
        L_0x00a4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.JCEECPrivateKey.populateFromPrivKeyInfo(oOOO0O0O.oOO000oo.BsUTWEAMAI):void");
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        populateFromPrivKeyInfo(oOOO0O0O.oOO000oo.BsUTWEAMAI.OooO0O0(C8825OooOOO0.OooO0oo((byte[]) objectInputStream.readObject())));
        this.algorithm = (String) objectInputStream.readObject();
        this.withCompression = objectInputStream.readBoolean();
        BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI();
        this.attrCarrier = bsUTWEAMAI;
        bsUTWEAMAI.HISPj7KHQ7(objectInputStream);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getEncoded());
        objectOutputStream.writeObject(this.algorithm);
        objectOutputStream.writeBoolean(this.withCompression);
        this.attrCarrier.Wja3o2vx62(objectOutputStream);
    }

    public DxDJysLV5r engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOOO0(eCParameterSpec) : ((oOOO0O0O.oOO0OOO.Wja3o2vx62) BouncyCastleProvider.CONFIGURATION).eyd3OXAZgV();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof JCEECPrivateKey)) {
            return false;
        }
        JCEECPrivateKey jCEECPrivateKey = (JCEECPrivateKey) obj;
        return getD().equals(jCEECPrivateKey.getD()) && engineGetSpec().equals(jCEECPrivateKey.engineGetSpec());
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

    public byte[] getEncoded() {
        C8928cWbN6pumKk cwbn6pumkk;
        ECParameterSpec eCParameterSpec = this.ecSpec;
        if (eCParameterSpec instanceof eyd3OXAZgV) {
            C8812OooO OooOOoo = C9591OooOO0o.OooOOoo(((eyd3OXAZgV) eCParameterSpec).HISPj7KHQ7());
            if (OooOOoo == null) {
                OooOOoo = new C8812OooO(((eyd3OXAZgV) this.ecSpec).HISPj7KHQ7());
            }
            cwbn6pumkk = new C8928cWbN6pumKk(OooOOoo);
        } else if (eCParameterSpec == null) {
            cwbn6pumkk = new C8928cWbN6pumKk();
        } else {
            SJowARcXwM OooO0oo = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0oo(eCParameterSpec.getCurve());
            cwbn6pumkk = new C8928cWbN6pumKk(new C8924OyIbF7L6XB(OooO0oo, new C8919OooO0O0(oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOO0O(OooO0oo, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf((long) this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
        }
        oOOO0O0O.oOO00O00.Wja3o2vx62 wja3o2vx62 = this.publicKey != null ? new oOOO0O0O.oOO00O00.Wja3o2vx62(getS(), this.publicKey, cwbn6pumkk) : new oOOO0O0O.oOO00O00.Wja3o2vx62(getS(), (C8878eyd3OXAZgV) null, cwbn6pumkk);
        try {
            return (this.algorithm.equals("ECGOST3410") ? new oOOO0O0O.oOO000oo.BsUTWEAMAI(new HISPj7KHQ7(oOOO0O0O.oO.HISPj7KHQ7.OooO00o, cwbn6pumkk.BsUTWEAMAI()), wja3o2vx62.BsUTWEAMAI(), (C8829OooOOo0) null, (byte[]) null) : new oOOO0O0O.oOO000oo.BsUTWEAMAI(new HISPj7KHQ7(C8922OooO0o.OooooOo, cwbn6pumkk.BsUTWEAMAI()), wja3o2vx62.BsUTWEAMAI(), (C8829OooOOo0) null, (byte[]) null)).SJowARcXwM();
        } catch (IOException unused) {
            return null;
        }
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
        StringBuffer stringBuffer = new StringBuffer("EC Private Key");
        String Wja3o2vx62 = OooO00o.Wja3o2vx62();
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("             S: ");
        stringBuffer.append(this.d.toString(16));
        stringBuffer.append(Wja3o2vx62);
        return stringBuffer.toString();
    }

    public JCEECPrivateKey(String str, ECPrivateKeySpec eCPrivateKeySpec) {
        this.algorithm = str;
        this.d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
    }

    public JCEECPrivateKey(String str, oOOO0O0O.oOO0OOOO.BsUTWEAMAI bsUTWEAMAI) {
        this.algorithm = str;
        throw null;
    }

    public JCEECPrivateKey(String str, C10038OooO0o oooO0o) {
        this.algorithm = str;
        throw null;
    }

    public JCEECPrivateKey(String str, C10038OooO0o oooO0o, JCEECPublicKey jCEECPublicKey, ECParameterSpec eCParameterSpec) {
        this.algorithm = str;
        throw null;
    }

    public JCEECPrivateKey(String str, C10038OooO0o oooO0o, JCEECPublicKey jCEECPublicKey, DxDJysLV5r dxDJysLV5r) {
        this.algorithm = str;
        throw null;
    }

    public JCEECPrivateKey(String str, JCEECPrivateKey jCEECPrivateKey) {
        this.algorithm = str;
        this.d = jCEECPrivateKey.d;
        this.ecSpec = jCEECPrivateKey.ecSpec;
        this.withCompression = jCEECPrivateKey.withCompression;
        this.attrCarrier = jCEECPrivateKey.attrCarrier;
        this.publicKey = jCEECPrivateKey.publicKey;
    }

    public JCEECPrivateKey(ECPrivateKey eCPrivateKey) {
        this.d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
    }

    public JCEECPrivateKey(oOOO0O0O.oOO000oo.BsUTWEAMAI bsUTWEAMAI) throws IOException {
        populateFromPrivKeyInfo(bsUTWEAMAI);
    }
}
