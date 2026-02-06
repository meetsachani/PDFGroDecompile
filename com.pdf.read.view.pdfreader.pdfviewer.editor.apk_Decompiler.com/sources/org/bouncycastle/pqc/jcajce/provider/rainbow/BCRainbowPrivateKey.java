package org.bouncycastle.pqc.jcajce.provider.rainbow;

import java.security.PrivateKey;
import java.util.Arrays;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO.OooO0OO;
import oOOO0O0O.oOOO00.DxDJysLV5r;
import oOOO0O0O.oOOO00.HISPj7KHQ7;

public class BCRainbowPrivateKey implements PrivateKey {
    private static final long serialVersionUID = 1;
    private short[][] A1inv;
    private short[][] A2inv;
    private short[] b1;
    private short[] b2;
    private HISPj7KHQ7[] layers;
    private int[] vi;

    public BCRainbowPrivateKey(OooO0OO oooO0OO) {
        this(oooO0OO.eyd3OXAZgV(), oooO0OO.HISPj7KHQ7(), oooO0OO.DxDJysLV5r(), oooO0OO.Wja3o2vx62(), oooO0OO.R7N8DF4OVS(), oooO0OO.BsUTWEAMAI());
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BCRainbowPrivateKey)) {
            return false;
        }
        BCRainbowPrivateKey bCRainbowPrivateKey = (BCRainbowPrivateKey) obj;
        boolean z = Wja3o2vx62.OooOo0(this.A1inv, bCRainbowPrivateKey.getInvA1()) && Wja3o2vx62.OooOo0(this.A2inv, bCRainbowPrivateKey.getInvA2()) && Wja3o2vx62.OooOo00(this.b1, bCRainbowPrivateKey.getB1()) && Wja3o2vx62.OooOo00(this.b2, bCRainbowPrivateKey.getB2()) && Arrays.equals(this.vi, bCRainbowPrivateKey.getVi());
        if (this.layers.length != bCRainbowPrivateKey.getLayers().length) {
            return false;
        }
        for (int length = this.layers.length - 1; length >= 0; length--) {
            z &= this.layers[length].equals(bCRainbowPrivateKey.getLayers()[length]);
        }
        return z;
    }

    public final String getAlgorithm() {
        return "Rainbow";
    }

    public short[] getB1() {
        return this.b1;
    }

    public short[] getB2() {
        return this.b2;
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] getEncoded() {
        /*
            r8 = this;
            oOOO0O0O.oOO0o0Oo.SJowARcXwM r7 = new oOOO0O0O.oOO0o0Oo.SJowARcXwM
            short[][] r1 = r8.A1inv
            short[] r2 = r8.b1
            short[][] r3 = r8.A2inv
            short[] r4 = r8.b2
            int[] r5 = r8.vi
            oOOO0O0O.oOOO00.HISPj7KHQ7[] r6 = r8.layers
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0 = 0
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r1 = new oOOO0O0O.oOO00OOO.HISPj7KHQ7     // Catch:{ IOException -> 0x0025 }
            oOOO0O0O.oO0oooOo.OooO r2 = oOOO0O0O.oOO0o0Oo.cWbN6pumKk.HISPj7KHQ7     // Catch:{ IOException -> 0x0025 }
            oOOO0O0O.oO0oooOo.OoooO r3 = oOOO0O0O.oO0oooOo.C8854OoooO.o0000OO0     // Catch:{ IOException -> 0x0025 }
            r1.<init>(r2, r3)     // Catch:{ IOException -> 0x0025 }
            oOOO0O0O.oOO000oo.BsUTWEAMAI r2 = new oOOO0O0O.oOO000oo.BsUTWEAMAI     // Catch:{ IOException -> 0x0025 }
            r2.<init>(r1, r7, r0, r0)     // Catch:{ IOException -> 0x0025 }
            byte[] r0 = r2.getEncoded()     // Catch:{  }
        L_0x0025:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.jcajce.provider.rainbow.BCRainbowPrivateKey.getEncoded():byte[]");
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public short[][] getInvA1() {
        return this.A1inv;
    }

    public short[][] getInvA2() {
        return this.A2inv;
    }

    public HISPj7KHQ7[] getLayers() {
        return this.layers;
    }

    public int[] getVi() {
        return this.vi;
    }

    public int hashCode() {
        int OooOooo = C3607eyd3OXAZgV.OooOooo(this.A1inv);
        int OooOooO = C3607eyd3OXAZgV.OooOooO(this.b1);
        int OooOooo2 = C3607eyd3OXAZgV.OooOooo(this.A2inv);
        int OooOoOO = C3607eyd3OXAZgV.OooOoOO(this.vi) + ((C3607eyd3OXAZgV.OooOooO(this.b2) + ((OooOooo2 + ((OooOooO + ((OooOooo + (this.layers.length * 37)) * 37)) * 37)) * 37)) * 37);
        for (int length = this.layers.length - 1; length >= 0; length--) {
            OooOoOO = (OooOoOO * 37) + this.layers[length].hashCode();
        }
        return OooOoOO;
    }

    public BCRainbowPrivateKey(DxDJysLV5r dxDJysLV5r) {
        throw null;
    }

    public BCRainbowPrivateKey(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, HISPj7KHQ7[] hISPj7KHQ7Arr) {
        this.A1inv = sArr;
        this.b1 = sArr2;
        this.A2inv = sArr3;
        this.b2 = sArr4;
        this.vi = iArr;
        this.layers = hISPj7KHQ7Arr;
    }
}
