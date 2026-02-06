package org.bouncycastle.pqc.jcajce.provider.mceliece;

import java.security.PrivateKey;
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;
import oOOO0O0O.oOOO000o.R7N8DF4OVS;
import oOOO0O0O.oOOO00Oo.BsUTWEAMAI;
import oOOO0O0O.oOOO00Oo.DxDJysLV5r;
import oOOO0O0O.oOOO00Oo.HISPj7KHQ7;
import oOOO0O0O.oOOO00Oo.Wja3o2vx62;
import oOOO0O0O.ooooOOo0.C10032HISPj7KHQ7;

public class BCMcEliecePrivateKey implements C8949eyd3OXAZgV, PrivateKey {
    private static final long serialVersionUID = 1;
    private R7N8DF4OVS params;

    public BCMcEliecePrivateKey(R7N8DF4OVS r7n8df4ovs) {
        this.params = r7n8df4ovs;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCMcEliecePrivateKey)) {
            return false;
        }
        BCMcEliecePrivateKey bCMcEliecePrivateKey = (BCMcEliecePrivateKey) obj;
        return getN() == bCMcEliecePrivateKey.getN() && getK() == bCMcEliecePrivateKey.getK() && getField().equals(bCMcEliecePrivateKey.getField()) && getGoppaPoly().equals(bCMcEliecePrivateKey.getGoppaPoly()) && getSInv().equals(bCMcEliecePrivateKey.getSInv()) && getP1().equals(bCMcEliecePrivateKey.getP1()) && getP2().equals(bCMcEliecePrivateKey.getP2());
    }

    public String getAlgorithm() {
        return "McEliece";
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] getEncoded() {
        /*
            r9 = this;
            oOOO0O0O.oOO0o0Oo.BsUTWEAMAI r8 = new oOOO0O0O.oOO0o0Oo.BsUTWEAMAI
            oOOO0O0O.oOOO000o.R7N8DF4OVS r0 = r9.params
            int r1 = r0.BsUTWEAMAI()
            oOOO0O0O.oOOO000o.R7N8DF4OVS r0 = r9.params
            int r2 = r0.DxDJysLV5r()
            oOOO0O0O.oOOO000o.R7N8DF4OVS r0 = r9.params
            oOOO0O0O.oOOO00Oo.Wja3o2vx62 r3 = r0.HISPj7KHQ7()
            oOOO0O0O.oOOO000o.R7N8DF4OVS r0 = r9.params
            oOOO0O0O.oOOO00Oo.BsUTWEAMAI r4 = r0.Wja3o2vx62()
            oOOO0O0O.oOOO000o.R7N8DF4OVS r0 = r9.params
            oOOO0O0O.oOOO00Oo.DxDJysLV5r r5 = r0.R7N8DF4OVS()
            oOOO0O0O.oOOO000o.R7N8DF4OVS r0 = r9.params
            oOOO0O0O.oOOO00Oo.DxDJysLV5r r6 = r0.cWbN6pumKk()
            oOOO0O0O.oOOO000o.R7N8DF4OVS r0 = r9.params
            oOOO0O0O.oOOO00Oo.HISPj7KHQ7 r7 = r0.OyIbF7L6XB()
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r0 = 0
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r1 = new oOOO0O0O.oOO00OOO.HISPj7KHQ7     // Catch:{ IOException -> 0x0041 }
            oOOO0O0O.oO0oooOo.OooO r2 = oOOO0O0O.oOO0o0Oo.cWbN6pumKk.Wja3o2vx62     // Catch:{ IOException -> 0x0041 }
            r1.<init>(r2)     // Catch:{ IOException -> 0x0041 }
            oOOO0O0O.oOO000oo.BsUTWEAMAI r2 = new oOOO0O0O.oOO000oo.BsUTWEAMAI     // Catch:{ IOException -> 0x0041 }
            r2.<init>(r1, r8, r0, r0)     // Catch:{ IOException -> 0x0041 }
            byte[] r0 = r2.getEncoded()     // Catch:{  }
        L_0x0041:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.jcajce.provider.mceliece.BCMcEliecePrivateKey.getEncoded():byte[]");
    }

    public Wja3o2vx62 getField() {
        return this.params.HISPj7KHQ7();
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public BsUTWEAMAI getGoppaPoly() {
        return this.params.Wja3o2vx62();
    }

    public HISPj7KHQ7 getH() {
        return this.params.eyd3OXAZgV();
    }

    public int getK() {
        return this.params.DxDJysLV5r();
    }

    public C10032HISPj7KHQ7 getKeyParams() {
        return this.params;
    }

    public int getN() {
        return this.params.BsUTWEAMAI();
    }

    public DxDJysLV5r getP1() {
        return this.params.R7N8DF4OVS();
    }

    public DxDJysLV5r getP2() {
        return this.params.cWbN6pumKk();
    }

    public BsUTWEAMAI[] getQInv() {
        return this.params.SJowARcXwM();
    }

    public HISPj7KHQ7 getSInv() {
        return this.params.OyIbF7L6XB();
    }

    public int hashCode() {
        int BsUTWEAMAI = this.params.BsUTWEAMAI();
        int hashCode = this.params.HISPj7KHQ7().hashCode();
        int hashCode2 = this.params.Wja3o2vx62().hashCode();
        int hashCode3 = this.params.R7N8DF4OVS().hashCode();
        int hashCode4 = this.params.cWbN6pumKk().hashCode();
        return this.params.OyIbF7L6XB().hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + ((BsUTWEAMAI + (this.params.DxDJysLV5r() * 37)) * 37)) * 37)) * 37)) * 37)) * 37);
    }
}
