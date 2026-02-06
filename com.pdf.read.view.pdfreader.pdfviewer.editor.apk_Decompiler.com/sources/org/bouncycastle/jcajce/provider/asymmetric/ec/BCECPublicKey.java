package org.bouncycastle.jcajce.provider.asymmetric.ec;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO00OOo.C8922OooO0o;
import oOOO0O0O.oOO0O0o0.HISPj7KHQ7;
import oOOO0O0O.oOO0OOOO.DxDJysLV5r;
import oOOO0O0O.oOO0OOOO.R7N8DF4OVS;
import oOOO0O0O.oOO0OOo.OooO;
import oOOO0O0O.oOO0OOo.SJowARcXwM;
import oOOO0O0O.oOOO00oO.cWbN6pumKk;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.ooooOOo0.C10036OooO0OO;
import oOOO0O0O.ooooOOo0.C10040OooO0oO;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class BCECPublicKey implements ECPublicKey, org.bouncycastle.jce.interfaces.ECPublicKey {
    static final long serialVersionUID = 2422789860422731812L;
    private String algorithm;
    private transient HISPj7KHQ7 configuration;
    private transient C10040OooO0oO ecPublicKey;
    private transient ECParameterSpec ecSpec;
    private transient byte[] encoding;
    private transient boolean oldPcSet;
    private boolean withCompression;

    public BCECPublicKey(String str, ECPublicKeySpec eCPublicKeySpec, HISPj7KHQ7 hISPj7KHQ7) {
        this.algorithm = str;
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new C10040OooO0oO(Wja3o2vx62.OooOO0(params, eCPublicKeySpec.getW()), Wja3o2vx62.OooOoO0(hISPj7KHQ7, eCPublicKeySpec.getParams()));
        this.configuration = hISPj7KHQ7;
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve, C10036OooO0OO oooO0OO) {
        return new ECParameterSpec(ellipticCurve, Wja3o2vx62.OooO(oooO0OO.Wja3o2vx62()), oooO0OO.DxDJysLV5r(), oooO0OO.eyd3OXAZgV().intValue());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v8, resolved type: oOOO0O0O.oOO00OOo.OyIbF7L6XB} */
    /* JADX WARNING: type inference failed for: r10v6, types: [oOOO0O0O.oO0oooOo.OooOOO0] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void populateFromPubKeyInfo(oOOO0O0O.oOO00OOO.OooOOO r10) {
        /*
            r9 = this;
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r0 = r10.OooO00o()
            oOOO0O0O.oO0oooOo.cWbN6pumKk r0 = r0.OooO0OO()
            oOOO0O0O.oOO00OOo.cWbN6pumKk r0 = oOOO0O0O.oOO00OOo.C8928cWbN6pumKk.OooO00o(r0)
            oOOO0O0O.oOO0O0o0.HISPj7KHQ7 r1 = r9.configuration
            oOOO0O0O.oOO0OOo.SJowARcXwM r1 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOo0o(r1, r0)
            java.security.spec.ECParameterSpec r2 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOOO(r0, r1)
            r9.ecSpec = r2
            oOOO0O0O.oO0oooOo.eyd3OXAZgV r10 = r10.OooO0Oo()
            byte[] r10 = r10.OooOO0o()
            oOOO0O0O.oO0oooOo.o000oOoO r2 = new oOOO0O0O.oO0oooOo.o000oOoO
            r2.<init>(r10)
            r3 = 0
            byte r3 = r10[r3]
            r4 = 4
            if (r3 != r4) goto L_0x0056
            r3 = 1
            byte r3 = r10[r3]
            int r4 = r10.length
            r5 = 2
            int r4 = r4 - r5
            if (r3 != r4) goto L_0x0056
            byte r3 = r10[r5]
            r4 = 3
            if (r3 == r5) goto L_0x003a
            if (r3 != r4) goto L_0x0056
        L_0x003a:
            int r3 = r1.OyIbF7L6XB()
            int r3 = r3 + 7
            int r3 = r3 / 8
            int r5 = r10.length
            int r5 = r5 - r4
            if (r3 < r5) goto L_0x0056
            oOOO0O0O.oO0oooOo.OooOOO0 r10 = oOOO0O0O.oO0oooOo.C8825OooOOO0.OooO0oo(r10)     // Catch:{ IOException -> 0x004e }
            r2 = r10
            oOOO0O0O.oO0oooOo.OooOO0 r2 = (oOOO0O0O.oO0oooOo.C8821OooOO0) r2     // Catch:{ IOException -> 0x004e }
            goto L_0x0056
        L_0x004e:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "error recovering public key"
            r10.<init>(r0)
            throw r10
        L_0x0056:
            oOOO0O0O.oOO00OOo.OooO0O0 r10 = new oOOO0O0O.oOO00OOo.OooO0O0
            r10.<init>((oOOO0O0O.oOO0OOo.SJowARcXwM) r1, (oOOO0O0O.oO0oooOo.C8821OooOO0) r2)
            oOOO0O0O.ooooOOo0.OooO0oO r1 = new oOOO0O0O.ooooOOo0.OooO0oO
            oOOO0O0O.oOO0OOo.OooO r10 = r10.OooO00o()
            oOOO0O0O.oOO0O0o0.HISPj7KHQ7 r2 = r9.configuration
            boolean r3 = r0.OooO0Oo()
            if (r3 == 0) goto L_0x008a
            oOOO0O0O.oO0oooOo.OooOOO0 r0 = r0.OooO0O0()
            oOOO0O0O.oO0oooOo.OooO r0 = oOOO0O0O.oO0oooOo.C8812OooO.OooOOOO(r0)
            oOOO0O0O.oOO00OOo.OyIbF7L6XB r3 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOOo(r0)
            if (r3 != 0) goto L_0x0084
            oOOO0O0O.oOO0OOO.Wja3o2vx62 r2 = (oOOO0O0O.oOO0OOO.Wja3o2vx62) r2
            java.util.Map r2 = r2.Wja3o2vx62()
            java.lang.Object r2 = r2.get(r0)
            r3 = r2
            oOOO0O0O.oOO00OOo.OyIbF7L6XB r3 = (oOOO0O0O.oOO00OOo.C8924OyIbF7L6XB) r3
        L_0x0084:
            oOOO0O0O.ooooOOo0.OooO0o0 r2 = new oOOO0O0O.ooooOOo0.OooO0o0
            r2.<init>(r0, r3)
            goto L_0x00d3
        L_0x008a:
            boolean r3 = r0.OooO0OO()
            if (r3 == 0) goto L_0x00b1
            oOOO0O0O.oOO0OOO.Wja3o2vx62 r2 = (oOOO0O0O.oOO0OOO.Wja3o2vx62) r2
            oOOO0O0O.oOO0OOOO.DxDJysLV5r r0 = r2.eyd3OXAZgV()
            oOOO0O0O.ooooOOo0.OooO0OO r8 = new oOOO0O0O.ooooOOo0.OooO0OO
            oOOO0O0O.oOO0OOo.SJowARcXwM r3 = r0.HISPj7KHQ7()
            oOOO0O0O.oOO0OOo.OooO r4 = r0.Wja3o2vx62()
            java.math.BigInteger r5 = r0.DxDJysLV5r()
            java.math.BigInteger r6 = r0.eyd3OXAZgV()
            byte[] r7 = r0.BsUTWEAMAI()
            r2 = r8
            r2.<init>(r3, r4, r5, r6, r7)
            goto L_0x00d3
        L_0x00b1:
            oOOO0O0O.oO0oooOo.OooOOO0 r0 = r0.OooO0O0()
            oOOO0O0O.oOO00OOo.OyIbF7L6XB r0 = oOOO0O0O.oOO00OOo.C8924OyIbF7L6XB.OooO0Oo(r0)
            oOOO0O0O.ooooOOo0.OooO0OO r8 = new oOOO0O0O.ooooOOo0.OooO0OO
            oOOO0O0O.oOO0OOo.SJowARcXwM r3 = r0.OooO00o()
            oOOO0O0O.oOO0OOo.OooO r4 = r0.OooO0O0()
            java.math.BigInteger r5 = r0.OooO0o0()
            java.math.BigInteger r6 = r0.OooO0OO()
            byte[] r7 = r0.OooO0o()
            r2 = r8
            r2.<init>(r3, r4, r5, r6, r7)
        L_0x00d3:
            r1.<init>(r10, r2)
            r9.ecPublicKey = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ec.BCECPublicKey.populateFromPubKeyInfo(oOOO0O0O.oOO00OOO.OooOOO):void");
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.configuration = BouncyCastleProvider.CONFIGURATION;
        populateFromPubKeyInfo(OooOOO.OooO0OO(C8825OooOOO0.OooO0oo((byte[]) objectInputStream.readObject())));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public C10040OooO0oO engineGetKeyParameters() {
        return this.ecPublicKey;
    }

    public DxDJysLV5r engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? Wja3o2vx62.OooOOO0(eCParameterSpec) : ((oOOO0O0O.oOO0OOO.Wja3o2vx62) this.configuration).eyd3OXAZgV();
    }

    public boolean equals(Object obj) {
        if (obj instanceof BCECPublicKey) {
            BCECPublicKey bCECPublicKey = (BCECPublicKey) obj;
            return this.ecPublicKey.Wja3o2vx62().DxDJysLV5r(bCECPublicKey.ecPublicKey.Wja3o2vx62()) && engineGetSpec().equals(bCECPublicKey.engineGetSpec());
        } else if (obj instanceof ECPublicKey) {
            return Arrays.equals(getEncoded(), ((ECPublicKey) obj).getEncoded());
        } else {
            return false;
        }
    }

    public String getAlgorithm() {
        return this.algorithm;
    }

    public byte[] getEncoded() {
        byte[] bArr;
        boolean Wja3o2vx62 = cWbN6pumKk.Wja3o2vx62("org.bouncycastle.ec.enable_pc");
        if (this.encoding == null || this.oldPcSet != Wja3o2vx62) {
            boolean z = this.withCompression || Wja3o2vx62;
            try {
                bArr = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOooo(new OooOOO(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(C8922OooO0o.OooooOo, C8275HISPj7KHQ7.OooOooo(this.ecSpec, z)), this.ecPublicKey.Wja3o2vx62().SJowARcXwM(z)));
            } catch (Exception unused) {
                bArr = null;
            }
            this.encoding = bArr;
            this.oldPcSet = Wja3o2vx62;
        }
        return C3607eyd3OXAZgV.OooO0o(this.encoding);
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
        OooO Wja3o2vx62 = this.ecPublicKey.Wja3o2vx62();
        return this.ecSpec == null ? Wja3o2vx62.OooO0o().eyd3OXAZgV() : Wja3o2vx62;
    }

    public ECPoint getW() {
        return Wja3o2vx62.OooO(this.ecPublicKey.Wja3o2vx62());
    }

    public int hashCode() {
        return this.ecPublicKey.Wja3o2vx62().hashCode() ^ engineGetSpec().hashCode();
    }

    public void setPointFormat(String str) {
        this.withCompression = !"UNCOMPRESSED".equalsIgnoreCase(str);
        this.encoding = null;
    }

    public String toString() {
        return C9591OooOO0o.Oooo000("EC", this.ecPublicKey.Wja3o2vx62(), engineGetSpec());
    }

    public BCECPublicKey(String str, OooOOO oooOOO, HISPj7KHQ7 hISPj7KHQ7) {
        this.algorithm = str;
        this.configuration = hISPj7KHQ7;
        populateFromPubKeyInfo(oooOOO);
    }

    public BCECPublicKey(String str, R7N8DF4OVS r7n8df4ovs, HISPj7KHQ7 hISPj7KHQ7) {
        this.algorithm = str;
        throw null;
    }

    public BCECPublicKey(String str, C10040OooO0oO oooO0oO, ECParameterSpec eCParameterSpec, HISPj7KHQ7 hISPj7KHQ7) {
        this.algorithm = "EC";
        C10036OooO0OO HISPj7KHQ7 = oooO0oO.HISPj7KHQ7();
        this.algorithm = str;
        this.ecPublicKey = oooO0oO;
        if (eCParameterSpec == null) {
            SJowARcXwM HISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7();
            HISPj7KHQ7.BsUTWEAMAI();
            this.ecSpec = createSpec(Wja3o2vx62.OooO0oO(HISPj7KHQ72), HISPj7KHQ7);
        } else {
            this.ecSpec = eCParameterSpec;
        }
        this.configuration = hISPj7KHQ7;
    }

    public BCECPublicKey(String str, C10040OooO0oO oooO0oO, HISPj7KHQ7 hISPj7KHQ7) {
        this.algorithm = str;
        this.ecPublicKey = oooO0oO;
        this.ecSpec = null;
        this.configuration = hISPj7KHQ7;
    }

    public BCECPublicKey(String str, C10040OooO0oO oooO0oO, DxDJysLV5r dxDJysLV5r, HISPj7KHQ7 hISPj7KHQ7) {
        ECParameterSpec OooOO0o;
        this.algorithm = "EC";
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
        this.configuration = hISPj7KHQ7;
    }

    public BCECPublicKey(String str, BCECPublicKey bCECPublicKey) {
        this.algorithm = str;
        this.ecPublicKey = bCECPublicKey.ecPublicKey;
        this.ecSpec = bCECPublicKey.ecSpec;
        this.withCompression = bCECPublicKey.withCompression;
        this.configuration = bCECPublicKey.configuration;
    }

    public BCECPublicKey(ECPublicKey eCPublicKey, HISPj7KHQ7 hISPj7KHQ7) {
        this.algorithm = "EC";
        this.algorithm = eCPublicKey.getAlgorithm();
        ECParameterSpec params = eCPublicKey.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new C10040OooO0oO(Wja3o2vx62.OooOO0(params, eCPublicKey.getW()), Wja3o2vx62.OooOoO0(hISPj7KHQ7, eCPublicKey.getParams()));
        this.configuration = hISPj7KHQ7;
    }
}
